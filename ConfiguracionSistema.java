
public class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;

    private String directorioSalida;
    private String formatoPorDefecto;
    private boolean mostrarMarcaAgua;

    private ConfiguracionSistema() {
        this.directorioSalida = "/salida/reportes/";
        this.formatoPorDefecto = "pdf";
        this.mostrarMarcaAgua = true;
    }

    public static synchronized ConfiguracionSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public String getDirectorioSalida() {
        return directorioSalida;
    }

    public void setDirectorioSalida(String ruta) {
        this.directorioSalida = ruta;
    }

    public String getFormatoPorDefecto() {
        return formatoPorDefecto;
    }

    public void setFormatoPorDefecto(String formato) {
        this.formatoPorDefecto = formato;
    }

    public boolean isMostrarMarcaAgua() {
        return mostrarMarcaAgua;
    }

    public void setMostrarMarcaAgua(boolean habilitado) {
        this.mostrarMarcaAgua = habilitado;
    }
}