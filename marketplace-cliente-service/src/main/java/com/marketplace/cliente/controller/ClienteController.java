package com.marketplace.cliente.controller;

import com.marketplace.cliente.repository.ClienteRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {
    
    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @GetMapping("/{id}/existe")
    public ResponseEntity<Boolean> existeCliente(@PathVariable Long id) {
        boolean exists = clienteRepository.existsById(id);
        if (!exists) {
            return ResponseEntity.notFound().build(); 
        }
        return ResponseEntity.ok(true);
    }
}
