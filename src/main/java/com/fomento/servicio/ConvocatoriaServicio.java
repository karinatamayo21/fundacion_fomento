package com.fomento.servicio;

import com.fomento.dominio.Convocatoria;
import java.util.List;

public interface ConvocatoriaServicio {
    Convocatoria crear(Convocatoria c) throws Exception;
    List<Convocatoria> listar() throws Exception;
    Convocatoria buscarPorId(Long id) throws Exception;
    boolean borrar(Long id) throws Exception;
}
