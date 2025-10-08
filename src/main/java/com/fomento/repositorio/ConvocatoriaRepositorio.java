package com.fomento.repositorio;

import com.fomento.dominio.Convocatoria;
import java.util.List;

public interface ConvocatoriaRepositorio {
    Convocatoria crear(Convocatoria c) throws Exception;
    List<Convocatoria> listar() throws Exception;
    Convocatoria buscarPorId(Long id) throws Exception;
    boolean borrar(Long id) throws Exception;
}
