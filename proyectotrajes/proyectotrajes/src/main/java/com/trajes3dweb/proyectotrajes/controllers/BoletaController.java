package com.trajes3dweb.proyectotrajes.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.trajes3dweb.proyectotrajes.entities.Boleta;
import com.trajes3dweb.proyectotrajes.services.BoletaServices;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/boletas")
public class BoletaController {

    @Autowired
    private BoletaServices boletaService;

    @PostMapping("/{pedidoId}")
    public ResponseEntity<Boleta> generarBoleta(@PathVariable Long pedidoId){
        Boleta boleta = boletaService.generarBoleta(pedidoId);
        return ResponseEntity.status(HttpStatus.CREATED).body(boleta);
    }

    @GetMapping("/usuario/{usuarioId}")
    public ResponseEntity<List<Boleta>> listarBoletasUsuario(@PathVariable Long usuarioId){
        List<Boleta> boletas = boletaService.listarBoletasUsuario(usuarioId);
        return ResponseEntity.ok(boletas);
    }

    @GetMapping
    public ResponseEntity<List<Boleta>> listarTodas(){
        return ResponseEntity.ok(boletaService.listarTodas());
    }
}
