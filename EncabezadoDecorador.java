public class EncabezadoDecorador extends ReporteDecorador {
    private String textoEncabezado;

    public EncabezadoDecorador(Reporte reporte, String textoEncabezado) {
        super(reporte);
        this.textoEncabezado = textoEncabezado;
    }

    @Override
    public String generarContenido() {
        return "[ENCABEZADO: " + textoEncabezado + "] " + super.generarContenido();
    }
}