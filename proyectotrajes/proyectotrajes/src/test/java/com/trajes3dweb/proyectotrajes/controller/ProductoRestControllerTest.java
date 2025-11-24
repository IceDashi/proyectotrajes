package com.trajes3dweb.proyectotrajes.controller;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.doNothing;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.trajes3dweb.proyectotrajes.entities.Categoria;
import com.trajes3dweb.proyectotrajes.entities.Producto;
import com.trajes3dweb.proyectotrajes.services.ProductoServices;
import com.fasterxml.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
public class ProductoRestControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ProductoServices productoServices;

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

        productosLista.add(p1);
        productosLista.add(p2);
    }

    @Test
    public void testListarProductos() throws Exception {
        when(productoServices.listarTodas()).thenReturn(productosLista);

        mockMvc.perform(get("/api/productos")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$.length()").value(2));
    }

    @Test
    public void testObtenerProductoPorId() throws Exception {
        Producto producto = productosLista.get(0);
        
        when(productoServices.obtenerId(1L)).thenReturn(producto);

        mockMvc.perform(get("/api/productos/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Máscara Iron Man"))
                .andExpect(jsonPath("$.precio").value(50000));
    }

    @Test
    public void testCrearProducto() throws Exception {
        Producto nuevoProducto = new Producto();
        nuevoProducto.setNombre("Máscara Deadpool");
        nuevoProducto.setDescripcion("Máscara Deadpool roja");
        nuevoProducto.setPrecio(40000L);
        nuevoProducto.setStock(8);
        nuevoProducto.setCategoria(categoria);

        Producto productoGuardado = new Producto();
        productoGuardado.setId(3L);
        productoGuardado.setNombre(nuevoProducto.getNombre());
        productoGuardado.setDescripcion(nuevoProducto.getDescripcion());
        productoGuardado.setPrecio(nuevoProducto.getPrecio());
        productoGuardado.setStock(nuevoProducto.getStock());
        productoGuardado.setActivo(true);
        productoGuardado.setCategoria(categoria);

        when(productoServices.crear(any(Producto.class))).thenReturn(productoGuardado);

        mockMvc.perform(post("/api/productos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(nuevoProducto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(3))
                .andExpect(jsonPath("$.nombre").value("Máscara Deadpool"));
    }

    @Test
    public void testActualizarProducto() throws Exception {
        Producto productoActualizado = new Producto();
        productoActualizado.setDescripcion("Máscara Iron Man actualizada");
        productoActualizado.setPrecio(55000L);

        Producto productoResultado = productosLista.get(0);
        productoResultado.setDescripcion(productoActualizado.getDescripcion());
        productoResultado.setPrecio(productoActualizado.getPrecio());

        when(productoServices.actualizar(eq(1L), any(Producto.class))).thenReturn(productoResultado);

        mockMvc.perform(put("/api/productos/1")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(productoActualizado)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.descripcion").value("Máscara Iron Man actualizada"))
                .andExpect(jsonPath("$.precio").value(55000));
    }

    @Test
    public void testEliminarProducto() throws Exception {
        doNothing().when(productoServices).eliminar(1L);

        mockMvc.perform(delete("/api/productos/1")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isNoContent());
    }

    @Test
    public void testDesactivarProducto() throws Exception {
        Producto producto = productosLista.get(0);
        producto.setActivo(false);

        when(productoServices.desactivar(1L)).thenReturn(producto);

        mockMvc.perform(patch("/api/productos/1/desactivar")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activo").value(false));
    }

    @Test
    public void testActivarProducto() throws Exception {
        Producto producto = productosLista.get(0);
        producto.setActivo(true);

        when(productoServices.activar(1L)).thenReturn(producto);

        mockMvc.perform(patch("/api/productos/1/activar")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.activo").value(true));
    }
}