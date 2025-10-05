package com.example.pedidos.service;

import com.example.pedidos.entity.Producto;
import com.example.pedidos.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class ProductoServiceTest {
    @Test
    void saveProducto() {
        var repo = Mockito.mock(ProductoRepository.class);
        var service = new ProductoService(repo);
        var p = new Producto(); p.setNombre("X"); p.setPrecio(BigDecimal.TEN); p.setStock(5);

        Mockito.when(repo.save(p)).thenReturn(p);
        var saved = service.save(p);
        assertEquals(p, saved);
    }
}
