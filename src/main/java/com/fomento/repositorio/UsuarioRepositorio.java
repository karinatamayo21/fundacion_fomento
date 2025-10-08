package com.fomento.repositorio;

import com.fomento.dominio.Usuario;
import java.util.List;

// Interfaz simple para repositorio de usuarios (CRUD)
public interface UsuarioRepositorio {
    Usuario crear(Usuario u) throws Exception;
    List<Usuario> listar() throws Exception;
    Usuario buscarPorUsername(String username) throws Exception;
    Usuario buscarPorId(Long id) throws Exception;
    boolean borrar(Long id) throws Exception;
}
