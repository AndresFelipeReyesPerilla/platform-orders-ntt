package com.example.pedidos.service;

import com.example.pedidos.entity.Usuario;
import com.example.pedidos.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
public class UsuarioService {
    private final UsuarioRepository repo;
    private final PasswordEncoder encoder;

    public UsuarioService(UsuarioRepository repo, PasswordEncoder encoder) {
        this.repo = repo;
        this.encoder = encoder;
    }

    public Usuario register(Usuario u) {
        u.setPassword(encoder.encode(u.getPassword()));
        if (u.getRoles() == null || u.getRoles().isEmpty()) u.setRoles(new HashSet<>());
        u.getRoles().add("USER");
        return repo.save(u);
    }

    public Usuario findByEmail(String email) {
        return repo.findByEmail(email).orElse(null);
    }

    public Long getIdByEmail(String email) {
        return repo.findByEmail(email).map(Usuario::getId).orElse(null);
    }
}
