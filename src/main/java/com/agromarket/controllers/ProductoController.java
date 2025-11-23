package com.agromarket.controllers;

import com.agromarket.dto.ProductoRequest;
import com.agromarket.entities.Producto;
import com.agromarket.services.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {
    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping
    public ResponseEntity<List<Producto>> list(@RequestParam(required = false) String q) {
        return ResponseEntity.ok(productoService.search(q));
    }

    @PostMapping
    @PreAuthorize("hasAuthority('AGRICULTOR')")
    public ResponseEntity<Producto> publish(@Validated @RequestBody ProductoRequest req) {
        Producto p = productoService.publish(req);
        return ResponseEntity.ok(p);
    }
}
