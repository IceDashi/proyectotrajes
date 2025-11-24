package com.trajes3dweb.proyectotrajes.services;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.trajes3dweb.proyectotrajes.entities.Boleta;
import com.trajes3dweb.proyectotrajes.entities.DetalleBoleta;
import com.trajes3dweb.proyectotrajes.entities.DetallePedido;
import com.trajes3dweb.proyectotrajes.entities.Pedido;
import com.trajes3dweb.proyectotrajes.entities.Producto;
import com.trajes3dweb.proyectotrajes.repositories.BoletaRepositories;
import com.trajes3dweb.proyectotrajes.repositories.PedidoRepositories;
import com.trajes3dweb.proyectotrajes.repositories.ProductoRepositories;

@Service
public class PedidoServicesImpl implements PedidoServices {

    @Autowired
    private PedidoRepositories pedidoRepository;

    @Autowired
    private ProductoRepositories productoRepository;

    @Autowired
    private BoletaRepositories boletaRepository;

    @Override
    @Transactional(readOnly = true)
    public List<Pedido> obtenerTodos() {
        return (List<Pedido>) pedidoRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Pedido obtenerPorId(Long id) {
        return pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }

    @Override
    @Transactional
    public Pedido crear(Pedido pedido) {
        for (DetallePedido det : pedido.getDetallePedidos()) {
            if (det.getProducto() == null || det.getProducto().getId() == null) {
                throw new RuntimeException("El detalle del pedido no tiene un producto válido.");
            }

            Producto producto = productoRepository.findById(det.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado: ID " + det.getProducto().getId()));

            if (producto.getStock() < det.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para el producto: " + producto.getNombre());
            }

            det.setNombreProducto(producto.getNombre());
            
            producto.setStock(producto.getStock() - det.getCantidad());
            productoRepository.save(producto);
        }

        double total = pedido.getDetallePedidos()
                .stream()
                .mapToDouble(det -> det.getPrecio() * det.getCantidad())
                .sum();

        pedido.setTotal(total);
        pedido.setEstado("PENDIENTE");
        pedido.setCompletado(false);

        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public Pedido actualizar(Long id, Pedido pedidoActualizado) {
        Pedido pedido = obtenerPorId(id);

        pedido.setUsuario(pedidoActualizado.getUsuario());
        pedido.setDetallePedidos(pedidoActualizado.getDetallePedidos());

        double total = pedidoActualizado.getDetallePedidos()
                .stream()
                .mapToDouble(det -> det.getPrecio() * det.getCantidad())
                .sum();

        pedido.setTotal(total);

        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public void eliminar(Long id) {
        pedidoRepository.deleteById(id);
    }

    @Override
    @Transactional
    public Pedido marcarComoCompletado(Long id) {
        Pedido pedido = obtenerPorId(id);

        // 1. Marcar pedido como completado
        pedido.setCompletado(true);
        pedido.setEstado("COMPLETADO");

        // 2. Verificar si ya existe una boleta para este pedido para no duplicar
        if (boletaRepository.findByPedidoId(pedido.getId()).isEmpty()) {
            
            // 3. Crear la Boleta
            Boleta boleta = new Boleta();
            boleta.setPedido(pedido);
            boleta.setUsuario(pedido.getUsuario());
            boleta.setTotal(pedido.getTotal());
            
            // 4. Crear los detalles de la boleta
            List<DetalleBoleta> detallesBoleta = new ArrayList<>();
            for (DetallePedido detallePedido : pedido.getDetallePedidos()) {
                DetalleBoleta detalleBoleta = new DetalleBoleta();
                detalleBoleta.setNombreProducto(detallePedido.getNombreProducto());
                detalleBoleta.setCantidad(detallePedido.getCantidad());
                detalleBoleta.setPrecio(detallePedido.getPrecio());
                detalleBoleta.setBoleta(boleta); // Establecer la relación inversa
                detallesBoleta.add(detalleBoleta);
            }
            
            // 5. Asignar los detalles a la boleta
            boleta.setDetalles(detallesBoleta);
            
            // 6. Guardar la boleta (los detalles se guardan en cascada)
            boletaRepository.save(boleta);
        }

        return pedidoRepository.save(pedido);
    }

    @Override
    @Transactional
    public Pedido rechazarPedido(Long id) {
        Pedido pedido = obtenerPorId(id);

        if ("RECHAZADO".equals(pedido.getEstado())) {
            return pedido;
        }

        for (DetallePedido det : pedido.getDetallePedidos()) {
            if (det.getProducto() == null || det.getProducto().getId() == null) {
                throw new RuntimeException("DetallePedido sin producto válido");
            }

            Producto producto = productoRepository.findById(det.getProducto().getId())
                    .orElseThrow(() -> new RuntimeException("Producto no encontrado"));

            producto.setStock(producto.getStock() + det.getCantidad());
            productoRepository.save(producto);
        }

        pedido.setCompletado(false);
        pedido.setEstado("RECHAZADO");

        return pedidoRepository.save(pedido);
    }
}
