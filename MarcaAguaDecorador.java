public class MarcaAguaDecorador extends ReporteDecorador {

    public MarcaAguaDecorador(Reporte reporte) {
        super(reporte);
    }

    @Override
    public String generarContenido() {
        // Integración con Punto 3.3: Consulta al Singleton si se debe mostrar la marca
        // de agua globalmente
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();
        if (config.isMostrarMarcaAgua()) {
            return super.generarContenido() + " {CON MARCA DE AGUA CONFIDENCIAL}";
        }
        return super.generarContenido();
    }
}