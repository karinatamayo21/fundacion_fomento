package com.fomento.repositorio.jdbc;

import com.fomento.dominio.Rol;
import com.fomento.dominio.Usuario;
import com.fomento.repositorio.UsuarioRepositorio;
import com.fomento.utilidades.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// Implementacion JDBC sencilla para que parezca codigo de estudiantes
public class UsuarioRepositorioJdbc implements UsuarioRepositorio {

    @Override
    public Usuario crear(Usuario u) throws Exception {
        String sql = "INSERT INTO usuario (username,password,fullname,email,role) VALUES (?,?,?,?,?)";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getFullname());
            ps.setString(4, u.getEmail());
            ps.setString(5, u.getRole().name());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) u.setId(rs.getLong(1));
            return u;
        }
    }

    @Override
    public List<Usuario> listar() throws Exception {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT id,username,fullname,email,role FROM usuario";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Usuario u = new Usuario();
                u.setId(rs.getLong("id"));
                u.setUsername(rs.getString("username"));
                u.setFullname(rs.getString("fullname"));
                u.setEmail(rs.getString("email"));
                u.setRole(Rol.valueOf(rs.getString("role")));
                lista.add(u);
            }
        }
        return lista;
    }

    @Override
    public Usuario buscarPorUsername(String username) throws Exception {
        String sql = "SELECT id,username,password,fullname,email,role FROM usuario WHERE username=?";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, username);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getLong("id"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setFullname(rs.getString("fullname"));
                    u.setEmail(rs.getString("email"));
                    u.setRole(Rol.valueOf(rs.getString("role")));
                    return u;
                }
            }
        }
        return null;
    }

    @Override
    public Usuario buscarPorId(Long id) throws Exception {
        String sql = "SELECT id,username,password,fullname,email,role FROM usuario WHERE id=?";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setLong(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Usuario u = new Usuario();
                    u.setId(rs.getLong("id"));
                    u.setUsername(rs.getString("username"));
                    u.setPassword(rs.getString("password"));
                    u.setFullname(rs.getString("fullname"));
                    u.setEmail(rs.getString("email"));
                    u.setRole(Rol.valueOf(rs.getString("role")));
                    return u;
                }
            }
        }
        return null;
    }

    @Override
    public boolean borrar(Long id) throws Exception {
        String sql = "DELETE FROM usuario WHERE id=?";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setLong(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
