package com.example.pedidos.repository;

import com.example.pedidos.entity.Producto;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class ProductoRepositoryIntegrationTest {

    @Autowired ProductoRepository repo;

    @Test
    void saveAndFind() {
        Producto p = new Producto();
        p.setNombre("Rp"); p.setPrecio(BigDecimal.ONE); p.setStock(3);
        repo.save(p);
        var found = repo.findById(p.getId()).orElse(null);
        assertNotNull(found);
        assertEquals("Rp", found.getNombre());
    }
}
