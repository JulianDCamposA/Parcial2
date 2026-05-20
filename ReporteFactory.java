public class ReporteFactory {

    public Reporte crearReporte(String tipo) {

        if (tipo == null || tipo.trim().isEmpty()) {
            ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
            tipo = config.getFormatoPorDefecto();
        }

        if (tipo.equalsIgnoreCase("pdf")) {
            return new ReportePDF();
        } else if (tipo.equalsIgnoreCase("excel")) {
            return new ReporteExcel();
        } else if (tipo.equalsIgnoreCase("html")) {
            return new ReporteHTML();
        } else {
            throw new IllegalArgumentException(" El formato '" + tipo + "' no es valido.");
        }
    }
}