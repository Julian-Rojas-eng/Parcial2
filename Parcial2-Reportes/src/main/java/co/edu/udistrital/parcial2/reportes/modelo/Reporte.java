package co.edu.udistrital.parcial2.reportes.modelo;

/**
 * Interfaz base para todos los tipos de reportes.
 * Define el contrato que deben cumplir todos los reportes del sistema.
 */
public interface Reporte {
    /**
     * Genera el contenido del reporte en su formato específico.
     * @return String con el contenido del reporte
     */
    String generarContenido();
}
