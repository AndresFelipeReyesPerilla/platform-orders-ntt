package com.example.pedidos.repository;

import com.example.pedidos.entity.Pedido;
import com.example.pedidos.entity.PedidoItem;
import com.example.pedidos.entity.Producto;
import com.example.pedidos.entity.Usuario;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
public class PedidoRepositoryIntegrationTest {

    @Autowired PedidoRepository repo;
    @Autowired ProductoRepository productoRepository;
    @Autowired UsuarioRepository usuarioRepository;

    @Test
    void savePedidoWithItems() {
        Producto prod = new Producto(); prod.setNombre("PR"); prod.setPrecio(BigDecimal.TEN); prod.setStock(5);
        prod = productoRepository.save(prod);
        Usuario u = new Usuario(); u.setNombre("U"); u.setEmail("u@local"); u.setPassword("p"); u = usuarioRepository.save(u);

        Pedido p = new Pedido();
        PedidoItem it = new PedidoItem(); it.setProducto(prod); it.setCantidad(2); it.setPrecioUnitario(prod.getPrecio());
        p.setItems(List.of(it));
        p.setUsuario(u);

        p = repo.save(p);
        assertNotNull(p.getId());
        assertEquals(1, repo.findAll().size());
    }
}
