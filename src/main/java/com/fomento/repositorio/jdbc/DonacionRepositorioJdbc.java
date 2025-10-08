package com.fomento.repositorio.jdbc;

import com.fomento.dominio.Donacion;
import com.fomento.repositorio.DonacionRepositorio;
import com.fomento.utilidades.ConexionBD;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DonacionRepositorioJdbc implements DonacionRepositorio {

    @Override
    public Donacion crear(Donacion d) throws Exception {
        String sql = "INSERT INTO Donacion (usuario_id,convocatoria_id,monto,nombreDonante,emailDonante) VALUES (?,?,?,?,?)";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setLong(1, d.getUsuario_id());
            ps.setLong(2, d.getConvocatoria_id());
            ps.setBigDecimal(3, d.getMonto());
            ps.setString(4, d.getNombreDonante());
            ps.setString(5, d.getEmailDonante());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) d.setId(rs.getLong(1));
            return d;
        }
    }

    @Override
    public List<Donacion> listarTodasConDetalles() throws Exception {
        List<Donacion> lista = new ArrayList<>();
        String sql = "SELECT don.id, don.usuario_id, don.convocatoria_id, don.monto, don.nombreDonante, don.emailDonante, u.fullname AS usuario, c.titulo AS convocatoria FROM donacion don JOIN usuario u ON don.usuario_id=u.id JOIN convocatoria c ON don.convocatoria_id=c.id";
        try (Connection cn = ConexionBD.getConnection(); PreparedStatement ps = cn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Donacion d = new Donacion();
                d.setId(rs.getLong("id"));
                d.setUsuario_id(rs.getLong("usuario_id"));
                d.setConvocatoria_id(rs.getLong("convocatoria_id"));
                d.setMonto(rs.getBigDecimal("monto"));
                d.setNombreDonante(rs.getString("nombreDonante"));
                d.setEmailDonante(rs.getString("emailDonante"));
                lista.add(d);
            }
        }
        return lista;
    }
}
