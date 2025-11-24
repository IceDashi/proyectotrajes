package com.trajes3dweb.proyectotrajes.services;

import java.util.List;
import com.trajes3dweb.proyectotrajes.entities.Producto;

public interface ProductoServices {

    Producto crear(Producto producto);
    Producto obtenerId(Long id);
    List<Producto> listarTodas();    
    void eliminar(Long id);
    Producto actualizar(Long id, Producto productoActualizado);
    Producto desactivar(Long id);
    Producto activar(Long id);

    // NUEVOS MÉTODOS PARA MANEJAR STOCK
    Producto aumentarStock(Long id, int cantidad);
    Producto disminuirStock(Long id, int cantidad);
}
