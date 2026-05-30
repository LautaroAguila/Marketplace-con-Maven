package com.marketplace.producto;

import com.marketplace.producto.model.Producto;
import com.marketplace.producto.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ProductoRepository repository) {
        return args -> {
            repository.save(new Producto(null, "Laptop Gamer", new BigDecimal("1500.00"), 10));
            repository.save(new Producto(null, "Mouse Mecánico", new BigDecimal("50.00"), 50));
            repository.save(new Producto(null, "Teclado Inalámbrico", new BigDecimal("80.00"), 20));
            System.out.println("Producto data initialized.");
        };
    }
}
