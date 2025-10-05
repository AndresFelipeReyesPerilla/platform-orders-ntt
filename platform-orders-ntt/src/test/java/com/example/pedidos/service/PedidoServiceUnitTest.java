package com.example.pedidos.service;

import com.example.pedidos.entity.Pedido;
import com.example.pedidos.entity.PedidoItem;
import com.example.pedidos.entity.Producto;
import com.example.pedidos.entity.Usuario;
import com.example.pedidos.exception.ResourceNotFoundException;
import com.example.pedidos.repository.PedidoRepository;
import com.example.pedidos.repository.ProductoRepository;
import com.example.pedidos.repository.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;

public class PedidoServiceUnitTest {

    @Test
    void createPedido_success() {
        PedidoRepository pedidoRepo = Mockito.mock(PedidoRepository.class);
        ProductoRepository productoRepo = Mockito.mock(ProductoRepository.class);
        UsuarioRepository usuarioRepo = Mockito.mock(UsuarioRepository.class);

        PedidoService service = new PedidoService(pedidoRepo, productoRepo, usuarioRepo);

        Usuario u = new Usuario(); u.setId(1L);
        Producto p = new Producto(); p.setId(1L); p.setPrecio(BigDecimal.TEN); p.setStock(10);

        Mockito.when(usuarioRepo.findById(1L)).thenReturn(Optional.of(u));
        Mockito.when(productoRepo.findById(1L)).thenReturn(Optional.of(p));
        Mockito.when(pedidoRepo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Pedido pedido = new Pedido();
        PedidoItem item = new PedidoItem();
        item.setProducto(p);
        item.setCantidad(2);
        pedido.setItems(List.of(item));

        Pedido saved = service.createPedido(1L, pedido);
        assertNotNull(saved);
        assertEquals(0, saved.getTotal().compareTo(BigDecimal.valueOf(20)));
        Mockito.verify(productoRepo, Mockito.times(1)).save(Mockito.argThat(arg -> arg.getStock()==8));
    }

    @Test
    void createPedido_userNotFound() {
        PedidoRepository pedidoRepo = Mockito.mock(PedidoRepository.class);
        ProductoRepository productoRepo = Mockito.mock(ProductoRepository.class);
        UsuarioRepository usuarioRepo = Mockito.mock(UsuarioRepository.class);

        PedidoService service = new PedidoService(pedidoRepo, productoRepo, usuarioRepo);

        Mockito.when(usuarioRepo.findById(1L)).thenReturn(Optional.empty());
        Pedido pedido = new Pedido();
        Exception ex = assertThrows(ResourceNotFoundException.class, () -> service.createPedido(1L, pedido));
        assertTrue(ex.getMessage().contains("Usuario"));
    }
}
