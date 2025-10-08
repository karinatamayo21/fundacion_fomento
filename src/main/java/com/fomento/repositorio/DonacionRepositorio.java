package com.fomento.repositorio;

import com.fomento.dominio.Donacion;
import java.util.List;

public interface DonacionRepositorio {
    Donacion crear(Donacion d) throws Exception;
    List<Donacion> listarTodasConDetalles() throws Exception;
}
