package com.trajes3dweb.proyectotrajes.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import com.trajes3dweb.proyectotrajes.entities.Pedido;

public interface PedidoRepositories extends JpaRepository<Pedido, Long> {
}
