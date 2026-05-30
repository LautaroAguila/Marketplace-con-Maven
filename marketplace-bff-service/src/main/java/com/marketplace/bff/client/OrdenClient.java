package com.marketplace.bff.client;

import com.marketplace.bff.dto.BffOrdenRequest;
import com.marketplace.bff.dto.BffOrdenResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class OrdenClient {
    
    private final RestClient ordenRestClient;

    public OrdenClient(RestClient ordenRestClient) {
        this.ordenRestClient = ordenRestClient;
    }

    public BffOrdenResponse crearOrden(BffOrdenRequest request) {
        try {
            return ordenRestClient.post()
                    .uri("/api/ordenes")
                    .body(request)
                    .retrieve()
                    .body(BffOrdenResponse.class);
        } catch (Exception e) {
            BffOrdenResponse errorResponse = new BffOrdenResponse();
            errorResponse.setMensaje("Error al crear la orden en backend: " + e.getMessage());
            errorResponse.setEstado("ERROR");
            return errorResponse;
        }
    }
}
