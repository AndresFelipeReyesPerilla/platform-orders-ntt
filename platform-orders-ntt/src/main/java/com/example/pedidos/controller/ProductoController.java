package com.example.pedidos.controller;

import com.example.pedidos.entity.Producto;
import com.example.pedidos.service.ProductoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/productos")
public class ProductoController {
    private final ProductoService service;

    public ProductoController(ProductoService service) { this.service = service; }

    @GetMapping
    public Page<Producto> list(@RequestParam(defaultValue = "0") int page,
                               @RequestParam(defaultValue = "10") int size,
                               @RequestParam(required = false) String name,
                               @RequestParam(required = false) BigDecimal minPrice,
                               @RequestParam(required = false) BigDecimal maxPrice) {
        return service.findAll(PageRequest.of(page, size), name, minPrice, maxPrice);
    }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PostMapping
    public Producto create(@RequestBody Producto p) { return service.save(p); }

    @PreAuthorize("hasAuthority('ADMIN')")
    @PutMapping("/{id}")
    public Producto update(@PathVariable Long id, @RequestBody Producto p) {
        var existing = service.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        existing.setPrecio(p.getPrecio());
        existing.setStock(p.getStock());
        return service.save(existing);
    }
}
