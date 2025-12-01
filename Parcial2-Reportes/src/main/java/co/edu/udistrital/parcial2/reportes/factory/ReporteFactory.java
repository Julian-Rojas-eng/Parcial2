package co.edu.udistrital.parcial2.reportes.factory;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;

/**
 * Factory Method para crear instancias de reportes según el tipo solicitado.
 * Implementa el patrón Factory para desacoplar la creación de objetos.
 */
public class ReporteFactory {
    /**
     * Crea un reporte del tipo especificado.
     * @param tipo Tipo de reporte (PDF, EXCEL, HTML)
     * @return Instancia del reporte solicitado
     * @throws IllegalArgumentException si el tipo no es soportado
     */
    public Reporte crearReporte(String tipo) {
        if (tipo == null || tipo.isEmpty()) {
            return null;
        }
        
        switch (tipo.toUpperCase()) {
            case "PDF":
                return new ReportePDF();
            case "EXCEL":
                return new ReporteExcel();
            case "HTML":
                return new ReporteHTML();
            default:
                throw new IllegalArgumentException("Tipo de reporte no soportado: " + tipo);
        }
    }
}
