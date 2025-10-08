package com.fomento.servicio;

import com.fomento.dominio.Donacion;
import java.util.List;

public interface DonacionServicio {
    Donacion donar(Donacion d) throws Exception;
    List<Donacion> listarTodas() throws Exception;
}
