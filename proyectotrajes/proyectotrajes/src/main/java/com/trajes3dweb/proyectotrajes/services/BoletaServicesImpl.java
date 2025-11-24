package com.trajes3dweb.proyectotrajes.services;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.trajes3dweb.proyectotrajes.entities.Boleta;
import com.trajes3dweb.proyectotrajes.entities.Pedido;
import com.trajes3dweb.proyectotrajes.repositories.BoletaRepositories;
import com.trajes3dweb.proyectotrajes.repositories.PedidoRepositories;

@Service
public class BoletaServicesImpl implements BoletaServices {

    @Autowired
    private BoletaRepositories boletaRepository;

    @Autowired
    private PedidoRepositories pedidoRepository;

    @Override
    public Boleta generarBoleta(Long pedidoId) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
            .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));

        // Copiar nombre del producto si está vacío
        pedido.getDetallePedidos().forEach(detalle -> {
            if (detalle.getNombreProducto() == null && detalle.getProducto() != null) {
                detalle.setNombreProducto(detalle.getProducto().getNombre());
            }
        });

        Boleta boleta = new Boleta();
        boleta.setPedido(pedido);
        boleta.setUsuario(pedido.getUsuario());
        boleta.setTotal(pedido.getTotal());
        boleta.setFechaEmision(LocalDateTime.now());

        return boletaRepository.save(boleta);
    }

    @Override
    public List<Boleta> listarBoletasUsuario(Long usuarioId) {
        return boletaRepository.findByUsuarioId(usuarioId);
    }

    @Override
    public List<Boleta> listarTodas() {
        return boletaRepository.findAll();
    }
}
