package com.fomento.utilidades;

import com.fomento.dominio.Donacion;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;

import java.io.FileWriter;
import java.util.List;

// Exportador simple para donaciones: recibe lista de Donacion y escribe CSV
public class ExportadorCSV {
    public static void exportarDonaciones(List<Donacion> donaciones, String ruta) throws Exception {
        CSVFormat formato = CSVFormat.DEFAULT.builder().setHeader("id","usuarioId","convocatoriaId","monto","nombreDonante","emailDonante").build();
        try (FileWriter fw = new FileWriter(ruta);
             CSVPrinter printer = new CSVPrinter(fw, formato)) {
            for (Donacion d : donaciones) {
                printer.printRecord(d.getId(), d.getUsuario_id(), d.getConvocatoria_id(), d.getMonto(), d.getNombreDonante(), d.getEmailDonante());
            }
        }
    }

}
