package com.marketplace.producto.controller;

import com.marketplace.producto.model.Producto;
import com.marketplace.producto.repository.ProductoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import java.util.Optional;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoRepository productoRepository;

    public ProductoController(ProductoRepository productoRepository) {
        this.productoRepository = productoRepository;
    }

    @GetMapping("/{id}/disponible")
    public ResponseEntity<Boolean> verificarDisponibilidad(@PathVariable Long id, @RequestParam Integer cantidad) {
        Optional<Producto> productoOpt = productoRepository.findById(id);
        if (productoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Producto producto = productoOpt.get();
        if (producto.getStock() >= cantidad) {
            return ResponseEntity.ok(true);
        } else {
            return ResponseEntity.badRequest().body(false);
        }
    }

    @PatchMapping("/{id}/stock")
    @Transactional
    public ResponseEntity<Void> descontarStock(@PathVariable Long id, @RequestBody Integer cantidad) {
        Optional<Producto> productoOpt = productoRepository.findById(id);
        if (productoOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        Producto producto = productoOpt.get();
        if (producto.getStock() < cantidad) {
            return ResponseEntity.badRequest().build();
        }
        
        producto.setStock(producto.getStock() - cantidad);
        productoRepository.save(producto);
        return ResponseEntity.ok().build();
    }
}
