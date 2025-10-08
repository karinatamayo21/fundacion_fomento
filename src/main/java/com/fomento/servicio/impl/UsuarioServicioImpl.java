package com.fomento.servicio.impl;

import com.fomento.dominio.Usuario;
import com.fomento.repositorio.jdbc.UsuarioRepositorioJdbc;
import com.fomento.servicio.UsuarioServicio;

import java.util.List;

// Implementacion directa, sin interfaces complejas para que parezca codigo de inicio
public class UsuarioServicioImpl implements UsuarioServicio {

    private final UsuarioRepositorioJdbc repo = new UsuarioRepositorioJdbc();

    @Override
    public Usuario registrar(Usuario u) throws Exception {
        // validaciones sencillas ya hechas en CLI, aqui solo chequeo duplicado
        if (repo.buscarPorUsername(u.getUsername())!=null) throw new IllegalArgumentException("Usuario ya existe");
        return repo.crear(u);
    }

    @Override
    public Usuario autenticar(String username, String password) throws Exception {
        Usuario u = repo.buscarPorUsername(username);
        if (u!=null && u.getPassword().equals(password)) return u;
        return null;
    }

    @Override
    public List<Usuario> listar() throws Exception { return repo.listar(); }

    @Override
    public Usuario buscarPorId(Long id) throws Exception { return repo.buscarPorId(id); }
}
