package com.trajes3dweb.proyectotrajes.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.trajes3dweb.proyectotrajes.entities.Usuario;

public interface UsuarioRepositories extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByEmail(String email);
    boolean existsByEmail(String email);
}