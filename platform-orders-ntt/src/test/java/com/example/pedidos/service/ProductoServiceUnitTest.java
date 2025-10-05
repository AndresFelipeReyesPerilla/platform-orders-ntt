package com.example.pedidos.service;

import com.example.pedidos.entity.Producto;
import com.example.pedidos.repository.ProductoRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.eq;

public class ProductoServiceUnitTest {

    @Test
    void saveAndFindById() {
        ProductoRepository repo = Mockito.mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        Producto p = new Producto();
        p.setId(1L);
        p.setNombre("Prod1");
        p.setPrecio(BigDecimal.TEN);
        p.setStock(5);

        Mockito.when(repo.save(Mockito.any())).thenReturn(p);
        Mockito.when(repo.findById(1L)).thenReturn(Optional.of(p));
        Producto saved = service.save(p);
        assertEquals(p, saved);

        Optional<Producto> found = service.findById(1L);
        assertTrue(found.isPresent());
        assertEquals("Prod1", found.get().getNombre());
    }

    @Test
    void findAllWithSpecificationMocked() {
        ProductoRepository repo = Mockito.mock(ProductoRepository.class);
        ProductoService service = new ProductoService(repo);

        Producto p = new Producto();
        p.setId(1L);
        p.setNombre("Prod1");
        p.setPrecio(BigDecimal.TEN);
        p.setStock(5);

        Page<Producto> page = new PageImpl<>(List.of(p));
        Mockito.when(repo.findAll(Mockito.any(Specification.class), Mockito.any(Pageable.class))).thenReturn(page);

        Page<Producto> result = service.findAll(PageRequest.of(0,10), "Prod", null, null);
        assertEquals(1, result.getTotalElements());
        Mockito.verify(repo).findAll(Mockito.any(Specification.class), eq(PageRequest.of(0,10)));
    }
}
