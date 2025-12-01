package co.edu.udistrital.parcial2.reportes.factory;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Implementación de reporte en formato Excel.
 */
public class ReporteExcel implements Reporte {
    @Override
    public String generarContenido() {
        return "Generando reporte en formato Excel";
    }
}