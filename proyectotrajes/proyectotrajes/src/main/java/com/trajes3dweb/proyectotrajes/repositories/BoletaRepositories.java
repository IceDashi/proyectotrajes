package com.trajes3dweb.proyectotrajes.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.trajes3dweb.proyectotrajes.entities.Boleta;

@Repository
public interface BoletaRepositories extends JpaRepository<Boleta, Long> {

    // Este método busca todas las boletas por usuario
    List<Boleta> findByUsuarioId(Long usuarioId);

    // Este método busca una boleta por el ID del pedido asociado
    Optional<Boleta> findByPedidoId(Long pedidoId);
}
