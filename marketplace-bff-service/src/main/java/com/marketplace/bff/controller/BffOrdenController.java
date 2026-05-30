package com.marketplace.bff.controller;

import com.marketplace.bff.client.OrdenClient;
import com.marketplace.bff.dto.BffOrdenRequest;
import com.marketplace.bff.dto.BffOrdenResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/bff/ordenes")
public class BffOrdenController {

    private final OrdenClient ordenClient;

    public BffOrdenController(OrdenClient ordenClient) {
        this.ordenClient = ordenClient;
    }

    @PostMapping
    public ResponseEntity<BffOrdenResponse> crearOrden(@RequestBody BffOrdenRequest request) {
        BffOrdenResponse response = ordenClient.crearOrden(request);
        if ("ERROR".equals(response.getEstado())) {
            return ResponseEntity.badRequest().body(response);
        }
        response.setMensaje("Orden procesada exitosamente en el backend.");
        return ResponseEntity.ok(response);
    }
}
