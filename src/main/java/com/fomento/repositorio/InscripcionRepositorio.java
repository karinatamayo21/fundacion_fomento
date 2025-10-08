package com.fomento.repositorio;

import com.fomento.dominio.Inscripcion;
import java.util.List;

public interface InscripcionRepositorio {
    Inscripcion crear(Inscripcion r) throws Exception;
    List<Inscripcion> listarPorUsuario(Long usuario_id) throws Exception;
    List<Inscripcion> listarTodasConDetalles() throws Exception;
}
