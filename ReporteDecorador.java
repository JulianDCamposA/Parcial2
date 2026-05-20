public abstract class ReporteDecorador implements Reporte {
    protected Reporte reporteBase; 

    public ReporteDecorador(Reporte reporte) {
        this.reporteBase = reporte;
    }

    @Override
    public String generarContenido() {
        return reporteBase.generarContenido();
    }
}