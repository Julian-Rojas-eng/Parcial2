package co.edu.udistrital.parcial2.reportes.decorator;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Clase base abstracta para todos los decoradores de reportes.
 * Implementa el patrón Decorator para añadir funcionalidades de forma dinámica.
 */
public abstract class ReporteDecorador implements Reporte {
    /** Reporte que será decorado */
    protected Reporte reporteBase;
    
    /**
     * Constructor que recibe el reporte a decorar.
     * @param reporte Reporte base al que se agregarán características
     */
    public ReporteDecorador(Reporte reporte) {
        this.reporteBase = reporte;
    }
    
    @Override
    public String generarContenido() {
        return reporteBase.generarContenido();
    }
}
