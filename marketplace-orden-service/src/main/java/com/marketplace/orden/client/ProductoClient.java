package com.marketplace.orden.client;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ProductoClient {
    private final RestClient productoRestClient;

    public ProductoClient(RestClient productoRestClient) {
        this.productoRestClient = productoRestClient;
    }

    public boolean verificarDisponibilidad(Long id, Integer cantidad) {
        return Boolean.TRUE.equals(productoRestClient.get()
                .uri("/api/productos/{id}/disponible?cantidad={cantidad}", id, cantidad)
                .exchange((request, response) -> {
                    if (response.getStatusCode().is2xxSuccessful()) {
                        return true;
                    } else if (response.getStatusCode() == HttpStatus.NOT_FOUND || response.getStatusCode() == HttpStatus.BAD_REQUEST) {
                        return false;
                    } else {
                        throw new RuntimeException("Error llamando a producto-service: " + response.getStatusCode());
                    }
                }));
    }

    public void descontarStock(Long id, Integer cantidad) {
        productoRestClient.patch()
                .uri("/api/productos/{id}/stock", id)
                .body(cantidad)
                .retrieve()
                .toBodilessEntity();
    }
}
