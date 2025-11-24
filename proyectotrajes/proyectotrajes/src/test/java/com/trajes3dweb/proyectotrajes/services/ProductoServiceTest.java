package com.trajes3dweb.proyectotrajes.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import com.trajes3dweb.proyectotrajes.entities.Categoria;
import com.trajes3dweb.proyectotrajes.entities.Producto;
import com.trajes3dweb.proyectotrajes.repositories.ProductoRepositories;

@ExtendWith(MockitoExtension.class)
public class ProductoServiceTest {

    @Mock
    private ProductoRepositories productoRepositories;

    @InjectMocks
    private ProductoServicesImpl productoService;

    private List<Producto> productosLista;
    private Categoria categoria;

    @BeforeEach
    public void init() {
        cargarDatos();
    }

    private void cargarDatos() {
        categoria = new Categoria();
        categoria.setId(1L);
        categoria.setNombre("Máscaras");

        productosLista = new ArrayList<>();

        Producto p1 = new Producto();
        p1.setId(1L);
        p1.setNombre("Máscara Iron Man");
        p1.setDescripcion("Máscara Iron Man Mark 85");
        p1.setPrecio(50000L);
        p1.setStock(10);
        p1.setActivo(true);
        p1.setCategoria(categoria);

        Producto p2 = new Producto();
        p2.setId(2L);
        p2.setNombre("Máscara Spider-Man");
        p2.setDescripcion("Máscara Spider-Man clásico");
        p2.setPrecio(35000L);
        p2.setStock(3);
        p2.setActivo(true);
        p2.setCategoria(categoria);

        Producto p3 = new Producto();
        p3.setId(3L);
        p3.setNombre("Máscara Deadpool");
        p3.setDescripcion("Máscara Deadpool roja");
        p3.setPrecio(40000L);
        p3.setStock(0);
        p3.setActivo(false);
        p3.setCategoria(categoria);

        productosLista.add(p1);
        productosLista.add(p2);
        productosLista.add(p3);
    }

    @Test
    public void testListarTodos() {
        when(productoRepositories.findAll()).thenReturn(productosLista);

        List<Producto> resultado = productoService.listarTodas();

        assertNotNull(resultado);
        assertEquals(3, resultado.size());
        verify(productoRepositories, times(1)).findAll();
    }

    @Test
    public void testObtenerPorId() {
        Producto producto = productosLista.get(0);
        when(productoRepositories.findById(1L)).thenReturn(Optional.of(producto));

        Producto resultado = productoService.obtenerId(1L);

        assertNotNull(resultado);
        assertEquals("Máscara Iron Man", resultado.getNombre());
        assertEquals(50000L, resultado.getPrecio());
        verify(productoRepositories, times(1)).findById(1L);
    }

    @Test
    public void testObtenerPorIdNoEncontrado() {
        when(productoRepositories.findById(999L)).thenReturn(Optional.empty());

        Exception exception = assertThrows(RuntimeException.class, () -> {
            productoService.obtenerId(999L);
        });

        assertEquals("Producto no encontrado", exception.getMessage());
    }

    @Test
    public void testCrearProducto() {
        Producto nuevoProducto = new Producto();
        nuevoProducto.setNombre("Máscara Wolverine");
        nuevoProducto.setDescripcion("Máscara Wolverine X-Men");
        nuevoProducto.setPrecio(45000L);
        nuevoProducto.setStock(5);
        nuevoProducto.setCategoria(categoria);

        Producto productoGuardado = new Producto();
        productoGuardado.setId(4L);
        productoGuardado.setNombre(nuevoProducto.getNombre());
        productoGuardado.setDescripcion(nuevoProducto.getDescripcion());
        productoGuardado.setPrecio(nuevoProducto.getPrecio());
        productoGuardado.setStock(nuevoProducto.getStock());
        productoGuardado.setActivo(true);
        productoGuardado.setCategoria(categoria);

        when(productoRepositories.save(any(Producto.class))).thenReturn(productoGuardado);

        Producto resultado = productoService.crear(nuevoProducto);

        assertNotNull(resultado);
        assertEquals(4L, resultado.getId());
        assertEquals("Máscara Wolverine", resultado.getNombre());
        verify(productoRepositories, times(1)).save(any(Producto.class));
    }

    @Test
    public void testActualizarProducto() {
        Producto productoExistente = productosLista.get(0);
        when(productoRepositories.findById(1L)).thenReturn(Optional.of(productoExistente));

        Producto productoActualizado = new Producto();
        productoActualizado.setDescripcion("Máscara Iron Man Mark 50 actualizada");
        productoActualizado.setPrecio(55000L);

        productoExistente.setDescripcion(productoActualizado.getDescripcion());
        productoExistente.setPrecio(productoActualizado.getPrecio());

        when(productoRepositories.save(productoExistente)).thenReturn(productoExistente);

        Producto resultado = productoService.actualizar(1L, productoActualizado);

        assertNotNull(resultado);
        assertEquals("Máscara Iron Man Mark 50 actualizada", resultado.getDescripcion());
        assertEquals(55000L, resultado.getPrecio());
        verify(productoRepositories, times(1)).save(productoExistente);
    }

    @Test
    public void testEliminarProducto() {
        when(productoRepositories.existsById(1L)).thenReturn(true);
        doNothing().when(productoRepositories).deleteById(1L);

        assertDoesNotThrow(() -> productoService.eliminar(1L));
        verify(productoRepositories, times(1)).existsById(1L);
        verify(productoRepositories, times(1)).deleteById(1L);
    }

    @Test
    public void testEliminarProductoNoEncontrado() {
        when(productoRepositories.existsById(999L)).thenReturn(false);

        Exception exception = assertThrows(RuntimeException.class, () -> {
            productoService.eliminar(999L);
        });

        assertEquals("Producto no encontrado", exception.getMessage());
        verify(productoRepositories, never()).deleteById(anyLong());
    }

    @Test
    public void testDesactivarProducto() {
        Producto producto = productosLista.get(0);
        when(productoRepositories.findById(1L)).thenReturn(Optional.of(producto));
        when(productoRepositories.save(producto)).thenReturn(producto);

        Producto resultado = productoService.desactivar(1L);

        assertNotNull(resultado);
        assertFalse(resultado.getActivo());
        verify(productoRepositories, times(1)).save(producto);
    }

    @Test
    public void testActivarProducto() {
        Producto producto = productosLista.get(2);
        producto.setActivo(false);
        when(productoRepositories.findById(3L)).thenReturn(Optional.of(producto));
        when(productoRepositories.save(producto)).thenReturn(producto);

        Producto resultado = productoService.activar(3L);

        assertNotNull(resultado);
        assertTrue(resultado.getActivo());
        verify(productoRepositories, times(1)).save(producto);
    }

    @Test
    public void testProductosStockBajo() {
        List<Producto> stockBajo = new ArrayList<>();
        stockBajo.add(productosLista.get(1)); // Stock = 3

        when(productoRepositories.findByStockLessThanAndActivoTrue(5)).thenReturn(stockBajo);

        List<Producto> resultado = productoRepositories.findByStockLessThanAndActivoTrue(5);

        assertNotNull(resultado);
        assertEquals(1, resultado.size());
        assertTrue(resultado.get(0).getStock() < 5);
    }
}