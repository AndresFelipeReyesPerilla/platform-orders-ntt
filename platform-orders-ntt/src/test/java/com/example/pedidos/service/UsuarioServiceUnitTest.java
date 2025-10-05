package com.example.pedidos.service;

import com.example.pedidos.entity.Usuario;
import com.example.pedidos.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

public class UsuarioServiceUnitTest {

    @Test
    void registerHashesPasswordAndAddsUserRole() {
        UsuarioRepository repo = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder encoder = Mockito.mock(PasswordEncoder.class);
        Mockito.when(encoder.encode(any())).thenReturn("encoded-pass");
        UsuarioService service = new UsuarioService(repo, encoder);

        Usuario u = new Usuario();
        u.setNombre("Test");
        u.setEmail("test@example.com");
        u.setPassword("plain");

        Mockito.when(repo.save(any())).thenAnswer(inv -> {
            Usuario arg = inv.getArgument(0);
            arg.setId(1L);
            return arg;
        });

        Usuario saved = service.register(u);
        assertEquals("encoded-pass", saved.getPassword());
        assertNotNull(saved.getRoles());
        assertTrue(saved.getRoles().contains("USER"));
    }

    @Test
    void findByEmailReturnsUsuario() {
        UsuarioRepository repo = Mockito.mock(UsuarioRepository.class);
        PasswordEncoder encoder = Mockito.mock(PasswordEncoder.class);
        UsuarioService service = new UsuarioService(repo, encoder);

        Usuario u = new Usuario();
        u.setEmail("x@y.com");
        Mockito.when(repo.findByEmail("x@y.com")).thenReturn(Optional.of(u));

        Usuario found = service.findByEmail("x@y.com");
        assertNotNull(found);
        assertEquals("x@y.com", found.getEmail());
    }
}
