package co.edu.udistrital.parcial2.reportes.decorator;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;
import co.edu.udistrital.parcial2.reportes.config.ConfiguracionSistema;

/**
 * Decorador que añade una marca de agua al reporte.
 * Respeta la configuración global del sistema.
 */
public class MarcaAguaDecorador extends ReporteDecorador {
    /**
     * Constructor del decorador de marca de agua.
     * @param reporte Reporte a decorar
     */
    public MarcaAguaDecorador(Reporte reporte) {
        super(reporte);
    }
    
    @Override
    public String generarContenido() {
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        String contenido = super.generarContenido();
        
        if (config.isMostrarMarcaAgua()) {
            return contenido + "\n[MARCA DE AGUA: CONFIDENCIAL]";
        }
        return contenido;
    }
}
