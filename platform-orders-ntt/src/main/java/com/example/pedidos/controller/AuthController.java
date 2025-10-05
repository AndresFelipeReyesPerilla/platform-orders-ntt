package com.example.pedidos.controller;

import com.example.pedidos.config.JwtUtil;
import com.example.pedidos.dto.AuthRequest;
import com.example.pedidos.dto.AuthResponse;
import com.example.pedidos.entity.Usuario;
import com.example.pedidos.service.UsuarioService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {
    private final AuthenticationManager authManager;
    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    public AuthController(AuthenticationManager authManager, UsuarioService usuarioService, JwtUtil jwtUtil) {
        this.authManager = authManager; this.usuarioService = usuarioService; this.jwtUtil = jwtUtil;
    }

    @PostMapping("/usuarios")
    public ResponseEntity<?> register(@RequestBody Usuario u) {
        var saved = usuarioService.register(u);
        saved.setPassword(null);
        return ResponseEntity.ok(saved);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        try {
            var auth = authManager.authenticate(new UsernamePasswordAuthenticationToken(req.email(), req.password()));
            Usuario u = usuarioService.findByEmail(req.email());
            String token = jwtUtil.generateToken(u.getEmail(), u.getRoles());
            return ResponseEntity.ok(new AuthResponse(token));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }
}
