package com.fomento.dominio;

public class Inscripcion {
    private Long id;
    private Long usuario_id;
    private Long convocatoriaId;

    public Inscripcion() {}
    public Inscripcion(Long id, Long usuario_id, Long convocatoriaId) {
        this.id = id; this.usuario_id = usuario_id; this.convocatoriaId = convocatoriaId;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUsuario_id() { return usuario_id; }
    public void setUsuario_id(Long usuario_id) { this.usuario_id = usuario_id; }
    public Long getConvocatoria_id() { return convocatoriaId; }
    public void setConvocatoria_id(Long convocatoriaId) { this.convocatoriaId = convocatoriaId; }

    @Override

    public String toString() {
        return "Inscripcion: " + id +
                " | UsuarioId: " + usuario_id +
                " | ConvocatoriaId: " + convocatoriaId;
    }
}
