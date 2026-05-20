
// Orquestador para ejecutar la simulación interactiva y pruebas de combinación (Punto 1.4, 2.3 y 3.3)
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ReporteFactory fabrica = new ReporteFactory();
        ConfiguracionSistema config = ConfiguracionSistema.getInstancia();

        System.out
                .print("Ingrese formato de reporte (PDF, Excel, HTML) o presione Enter para usar valor por defecto: ");
        String entrada = scanner.nextLine();

        try {

            Reporte miReporte = fabrica.crearReporte(entrada);
            System.out.println("\n-> Objeto base creado: " + miReporte.generarContenido());

            System.out.println("\nAplicando decoradores");

            miReporte = new EncabezadoDecorador(miReporte, "Encabezado de la Empresa ");

            miReporte = new MarcaAguaDecorador(miReporte);

            miReporte = new PieConFechaDecorator(miReporte);

            System.out.println("\n Reporte Procesado");
            System.out.println(miReporte.generarContenido());
            System.out.println("Directorio de guardado configurado: " + config.getDirectorioSalida());
            System.out.println("....");

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } finally {
            scanner.close();
        }
    }
}