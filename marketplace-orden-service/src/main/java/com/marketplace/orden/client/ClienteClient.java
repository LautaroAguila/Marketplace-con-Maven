package com.marketplace.orden.client;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class ClienteClient {
    private final RestClient clienteRestClient;

    public ClienteClient(RestClient clienteRestClient) {
        this.clienteRestClient = clienteRestClient;
    }

    public boolean existeCliente(Long id) {
        return Boolean.TRUE.equals(clienteRestClient.get()
                .uri("/api/clientes/{id}/existe", id)
                .exchange((request, response) -> {
                    if (response.getStatusCode().is2xxSuccessful()) {
                        return true;
                    } else if (response.getStatusCode() == HttpStatus.NOT_FOUND) {
                        return false;
                    } else {
                        throw new RuntimeException("Error llamando a cliente-service: " + response.getStatusCode());
                    }
                }));
    }
}
