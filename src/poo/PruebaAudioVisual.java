package poo;

import java.nio.file.Path;
import java.nio.file.Paths;
import uni1a.persistencia.GestorCsvContenido;

public class PruebaAudioVisual {
    private static final Path RUTA_CSV_POR_DEFECTO = Paths.get("data", "contenidos_audiovisuales.csv");

    public static void main(String[] args) {
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        GestorCsvContenido gestorCsv = new GestorCsvContenido();
        ControladorAudiovisual controlador = new ControladorAudiovisual(catalogo, gestorCsv, gestorCsv);
        VistaConsola vista = new VistaConsola(controlador, RUTA_CSV_POR_DEFECTO);

        controlador.cargarDatosIniciales();
        vista.iniciar();
    }
}