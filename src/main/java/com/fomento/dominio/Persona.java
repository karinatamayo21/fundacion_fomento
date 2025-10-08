package com.fomento.dominio;

// Clase abstracta simple para mostrar herencia (estudiantes principiantes)
public abstract class Persona {
    protected String fullname;
    protected String email;

    public Persona() {}

    public Persona(String fullname, String email) {
        this.fullname = fullname;
        this.email = email;
    }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
