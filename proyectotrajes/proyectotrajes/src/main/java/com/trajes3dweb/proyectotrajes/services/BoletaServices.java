package com.trajes3dweb.proyectotrajes.services;

import java.util.List;

import com.trajes3dweb.proyectotrajes.entities.Boleta;

public interface BoletaServices {
    Boleta generarBoleta(Long pedidoId);
    List<Boleta> listarBoletasUsuario(Long usuarioId);
    List<Boleta> listarTodas();
}

