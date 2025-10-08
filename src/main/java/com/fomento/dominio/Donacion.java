package com.fomento.dominio;

import java.math.BigDecimal;

public class Donacion {
    private Long id;
    private Long usuario_id;
    private Long convocatoriaId;
    private BigDecimal monto;
    private String nombreDonante;
    private String emailDonante;

    public Donacion() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUsuario_id() { return usuario_id; }
    public void setUsuario_id(Long usuario_id) { this.usuario_id = usuario_id; }
    public Long getConvocatoria_id() { return convocatoriaId; }
    public void setConvocatoria_id(Long convocatoriaId) { this.convocatoriaId = convocatoriaId; }
    public BigDecimal getMonto() { return monto; }
    public void setMonto(BigDecimal monto) { this.monto = monto; }
    public String getNombreDonante() { return nombreDonante; }
    public void setNombreDonante(String nombreDonante) { this.nombreDonante = nombreDonante; }
    public String getEmailDonante() { return emailDonante; }
    public void setEmailDonante(String emailDonante) { this.emailDonante = emailDonante; }

    @Override
    public String toString() {
        return "ID Donación: " + id +
                " | Donante: " + nombreDonante +
                " | ConvocatoriaId: " + convocatoriaId +
                " | Monto: $" + monto;
    }
}
