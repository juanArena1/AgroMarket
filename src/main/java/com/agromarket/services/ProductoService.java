package com.agromarket.services;

import com.agromarket.dto.ProductoRequest;
import com.agromarket.entities.EstadoUsuario;
import com.agromarket.entities.Producto;
import com.agromarket.entities.Usuario;
import com.agromarket.repositories.ProductoRepository;
import com.agromarket.repositories.UsuarioRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoService {
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public ProductoService(ProductoRepository productoRepository, UsuarioRepository usuarioRepository) {
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public List<Producto> search(String q) {
        if (q == null || q.isBlank()) return productoRepository.findAll();
        return productoRepository.findByNombreContainingIgnoreCase(q);
    }

    @Transactional
    public Producto publish(ProductoRequest req) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Usuario u = usuarioRepository.findByEmail(email).orElseThrow(() -> new IllegalStateException("Usuario no encontrado"));
        if (u.getRol() == null || !u.getRol().name().equals("AGRICULTOR") || u.getEstado() != EstadoUsuario.ACTIVO) {
            throw new SecurityException("Solo agricultor activo puede publicar");
        }
        Producto p = new Producto();
        p.setNombre(req.getNombre());
        p.setDescripcion(req.getDescripcion());
        p.setPrecio(req.getPrecio());
        p.setStock(req.getStock());
        p.setOwner(u);
        return productoRepository.save(p);
    }
}
