package com.fomento.main;

import com.fomento.dominio.*;
import com.fomento.servicio.*;
import com.fomento.servicio.impl.*;
import com.fomento.utilidades.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final UsuarioServicio usuarioServicio = new UsuarioServicioImpl();
    private static final ConvocatoriaServicio convocatoriaServicio = new ConvocatoriaServicioImpl();
    private static final InscripcionServicio inscripcionServicio = new InscripcionServicioImpl();
    private static final DonacionServicio donacionServicio = new DonacionServicioImpl();

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Fundación Fomento===");
            System.out.println("1) Registrarse");
            System.out.println("2) Iniciar sesión");
            System.out.println("3) Salir");
            System.out.print("Opción: "); String o = sc.nextLine();
            if (o.equals("1")) registro(sc);
            else if (o.equals("2")) login(sc);
            else break;
        }
        sc.close();
        System.out.println("Fin"); 
    }

    private static void registro(Scanner sc) {
        try {
            System.out.println("Registro nuevo usuario:");
            System.out.print("Usuario (login): ");String user = sc.nextLine();
            System.out.print("Nombre completo: "); String name = sc.nextLine();
            System.out.print("Email (opcional): "); String email = sc.nextLine();
            System.out.print("Contraseña: "); String pass = sc.nextLine();
            System.out.print("Rol (ESTUDIANTE/DONANTE): "); String rol = sc.nextLine().trim().toUpperCase();
            if (!Validaciones.usuarioValido(user)) { System.out.println("Usuario inválido"); return; }
            if (!Validaciones.emailValido(email)) { System.out.println("Email inválido"); return; }
            Usuario u = new Usuario(); u.setUsername(user); u.setPassword(pass); u.setFullname(name); u.setEmail(email); 
            u.setRole(rol.equals("DONANTE")?Rol.DONANTE:Rol.ESTUDIANTE);
            usuarioServicio.registrar(u);
            System.out.println("Usuario registrado: " + u);
        } catch (Exception e) { System.out.println("Error registro: " + e.getMessage()); }
    }

    private static void login(Scanner sc) {
        try {
            System.out.print("Usuario: "); String user = sc.nextLine();
            System.out.print("Contraseña: "); String pass = sc.nextLine();
            Usuario u = usuarioServicio.autenticar(user, pass);
            if (u == null) { System.out.println("Credenciales incorrectas"); return; }
            System.out.println("Bienvenido: " + u.getFullname() + " (" + u.getRole() + ")");
            if (u.getRole() == Rol.ADMINISTRADOR) menuAdmin(sc, u);
            else if (u.getRole() == Rol.ESTUDIANTE) menuEstudiante(sc, u);
            else menuDonante(sc, u);
        } catch (Exception e) { System.out.println("Error login: " + e.getMessage()); }
    }

    private static void menuAdmin(Scanner sc, Usuario admin) {
        while (true) {
            try {
                System.out.println("\n--- MENU ADMIN ---");
                System.out.println("1) Crear convocatoria");
                System.out.println("2) Listar convocatoria");
                System.out.println("3) Eliminar convocatoria");
                System.out.println("4) Ver inscripciones") ;
                System.out.println("5) Ver donaciones") ;
                System.out.println("6) Salir sesión");
                System.out.print("Opción: "); String o = sc.nextLine();
                if (o.equals("1")) {
                    System.out.print("Titulo: "); String t = sc.nextLine();
                    System.out.print("Descripcion: "); String d = sc.nextLine();
                    Convocatoria c = new Convocatoria(); c.setTitulo(t); c.setDescripcion(d); convocatoriaServicio.crear(c);
                    System.out.println("Convocatoria creada: " + c);
                } else if (o.equals("2")) {
                    convocatoriaServicio.listar().forEach(System.out::println);
                } else if (o.equals("3")) {
                    System.out.print("Id a borrar: "); Long id = Long.parseLong(sc.nextLine());
                    convocatoriaServicio.borrar(id); System.out.println("Se ha eliminado= "+id);
                } else if (o.equals("4")) {
                    inscripcionServicio.listarTodasConDetalles().forEach(System.out::println);
                } else if (o.equals("5")) {
                    List<Donacion> dons = donacionServicio.listarTodas();
                    dons.forEach(System.out::println);
                    System.out.print("Exportar CSV? (s/n): "); String ex = sc.nextLine();
                    if (ex.equalsIgnoreCase("s")) ExportadorCSV.exportarDonaciones(dons, "donaciones.csv");
                } else break;
            } catch (Exception e) { System.out.println("Error admin: " + e.getMessage()); }
        }
    }

    private static void menuEstudiante(Scanner sc, Usuario u) {
        while (true) {
            try {
                System.out.println("\n--- MENU ESTUDIANTE ---");
                System.out.println("1) Ver convocatoria");
                System.out.println("2) Inscribirme por id");
                System.out.println("3) Ver mis inscripciones" +
                        "");
                System.out.println("4) Cerrar sesión");
                System.out.print("Opción: "); String o = sc.nextLine();
                if (o.equals("1")) convocatoriaServicio.listar().forEach(System.out::println);
                else if (o.equals("2")) {
                    System.out.print("Id convocatoria: "); Long id = Long.parseLong(sc.nextLine());
                    Inscripcion r = new Inscripcion(); r.setUsuario_id(u.getId()); r.setConvocatoria_id(id); inscripcionServicio.inscribir(r);
                    System.out.println("Inscrito si todo bien (chequear BD).");
                } else if (o.equals("3")) inscripcionServicio.listarPorUsuario(u.getId()).forEach(System.out::println);
                else break;
            } catch (Exception e) { System.out.println("Error estudiante: " + e.getMessage()); }
        }
    }

    private static void menuDonante(Scanner sc, Usuario u) {
        while (true) {
            try {
                System.out.println("\n--- MENU DONANTE ---");
                System.out.println("1) Ver convocatoria");
                System.out.println("2) Donar por id convocatoria") ;
                System.out.println("3) Cerrar sesión");
                System.out.print("Opción: "); String o = sc.nextLine();
                if (o.equals("1")) convocatoriaServicio.listar().forEach(System.out::println);
                else if (o.equals("2")) {
                    System.out.print("Id convocatoria: "); Long id = Long.parseLong(sc.nextLine());
                    System.out.print("Monto: "); String m = sc.nextLine();
                    if (!Validaciones.montoValido(m)) { System.out.println("Monto no valido"); continue; }
                    System.out.print("Nombre para recibo: "); String nombre = sc.nextLine();
                    System.out.print("Email para recibo: "); String email = sc.nextLine();
                    Donacion d = new Donacion(); d.setUsuario_id(u.getId()); d.setConvocatoria_id(id); d.setMonto(new BigDecimal(m)); d.setNombreDonante(nombre); d.setEmailDonante(email);
                    donacionServicio.donar(d);
                    System.out.println("Gracias por la donacion, id="+d.getId());
                } else break;
            } catch (Exception e) { System.out.println("Error donante: " + e.getMessage()); }
        }
    }
}
