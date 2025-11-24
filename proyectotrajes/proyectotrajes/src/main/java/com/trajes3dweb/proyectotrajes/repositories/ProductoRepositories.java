package com.trajes3dweb.proyectotrajes.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.trajes3dweb.proyectotrajes.entities.Producto;

public interface ProductoRepositories extends CrudRepository<Producto, Long>{

    List<Producto> findByNombreContainingIgnoreCase(String nombre);
    List<Producto> findByCategoria_Id(Long categoriaId);
    List<Producto> findByStockLessThanAndActivoTrue(Integer stock);
}


