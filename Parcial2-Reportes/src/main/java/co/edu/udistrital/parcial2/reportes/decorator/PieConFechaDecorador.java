package co.edu.udistrital.parcial2.reportes.decorator;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Decorador que añade un pie de página con la fecha de generación.
 */
public class PieConFechaDecorador extends ReporteDecorador {
    /**
     * Constructor del decorador de pie con fecha.
     * @param reporte Reporte a decorar
     */
    public PieConFechaDecorador(Reporte reporte) {
        super(reporte);
    }
    
    @Override
    public String generarContenido() {
        return super.generarContenido() + 
               "\n--- Generado el: " + java.time.LocalDateTime.now() + " ---";
    }
}