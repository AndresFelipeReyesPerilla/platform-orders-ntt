package com.example.pedidos.controller;

import com.example.pedidos.dto.AuthRequest;
import com.example.pedidos.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.http.*;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
public class AuthControllerIntegrationTest {

    @Autowired TestRestTemplate restTemplate;

    @BeforeEach
    void before() { /* nothing */ }

    @Test
    void registerAndLoginFlow() {
        Usuario u = new Usuario(); u.setNombre("ituser"); u.setEmail("it@local"); u.setPassword("pwd123");
        ResponseEntity<Usuario> reg = restTemplate.postForEntity("/usuarios", u, Usuario.class);
        assertEquals(HttpStatus.OK, reg.getStatusCode());
        assertNotNull(reg.getBody().getId());

        AuthRequest login = new AuthRequest("it@local","pwd123");
        ResponseEntity<?> resp = restTemplate.postForEntity("/login", login, Object.class);
        assertEquals(HttpStatus.OK, resp.getStatusCode());
    }
}
