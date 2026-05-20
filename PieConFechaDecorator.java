import java.util.Date;

public class PieConFechaDecorator extends ReporteDecorador {

    public PieConFechaDecorator(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        return super.generarContenido() + " [Pie de pagina: Generado el " + new Date() + "";
    }
}