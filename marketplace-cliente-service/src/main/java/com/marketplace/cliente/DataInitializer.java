package com.marketplace.cliente;

import com.marketplace.cliente.model.Cliente;
import com.marketplace.cliente.repository.ClienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(ClienteRepository repository) {
        return args -> {
            repository.save(new Cliente(null, "Juan Perez", "juan.perez@example.com"));
            repository.save(new Cliente(null, "Maria Gomez", "maria.gomez@example.com"));
            System.out.println("Cliente data initialized.");
        };
    }
}
