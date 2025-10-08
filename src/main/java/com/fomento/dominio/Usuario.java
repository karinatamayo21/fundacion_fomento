package com.fomento.dominio;

// Usuario extiende Persona: ejemplo de herencia simple
public class Usuario extends Persona {
    private Long id;
    private String username;
    private String password;
    private com.fomento.dominio.Rol role;

    public Usuario() {}

    public Usuario(Long id, String username, String password, String fullname, String email, com.fomento.dominio.Rol role) {
        super(fullname, email);
        this.id = id; this.username = username; this.password = password; this.role = role;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public com.fomento.dominio.Rol getRole() { return role; }
    public void setRole(com.fomento.dominio.Rol role) { this.role = role; }

    @Override
    public String toString() {
        return "Usuario: " + id +
                " | Username: " + username +
                " | Nombre Completo: " + fullname +
                " | Rol: " + role;
    }
}
