package com.agromarket.controllers;

import com.agromarket.dto.PedidoRequest;
import com.agromarket.entities.EstadoPedido;
import com.agromarket.entities.Pedido;
import com.agromarket.services.PedidoService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {
    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping
    @PreAuthorize("hasAuthority('COMPRADOR')")
    public ResponseEntity<Pedido> create(@Validated @RequestBody PedidoRequest req) {
        Pedido p = pedidoService.create(req);
        return ResponseEntity.ok(p);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<Pedido> updateEstado(@PathVariable Long id, @RequestParam EstadoPedido estado) {
        Pedido p = pedidoService.updateEstado(id, estado);
        return ResponseEntity.ok(p);
    }
}
