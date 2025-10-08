package com.fomento.servicio;

import com.fomento.dominio.Usuario;
import java.util.List;

public interface UsuarioServicio {
    Usuario registrar(Usuario u) throws Exception;
    Usuario autenticar(String username, String password) throws Exception;
    List<Usuario> listar() throws Exception;
    Usuario buscarPorId(Long id) throws Exception;
}
