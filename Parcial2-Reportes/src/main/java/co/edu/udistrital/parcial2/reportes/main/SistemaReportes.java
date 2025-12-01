package co.edu.udistrital.parcial2.reportes.main;

import co.edu.udistrital.parcial2.reportes.modelo.Reporte;
import co.edu.udistrital.parcial2.reportes.factory.ReporteFactory;
import co.edu.udistrital.parcial2.reportes.decorator.*;
import co.edu.udistrital.parcial2.reportes.config.ConfiguracionSistema;

/**
 * Clase principal que demuestra el uso de los patrones de diseño:
 * - Factory Method: Para crear diferentes tipos de reportes
 * - Decorator: Para añadir características opcionales a los reportes
 * - Singleton: Para manejar la configuración global del sistema
 */
public class SistemaReportes {
    /**
     * Método principal que ejecuta las demostraciones de los tres patrones.
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE GENERACION DE REPORTES ===\n");
        
        // 3.3 Acceso a la configuración del sistema
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        System.out.println("Configuracion inicial:");
        System.out.println(config);
        System.out.println();
        
        // 1.4 Demostración del Factory Method
        System.out.println("--- FACTORY METHOD ---");
        ReporteFactory factory = new ReporteFactory();
        
        // Crear diferentes tipos de reportes
        Reporte reportePdf = factory.crearReporte("PDF");
        Reporte reporteExcel = factory.crearReporte("EXCEL");
        Reporte reporteHtml = factory.crearReporte("HTML");
        
        System.out.println(reportePdf.generarContenido());
        System.out.println(reporteExcel.generarContenido());
        System.out.println(reporteHtml.generarContenido());
        System.out.println();
        
        // 2.3 Demostración del Decorator
        System.out.println("--- DECORATOR PATTERN ---");
        
        // Reporte simple
        Reporte reporteSimple = factory.crearReporte("PDF");
        System.out.println("Reporte simple:");
        System.out.println(reporteSimple.generarContenido());
        System.out.println();
        
        // Reporte con encabezado
        Reporte reporteConEncabezado = new EncabezadoDecorador(
            factory.crearReporte("PDF"), 
            "Reporte Financiero Q4 2025"
        );
        System.out.println("Reporte con encabezado:");
        System.out.println(reporteConEncabezado.generarContenido());
        System.out.println();
        
        // Reporte con múltiples decoradores
        Reporte reporteCompleto = new PieConFechaDecorador(
            new MarcaAguaDecorador(
                new EncabezadoDecorador(
                    factory.crearReporte("EXCEL"),
                    "Ventas Anuales 2025"
                )
            )
        );
        System.out.println("Reporte con encabezado, marca de agua y pie de fecha:");
        System.out.println(reporteCompleto.generarContenido());
        System.out.println();
        
        // 3.3 Demostración del Singleton - Modificar configuración
        System.out.println("--- SINGLETON PATTERN ---");
        System.out.println("Modificando configuracion del sistema...");
        config.setDirectorioSalida("C:/MisReportes");
        config.setFormatoPorDefecto("EXCEL");
        config.setMostrarMarcaAgua(false);
        
        // Verificar que la configuración es única
        ConfiguracionSistema config2 = ConfiguracionSistema.getInstancia();
        System.out.println("Son la misma instancia? " + (config == config2));
        System.out.println("Nueva configuracion:");
        System.out.println(config2);
        System.out.println();
        
        // Crear reporte con nueva configuración
        Reporte reporteSinMarca = new MarcaAguaDecorador(
            factory.crearReporte(config.getFormatoPorDefecto())
        );
        System.out.println("Reporte con marca de agua desactivada:");
        System.out.println(reporteSinMarca.generarContenido());
        System.out.println();
        
        System.out.println("Directorio de salida configurado: " + config.getDirectorioSalida());
    }
}
