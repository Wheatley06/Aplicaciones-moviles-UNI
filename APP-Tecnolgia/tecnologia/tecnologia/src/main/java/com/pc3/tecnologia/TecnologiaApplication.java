package com.pc3.tecnologia;

import com.pc3.tecnologia.entity.Componente;
import com.pc3.tecnologia.entity.Producto;
import com.pc3.tecnologia.repository.ProductoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.math.BigDecimal;

@SpringBootApplication
public class TecnologiaApplication {

    public static void main(String[] args) {
        SpringApplication.run(TecnologiaApplication.class, args);
    }

    @Bean
    CommandLineRunner cargarDatos(ProductoRepository productoRepository) {
        return args -> {
            if (productoRepository.count() == 0) {
                Producto laptop = new Producto("Laptop Lenovo ThinkPad", new BigDecimal("3500.00"));
                laptop.agregarComponente(new Componente("Procesador Intel Core i7", "Procesador de alto rendimiento"));
                laptop.agregarComponente(new Componente("Memoria RAM", "16 GB DDR5"));
                laptop.agregarComponente(new Componente("Disco SSD", "512 GB NVMe"));
                productoRepository.save(laptop);
            }
        };
    }
}
