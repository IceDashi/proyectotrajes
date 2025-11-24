package com.trajes3dweb.proyectotrajes.controllers;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;



@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/upload")
public class UploadRestControllers {

    private static final String UPLOAD_DIR = "uploads/";

    @PostMapping("/imagen")
    public ResponseEntity<String> subirImagen(@RequestParam("file") MultipartFile file) throws IOException {

        // Crear carpeta si no existe
        File carpeta = new File(UPLOAD_DIR);
        if (!carpeta.exists()) carpeta.mkdirs();

        // Nombre único para evitar colisiones
        String nombreArchivo = System.currentTimeMillis() + "_" + file.getOriginalFilename();

        // Ruta donde se almacenará
        Path ruta = Paths.get(UPLOAD_DIR + nombreArchivo);

        // Guardar archivo
        Files.write(ruta, file.getBytes());

        // Retornar el nombre del archivo
        return ResponseEntity.ok(nombreArchivo);
    }
}
