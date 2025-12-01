package co.edu.udistrital.parcial2.reportes.factory;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Implementación de reporte en formato HTML.
 */
public class ReporteHTML implements Reporte {
    @Override
    public String generarContenido() {
        return "Generando reporte en formato HTML";
    }
}
