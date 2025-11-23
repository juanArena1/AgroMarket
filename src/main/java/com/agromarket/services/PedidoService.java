package com.agromarket.services;

import com.agromarket.dto.PedidoRequest;
import com.agromarket.entities.*;
import com.agromarket.repositories.DetallePedidoRepository;
import com.agromarket.repositories.PedidoRepository;
import com.agromarket.repositories.ProductoRepository;
import com.agromarket.repositories.UsuarioRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class PedidoService {
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;
    private final PedidoRepository pedidoRepository;
    private final DetallePedidoRepository detallePedidoRepository;

    public PedidoService(ProductoRepository productoRepository, UsuarioRepository usuarioRepository, PedidoRepository pedidoRepository, DetallePedidoRepository detallePedidoRepository) {
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
        this.pedidoRepository = pedidoRepository;
        this.detallePedidoRepository = detallePedidoRepository;
    }

    @Transactional
    public Pedido create(PedidoRequest req) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Usuario comprador = usuarioRepository.findByEmail(email).orElseThrow(() -> new IllegalStateException("Usuario no encontrado"));
        if (comprador.getRol() == null || !comprador.getRol().name().equals("COMPRADOR")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo comprador puede realizar pedidos");
        }

        List<DetallePedido> detalles = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        // verificar stock y reservar (reducir stock)
        for (PedidoRequest.LineaPedido l : req.getItems()) {
            Producto prod = productoRepository.findById(l.getProductoId()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
            if (prod.getStock() < l.getCantidad()) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuficiente para producto: " + prod.getId());
            }
            prod.setStock(prod.getStock() - l.getCantidad());
            productoRepository.save(prod);

            DetallePedido dp = new DetallePedido();
            dp.setProducto(prod);
            dp.setCantidad(l.getCantidad());
            dp.setPrecioUnitario(prod.getPrecio());
            detalles.add(dp);
            total = total.add(prod.getPrecio().multiply(BigDecimal.valueOf(l.getCantidad())));
        }

        Pedido pedido = new Pedido();
        pedido.setComprador(comprador);
        pedido.setEstado(EstadoPedido.PENDIENTE);
        pedido.setTotal(total);
        pedido.setDetalles(detalles);

        Pedido saved = pedidoRepository.save(pedido);
        for (DetallePedido d : detalles) {
            d.setPedido(saved);
            detallePedidoRepository.save(d);
        }
        return saved;
    }

    @Transactional
    public Pedido updateEstado(Long pedidoId, EstadoPedido nuevoEstado) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Usuario u = usuarioRepository.findByEmail(email).orElseThrow(() -> new IllegalStateException("Usuario no encontrado"));

        Pedido p = pedidoRepository.findById(pedidoId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Pedido no encontrado"));

        // Validar que el usuario es agricultor y propietario de los productos del pedido
        boolean esPropietario = p.getDetalles().stream().allMatch(d -> d.getProducto().getOwner() != null && d.getProducto().getOwner().getId().equals(u.getId()));
        if (!esPropietario || u.getRol() == null || !u.getRol().name().equals("AGRICULTOR")) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Solo agricultor propietario del producto puede actualizar el estado");
        }

        p.setEstado(nuevoEstado);
        return pedidoRepository.save(p);
    }
}
