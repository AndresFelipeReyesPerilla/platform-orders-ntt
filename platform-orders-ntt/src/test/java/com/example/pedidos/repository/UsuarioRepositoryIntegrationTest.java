package com.example.pedidos.repository;

import com.example.pedidos.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class UsuarioRepositoryIntegrationTest {

    @Autowired UsuarioRepository repo;

    @Test
    void saveAndFindByEmail() {
        Usuario u = new Usuario();
        u.setNombre("RepoUser"); u.setEmail("repo@local"); u.setPassword("x");
        repo.save(u);
        var found = repo.findByEmail("repo@local").orElse(null);
        assertNotNull(found);
        assertEquals("RepoUser", found.getNombre());
    }
}
