package com.fomento.servicio;

import com.fomento.dominio.Inscripcion;
import java.util.List;

public interface InscripcionServicio {
    Inscripcion inscribir(Inscripcion i) throws Exception;
    List<Inscripcion> listarPorUsuario(Long usuario_id) throws Exception;
    List<Inscripcion> listarTodasConDetalles() throws Exception;
}
