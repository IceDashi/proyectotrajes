package com.trajes3dweb.proyectotrajes.config;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {

        // ------------------------------
        // 1) Servir archivos subidos
        // ------------------------------
        Path uploadDir = Paths.get("uploads");
        String uploadPath = uploadDir.toFile().getAbsolutePath();

        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadPath + "/");

        // ------------------------------
        // 2) Servir tu app de React
        // ------------------------------
        Path reactBuildPath = Paths.get("Trajes 3D Web");
        String reactBuildAbsolutePath = reactBuildPath.toFile().getAbsolutePath();

        registry.addResourceHandler("/trajes3dweb/**")
                .addResourceLocations("file:///" + reactBuildAbsolutePath + "/")
                .setCachePeriod(3600);
    }
}



