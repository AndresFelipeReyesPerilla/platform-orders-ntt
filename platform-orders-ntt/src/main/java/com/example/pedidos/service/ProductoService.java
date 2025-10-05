package com.example.pedidos.service;

import com.example.pedidos.entity.Producto;
import com.example.pedidos.repository.ProductoRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class ProductoService {
    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) { this.repo = repo; }

    public Producto save(Producto p) { return repo.save(p); }

    public Optional<Producto> findById(Long id) { return repo.findById(id); }

    public Page<Producto> findAll(Pageable pageable, String name, BigDecimal minPrice, BigDecimal maxPrice) {
        Specification<Producto> spec = (root, query, cb) -> cb.conjunction();
        if (name != null && !name.isBlank()) spec = spec.and((r,q,cb2)->cb2.like(cb2.lower(r.get("nombre")), "%"+name.toLowerCase()+"%"));
        if (minPrice != null) spec = spec.and((r,q,cb2)->cb2.ge(r.get("precio"), minPrice));
        if (maxPrice != null) spec = spec.and((r,q,cb2)->cb2.le(r.get("precio"), maxPrice));
        return repo.findAll(spec, pageable);
    }
}
