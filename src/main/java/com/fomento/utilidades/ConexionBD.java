package com.fomento.utilidades;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

// Conexion simple, editar usuario/clave según tu MySQL local
public class ConexionBD {
    private static final String URL = "jdbc:mysql://localhost:3306/fomentodb";
    private static final String USER = "root";
    private static final String PASS = "Sami_1723";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
