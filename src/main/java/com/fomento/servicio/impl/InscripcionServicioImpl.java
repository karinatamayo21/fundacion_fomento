package com.fomento.servicio.impl;

import com.fomento.dominio.Inscripcion;
import com.fomento.repositorio.jdbc.InscripcionRepositorioJdbc;
import com.fomento.servicio.InscripcionServicio;

import java.util.List;

public class InscripcionServicioImpl implements InscripcionServicio {

    private final InscripcionRepositorioJdbc repo = new InscripcionRepositorioJdbc();

    @Override
    public Inscripcion inscribir(Inscripcion i) throws Exception { return repo.crear(i); }

    @Override
    public List<Inscripcion> listarPorUsuario(Long usuario_id) throws Exception { return repo.listarPorUsuario(usuario_id); }

    @Override
    public List<Inscripcion> listarTodasConDetalles() throws Exception { return repo.listarTodasConDetalles(); }
}
