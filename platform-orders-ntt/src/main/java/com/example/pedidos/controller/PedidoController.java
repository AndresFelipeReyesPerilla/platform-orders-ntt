package com.example.pedidos.controller;

import com.example.pedidos.entity.Pedido;
import com.example.pedidos.service.PedidoService;
import com.example.pedidos.service.UsuarioService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pedidos")
public class PedidoController {
    private final PedidoService service;
    private final UsuarioService usuarioService;

    public PedidoController(PedidoService service, UsuarioService usuarioService) {
        this.service = service; this.usuarioService = usuarioService;
    }

    @PostMapping
    public Pedido create(@AuthenticationPrincipal UserDetails user, @RequestBody Pedido pedido) {
        Long userId = usuarioService.getIdByEmail(user.getUsername());
        return service.createPedido(userId, pedido);
    }

    @GetMapping("/{id}")
    public Pedido get(@PathVariable Long id) { return service.getPedido(id); }

    @GetMapping("/mis-pedidos")
    public List<Pedido> mine(@AuthenticationPrincipal UserDetails user) {
        Long userId = usuarioService.getIdByEmail(user.getUsername());
        return service.getPedidosByUsuario(userId);
    }
}
