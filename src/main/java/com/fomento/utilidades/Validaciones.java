package com.fomento.utilidades;

import java.util.regex.Pattern;

// Validaciones sencillas con regex
public class Validaciones {
    private static final Pattern USUARIO = Pattern.compile("^[a-zA-Z0-9_]{3,20}$");
    private static final Pattern EMAIL = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");
    private static final Pattern MONTO = Pattern.compile("^\\d+(\\.\\d{1,2})?$"); // numeros con 2 decimales

    public static boolean usuarioValido(String u) { return u!=null && USUARIO.matcher(u).matches(); }
    public static boolean emailValido(String e) { return e==null || e.isBlank() || EMAIL.matcher(e).matches(); }
    public static boolean montoValido(String m) { try { return m!=null && MONTO.matcher(m).matches() && Double.parseDouble(m)>0; } catch(Exception ex) { return false; } }
}
