package com.trajes3dweb.proyectotrajes.services;

import java.util.List;
import com.trajes3dweb.proyectotrajes.entities.Usuario;

public interface UsuarioServices {

    Usuario crear(Usuario usuario);

    Usuario obtenerId(Long id);

    List<Usuario> listarTodas();

    void eliminar(Long id);

    Usuario actualizar(Long id, Usuario usuarioActualizado);

    Usuario desactivar(Long id);

    Usuario login(String email, String password);

    Usuario activar(Long id);
}


