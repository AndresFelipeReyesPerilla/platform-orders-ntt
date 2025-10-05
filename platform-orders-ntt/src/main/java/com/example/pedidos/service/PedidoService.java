package com.example.pedidos.service;

import com.example.pedidos.entity.Pedido;
import com.example.pedidos.entity.PedidoItem;
import com.example.pedidos.entity.Producto;
import com.example.pedidos.entity.Usuario;
import com.example.pedidos.exception.ResourceNotFoundException;
import com.example.pedidos.repository.PedidoRepository;
import com.example.pedidos.repository.ProductoRepository;
import com.example.pedidos.repository.UsuarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PedidoService {
    private final PedidoRepository pedidoRepo;
    private final ProductoRepository productoRepo;
    private final UsuarioRepository usuarioRepo;

    public PedidoService(PedidoRepository pedidoRepo, ProductoRepository productoRepo, UsuarioRepository usuarioRepo) {
        this.pedidoRepo = pedidoRepo; this.productoRepo = productoRepo; this.usuarioRepo = usuarioRepo;
    }

    @Transactional
    public Pedido createPedido(Long usuarioId, Pedido pedido) {
        Usuario user = usuarioRepo.findById(usuarioId).orElseThrow(() -> new ResourceNotFoundException("Usuario no encontrado"));
        pedido.setUsuario(user);

        if (pedido.getItems() == null || pedido.getItems().isEmpty()) throw new IllegalArgumentException("Pedido debe tener al menos 1 item");

        for (PedidoItem item : pedido.getItems()) {
            Producto p = productoRepo.findById(item.getProducto().getId()).orElseThrow(() -> new ResourceNotFoundException("Producto no encontrado: " + item.getProducto().getId()));
            if (p.getStock() < item.getCantidad()) throw new IllegalArgumentException("Stock insuficiente para producto: " + p.getId());
            p.setStock(p.getStock() - item.getCantidad());
            productoRepo.save(p);
            item.setPrecioUnitario(p.getPrecio());
            item.setProducto(p);
        }

        pedido.recalcTotal();
        return pedidoRepo.save(pedido);
    }

    public Pedido getPedido(Long id) { return pedidoRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Pedido no encontrado")); }

    public List<Pedido> getPedidosByUsuario(Long usuarioId) { return pedidoRepo.findByUsuarioId(usuarioId); }
}
