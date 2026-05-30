package com.marketplace.orden.service;

import com.marketplace.orden.client.ClienteClient;
import com.marketplace.orden.client.ProductoClient;
import com.marketplace.orden.dto.OrdenItemRequest;
import com.marketplace.orden.dto.OrdenRequest;
import com.marketplace.orden.dto.OrdenResponse;
import com.marketplace.orden.event.OrdenCreadaEvent;
import com.marketplace.orden.model.EstadoOrden;
import com.marketplace.orden.model.Orden;
import com.marketplace.orden.model.OrdenItem;
import com.marketplace.orden.repository.OrdenRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrdenService {

    private final ClienteClient clienteClient;
    private final ProductoClient productoClient;
    private final OrdenRepository ordenRepository;
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public OrdenService(ClienteClient clienteClient, ProductoClient productoClient,
                        OrdenRepository ordenRepository, KafkaTemplate<String, Object> kafkaTemplate) {
        this.clienteClient = clienteClient;
        this.productoClient = productoClient;
        this.ordenRepository = ordenRepository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Transactional
    public OrdenResponse crearOrden(OrdenRequest request) {
        // 1. Validar cliente
        if (!clienteClient.existeCliente(request.getClienteId())) {
            throw new RuntimeException("Cliente no existe: " + request.getClienteId());
        }

        // 2. Validar stock de todos los productos
        for (OrdenItemRequest item : request.getItems()) {
            if (!productoClient.verificarDisponibilidad(item.getProductoId(), item.getCantidad())) {
                throw new RuntimeException("Stock no disponible para producto: " + item.getProductoId());
            }
        }

        // 3. Crear orden en estado PENDIENTE
        Orden orden = new Orden();
        orden.setClienteId(request.getClienteId());
        orden.setEstado(EstadoOrden.PENDIENTE);
        
        for (OrdenItemRequest itemReq : request.getItems()) {
            OrdenItem item = new OrdenItem();
            item.setProductoId(itemReq.getProductoId());
            item.setCantidad(itemReq.getCantidad());
            orden.addItem(item);
        }
        
        ordenRepository.save(orden);

        // 4. Descontar stock
        try {
            for (OrdenItemRequest item : request.getItems()) {
                productoClient.descontarStock(item.getProductoId(), item.getCantidad());
            }
        } catch (Exception e) {
            orden.setEstado(EstadoOrden.ERROR);
            ordenRepository.save(orden);
            throw new RuntimeException("Error al descontar stock, orden marcada como ERROR", e);
        }

        // 5. Actualizar estado a CONFIRMADA
        orden.setEstado(EstadoOrden.CONFIRMADA);
        ordenRepository.save(orden);

        // 6. Publicar evento
        OrdenCreadaEvent event = new OrdenCreadaEvent(orden.getId(), orden.getClienteId());
        kafkaTemplate.send("ordenes.creadas", String.valueOf(orden.getId()), event);

        // 7. Retornar DTO
        return new OrdenResponse(orden.getId(), orden.getClienteId(), orden.getEstado().name());
    }
}
