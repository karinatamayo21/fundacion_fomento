package com.fomento.repositorio.jdbc;

import com.fomento.dominio.Inscripcion;
import com.fomento.repositorio.InscripcionRepositorio;
import com.fomento.utilidades.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InscripcionRepositorioJdbc implements InscripcionRepositorio {

    @Override
    public Inscripcion crear(Inscripcion r) throws Exception {
        String sql = "INSERT INTO inscripcion (usuario_id,convocatoria_id) VALUES (?,?)";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, r.getUsuario_id());
            ps.setLong(2, r.getConvocatoria_id());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) r.setId(rs.getLong(1));
            return r;
        }
    }

    @Override
    public List<Inscripcion> listarPorUsuario(Long usuario_id) throws Exception {
        List<Inscripcion> lista = new ArrayList<>();

        // CORRECCIÓN en la consulta SQL: usa 'usuarioId' en lugar de 'usuario_id'
        String sql = "SELECT id,usuario_id,convocatoria_id FROM Inscripcion WHERE usuario_id=?";

        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setLong(1, usuario_id);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Inscripcion r = new Inscripcion();
                    r.setId(rs.getLong("id"));

                    // CORRECCIÓN al leer el ResultSet: usa 'usuarioId'
                    r.setUsuario_id(rs.getLong("usuario_id"));

                    r.setConvocatoria_id(rs.getLong("convocatoria_id"));
                    lista.add(r);
                }
            }
        }
        return lista;
    }

    @Override
    public List<Inscripcion> listarTodasConDetalles() throws Exception {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT r.id as id_ins, u.fullname as estudiante, c.titulo as convocatoria FROM inscripcion r JOIN usuario u ON r.usuario_id=u.id JOIN convocatoria c ON r.convocatoria_id=c.id";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Inscripcion r = new Inscripcion();
                r.setId(rs.getLong("id_ins"));
                // datos detallados se muestran en consola, por simplicidad dejamos ids a 0
                r.setUsuario_id(0L);
                r.setConvocatoria_id(0L);
                lista.add(r);
            }
        }
        return lista;
    }
}
