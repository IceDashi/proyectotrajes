package com.trajes3dweb.proyectotrajes.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trajes3dweb.proyectotrajes.entities.Producto;
import com.trajes3dweb.proyectotrajes.services.ProductoServices;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/productos")
public class ProductoRestControllers {

    @Autowired
    private ProductoServices productoServices;

    // Crear producto
    @PostMapping
    public ResponseEntity<Producto> crearProducto(@RequestBody Producto producto) {
        Producto nuevoProducto = productoServices.crear(producto);
        return ResponseEntity.ok(nuevoProducto);
    }

    // Obtener producto por ID
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtenerProductoPorId(@PathVariable Long id) {
        Producto producto = productoServices.obtenerId(id);
        return ResponseEntity.ok(producto);
    }

    // Listar todos los productos
    @GetMapping
    public ResponseEntity<List<Producto>> listarProductos() {
        List<Producto> productos = productoServices.listarTodas();
        return ResponseEntity.ok(productos);
    }

    // Eliminar producto
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarProducto(@PathVariable Long id) {
        productoServices.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // Actualizar producto
    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizarProducto(@PathVariable Long id, @RequestBody Producto productoActualizado) {
        Producto producto = productoServices.actualizar(id, productoActualizado);
        return ResponseEntity.ok(producto);
    }

    // Desactivar producto
    @PatchMapping("/{id}/desactivar")
    public ResponseEntity<Producto> desactivar(@PathVariable Long id) {
        return ResponseEntity.ok(productoServices.desactivar(id));
    }

    // Activar producto
    @PatchMapping("/{id}/activar")
    public ResponseEntity<Producto> activar(@PathVariable Long id) {
        return ResponseEntity.ok(productoServices.activar(id));
    }

    // -----------------------
    // NUEVOS ENDPOINTS STOCK
    // -----------------------

    // Aumentar stock
    @PatchMapping("/{id}/stock/aumentar/{cantidad}")
    public ResponseEntity<Producto> aumentarStock(@PathVariable Long id, @PathVariable int cantidad) {
        Producto producto = productoServices.aumentarStock(id, cantidad);
        return ResponseEntity.ok(producto);
    }

    // Disminuir stock
    @PatchMapping("/{id}/stock/disminuir/{cantidad}")
    public ResponseEntity<Producto> disminuirStock(@PathVariable Long id, @PathVariable int cantidad) {
        Producto producto = productoServices.disminuirStock(id, cantidad);
        return ResponseEntity.ok(producto);
    }
}
