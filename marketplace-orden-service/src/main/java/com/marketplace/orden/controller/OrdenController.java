package com.marketplace.orden.controller;

import com.marketplace.orden.dto.OrdenRequest;
import com.marketplace.orden.dto.OrdenResponse;
import com.marketplace.orden.service.OrdenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ordenes")
public class OrdenController {

    private final OrdenService ordenService;

    public OrdenController(OrdenService ordenService) {
        this.ordenService = ordenService;
    }

    @PostMapping
    public ResponseEntity<OrdenResponse> crearOrden(@RequestBody OrdenRequest request) {
        OrdenResponse response = ordenService.crearOrden(request);
        return ResponseEntity.ok(response);
    }
}
