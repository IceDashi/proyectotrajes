package com.trajes3dweb.proyectotrajes.services;

import com.trajes3dweb.proyectotrajes.entities.Pedido;
import java.util.List;

public interface PedidoServices {

    List<Pedido> obtenerTodos();

    Pedido obtenerPorId(Long id);

    Pedido crear(Pedido pedido);

    Pedido actualizar(Long id, Pedido pedidoActualizado);

    void eliminar(Long id);

    Pedido marcarComoCompletado(Long id);

    Pedido rechazarPedido(Long id); 
}

