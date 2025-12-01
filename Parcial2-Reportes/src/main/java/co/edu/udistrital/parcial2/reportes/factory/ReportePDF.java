package co.edu.udistrital.parcial2.reportes.factory;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Implementación de reporte en formato PDF.
 */
public class ReportePDF implements Reporte {
    @Override
    public String generarContenido() {
        return "Generando reporte en formato PDF";
    }
}
