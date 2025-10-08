package com.fomento.servicio.impl;

import com.fomento.dominio.Donacion;
import com.fomento.repositorio.jdbc.DonacionRepositorioJdbc;
import com.fomento.servicio.DonacionServicio;

import java.util.List;

public class DonacionServicioImpl implements DonacionServicio {

    private final DonacionRepositorioJdbc repo = new DonacionRepositorioJdbc();

    @Override
    public Donacion donar(Donacion d) throws Exception { return repo.crear(d); }

    @Override
    public List<Donacion> listarTodas() throws Exception { return repo.listarTodasConDetalles(); }
}
