package co.edu.udistrital.parcial2.reportes.config;

/**
 * Singleton que mantiene la configuración global del sistema de reportes.
 * Garantiza una única instancia de configuración en toda la aplicación.
 */
public class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;
    
    private String directorioSalida;
    private String formatoPorDefecto;
    private boolean mostrarMarcaAgua;
    
    /**
     * Constructor privado que inicializa los valores por defecto.
     * Previene la creación de instancias desde fuera de la clase.
     */
    private ConfiguracionSistema() {
        this.directorioSalida = "./reportes";
        this.formatoPorDefecto = "PDF";
        this.mostrarMarcaAgua = true;
    }
    
    /**
     * Obtiene la única instancia de la configuración del sistema.
     * Implementación thread-safe del patrón Singleton.
     * @return La instancia única de ConfiguracionSistema
     */
    public static synchronized ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }
    
    // Getters y Setters
    public String getDirectorioSalida() {
        return directorioSalida;
    }
    
    public void setDirectorioSalida(String directorioSalida) {
        this.directorioSalida = directorioSalida;
    }
    
    public String getFormatoPorDefecto() {
        return formatoPorDefecto;
    }
    
    public void setFormatoPorDefecto(String formatoPorDefecto) {
        this.formatoPorDefecto = formatoPorDefecto;
    }
    
    public boolean isMostrarMarcaAgua() {
        return mostrarMarcaAgua;
    }
    
    public void setMostrarMarcaAgua(boolean mostrarMarcaAgua) {
        this.mostrarMarcaAgua = mostrarMarcaAgua;
    }
    
    @Override
    public String toString() {
        return "ConfiguracionSistema{" +
               "directorioSalida='" + directorioSalida + '\'' +
               ", formatoPorDefecto='" + formatoPorDefecto + '\'' +
               ", mostrarMarcaAgua=" + mostrarMarcaAgua +
               '}';
    }
}