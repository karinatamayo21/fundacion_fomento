package com.fomento.servicio.impl;

import com.fomento.dominio.Convocatoria;
import com.fomento.repositorio.jdbc.ConvocatoriaRepositorioJdbc;
import com.fomento.servicio.ConvocatoriaServicio;

import java.util.List;

public class ConvocatoriaServicioImpl implements ConvocatoriaServicio {
    private final ConvocatoriaRepositorioJdbc repo = new ConvocatoriaRepositorioJdbc();

    @Override
    public Convocatoria crear(Convocatoria c) throws Exception { return repo.crear(c); }

    @Override
    public List<Convocatoria> listar() throws Exception { return repo.listar(); }

    @Override
    public Convocatoria buscarPorId(Long id) throws Exception { return repo.buscarPorId(id); }

    @Override
    public boolean borrar(Long id) throws Exception { return repo.borrar(id); }
}
