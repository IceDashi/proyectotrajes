package com.trajes3dweb.proyectotrajes.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trajes3dweb.proyectotrajes.entities.Producto;
import com.trajes3dweb.proyectotrajes.repositories.ProductoRepositories;

@Service
public class ProductoServicesImpl implements ProductoServices {

    @Autowired
    private ProductoRepositories productoRepositories;

    @Override
    public Producto crear(Producto producto) {
        return productoRepositories.save(producto);
    }

    @Override
    public Producto obtenerId(Long id) {
        return productoRepositories.findById(id)
                .orElseThrow(() -> new RuntimeException("Producto no encontrado"));
    }

    @Override
    public List<Producto> listarTodas() {
        return (List<Producto>) productoRepositories.findAll();
    }

    @Override
    public void eliminar(Long id) {
        if (!productoRepositories.existsById(id)) {
            throw new RuntimeException("Producto no encontrado");
        }
        productoRepositories.deleteById(id);
    }

    @Override
    public Producto actualizar(Long id, Producto productoActualizado) {
        Producto existente = obtenerId(id);
        existente.setDescripcion(productoActualizado.getDescripcion());
        existente.setPrecio(productoActualizado.getPrecio());
        return productoRepositories.save(existente);
    }

    @Override
    public Producto desactivar(Long id) {
        Producto producto = obtenerId(id);
        producto.setActivo(false);
        return productoRepositories.save(producto);
    }

    @Override
    public Producto activar(Long id) {
        Producto producto = obtenerId(id);
        producto.setActivo(true); 
        return productoRepositories.save(producto);
    }

    // -----------------------
    // NUEVOS MÉTODOS STOCK
    // -----------------------
    @Override
    public Producto aumentarStock(Long id, int cantidad) {
        Producto producto = obtenerId(id);

        if (cantidad <= 0) {
            throw new RuntimeException("La cantidad a aumentar debe ser mayor a 0");
        }

        producto.setStock(producto.getStock() + cantidad);
        return productoRepositories.save(producto);
    }

    @Override
    public Producto disminuirStock(Long id, int cantidad) {
        Producto producto = obtenerId(id);

        if (cantidad <= 0) {
            throw new RuntimeException("La cantidad a disminuir debe ser mayor a 0");
        }

        if (producto.getStock() < cantidad) {
            throw new RuntimeException("Stock insuficiente para disminuir");
        }

        producto.setStock(producto.getStock() - cantidad);
        return productoRepositories.save(producto);
    }
}
