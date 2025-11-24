package com.trajes3dweb.proyectotrajes.controllers;

import com.trajes3dweb.proyectotrajes.entities.Pedido;
import com.trajes3dweb.proyectotrajes.services.PedidoServices;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private PedidoServices pedidoServices;

    // Obtener todos los pedidos
    @GetMapping
    public List<Pedido> obtenerTodos() {
        return pedidoServices.obtenerTodos();
    }

    // Obtener pedido por ID
    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPorId(@PathVariable Long id) {
        Pedido pedido = pedidoServices.obtenerPorId(id);
        return pedido != null ? ResponseEntity.ok(pedido) : ResponseEntity.notFound().build();
    }

    // Crear pedido
    @PostMapping
    public Pedido crear(@RequestBody Pedido pedido) {
        return pedidoServices.crear(pedido);
    }

    // Actualizar pedido
    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizar(
            @PathVariable Long id,
            @RequestBody Pedido pedidoActualizado
    ) {
        Pedido pedido = pedidoServices.actualizar(id, pedidoActualizado);
        return pedido != null ? ResponseEntity.ok(pedido) : ResponseEntity.notFound().build();
    }

    // Eliminar pedido
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pedidoServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Marcar pedido como COMPLETADO
    @PutMapping("/{id}/completar")
    public ResponseEntity<Pedido> marcarComoCompletado(@PathVariable Long id) {
        try {
            Pedido pedido = pedidoServices.marcarComoCompletado(id);
            return ResponseEntity.ok(pedido);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // RECHAZAR pedido (devuelve stock automáticamente)
    @PutMapping("/{id}/rechazar")
    public ResponseEntity<Pedido> rechazar(@PathVariable Long id) {
        try {
            Pedido pedido = pedidoServices.rechazarPedido(id); // <-- llamar al método correcto
            return ResponseEntity.ok(pedido);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
