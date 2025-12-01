package co.edu.udistrital.parcial2.reportes.decorator;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Decorador que añade un encabezado personalizado al reporte.
 */
public class EncabezadoDecorador extends ReporteDecorador {
    private String textoEncabezado;
    
    /**
     * Constructor del decorador de encabezado.
     * @param reporte Reporte a decorar
     * @param textoEncabezado Texto del encabezado a agregar
     */
    public EncabezadoDecorador(Reporte reporte, String textoEncabezado) {
        super(reporte);
        this.textoEncabezado = textoEncabezado;
    }
    
    @Override
    public String generarContenido() {
        return "=== ENCABEZADO: " + textoEncabezado + " ===\n" + 
               super.generarContenido();
    }
}