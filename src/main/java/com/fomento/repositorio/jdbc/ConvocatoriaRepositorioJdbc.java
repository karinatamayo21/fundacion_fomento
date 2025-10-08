package com.fomento.repositorio.jdbc;

import com.fomento.dominio.Convocatoria;
import com.fomento.repositorio.ConvocatoriaRepositorio;
import com.fomento.utilidades.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ConvocatoriaRepositorioJdbc implements ConvocatoriaRepositorio {

    @Override
    public Convocatoria crear(Convocatoria c) throws Exception {
        String sql = "INSERT INTO convocatoria (titulo,descripcion) VALUES (?,?)";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, c.getTitulo());
            ps.setString(2, c.getDescripcion());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) c.setId(rs.getLong(1));
            return c;
        }
    }

    @Override
    public List<Convocatoria> listar() throws Exception {
        List<Convocatoria> lista = new ArrayList<>();
        String sql = "SELECT id,titulo,descripcion FROM convocatoria";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Convocatoria c = new Convocatoria();
                c.setId(rs.getLong("id"));
                c.setTitulo(rs.getString("titulo"));
                c.setDescripcion(rs.getString("descripcion"));
                lista.add(c);
            }
        }
        return lista;
    }

    @Override
    public Convocatoria buscarPorId(Long id) throws Exception {
        String sql = "SELECT id,titulo,descripcion FROM convocatoria WHERE id=?";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setLong(1,id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Convocatoria c = new Convocatoria();
                    c.setId(rs.getLong("id"));
                    c.setTitulo(rs.getString("titulo"));
                    c.setDescripcion(rs.getString("descripcion"));
                    return c;
                }
            }
        }
        return null;
    }

    @Override
    public boolean borrar(Long id) throws Exception {
        String sql = "DELETE FROM convocatoria WHERE id=?";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setLong(1,id);
            return ps.executeUpdate() > 0;
        }
    }
}
