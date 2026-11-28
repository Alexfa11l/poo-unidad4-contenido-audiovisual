package test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import poo.CatalogoAudiovisual;
import poo.ControladorAudiovisual;
import uni1a.Actor;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.SerieDeTV;
import uni1a.Temporada;
import uni1a.persistencia.GestorCsvContenido;

class PersistenciaYControladorTest {
    @TempDir
    Path carpetaTemporal;

    // --- Casos normales ---

    @Test
    void guardarYCargarCsvConservaContenidosYRelaciones() throws IOException {
        CatalogoAudiovisual catalogoOriginal = new CatalogoAudiovisual();
        GestorCsvContenido gestor = new GestorCsvContenido();
        ControladorAudiovisual controlador = new ControladorAudiovisual(catalogoOriginal, gestor, gestor);

        Pelicula peli = controlador.crearPelicula("Inception", 148, "Ciencia Ficcion", "Warner");
        controlador.agregarActorAPelicula(peli.getId(), new Actor("Leonardo DiCaprio", 50, "Estadounidense"));

        SerieDeTV serie = controlador.crearSerieDeTV("Breaking Bad", 47, "Drama", 5);
        controlador.agregarTemporadaASerie(serie.getId(), new Temporada(1, 7));

        Investigador inv = new Investigador("Neil deGrasse Tyson", "Astrofisica", "Princeton");
        controlador.crearDocumental("Cosmos", 45, "Ciencia", "Universo", inv);

        Path archivoCsv = carpetaTemporal.resolve("catalogo_prueba.csv");
        controlador.guardarEnCsv(archivoCsv);
        assertTrue(Files.exists(archivoCsv));

        CatalogoAudiovisual catalogoDestino = new CatalogoAudiovisual();
        ControladorAudiovisual controladorDestino = new ControladorAudiovisual(catalogoDestino, gestor, gestor);
        int cargados = controladorDestino.cargarDesdeCsv(archivoCsv);

        assertEquals(3, cargados);
        List<ContenidoAudiovisual> lista = controladorDestino.listarContenidos();
        assertEquals(3, lista.size());
        assertTrue(lista.get(0) instanceof Pelicula);
        assertEquals(1, ((Pelicula) lista.get(0)).getActores().size());
        assertTrue(lista.get(1) instanceof SerieDeTV);
        assertEquals(1, ((SerieDeTV) lista.get(1)).getTemporadasLista().size());
        assertTrue(lista.get(2) instanceof Documental);
    }

    // --- Casos límite ---

    @Test
    void guardarYLeerCatalogoVacioFuncionaSinErrores() throws IOException {
        GestorCsvContenido gestor = new GestorCsvContenido();
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        ControladorAudiovisual controlador = new ControladorAudiovisual(catalogo, gestor, gestor);

        Path archivoVacio = carpetaTemporal.resolve("vacio.csv");
        controlador.guardarEnCsv(archivoVacio);

        int cargados = controlador.cargarDesdeCsv(archivoVacio);
        assertEquals(0, cargados);
        assertTrue(controlador.listarContenidos().isEmpty());
    }

    // --- Casos excepcionales ---

    @Test
    void leerArchivoInexistenteOLineaCsvCorruptaLanzaExcepcion() throws IOException {
        GestorCsvContenido gestor = new GestorCsvContenido();
        Path noExiste = carpetaTemporal.resolve("no_existe.csv");
        assertThrows(IOException.class, () -> gestor.leerDesdeCsv(noExiste));

        Path archivoCorrupto = carpetaTemporal.resolve("corrupto.csv");
        Files.writeString(archivoCorrupto, "PELICULA;no_es_numero;Titulo;120;Accion;Estudio;\n");
        assertThrows(IllegalArgumentException.class, () -> gestor.leerDesdeCsv(archivoCorrupto));
    }

    @Test
    void asociarActorAUnTipoQueNoEsPeliculaLanzaExcepcion() {
        GestorCsvContenido gestor = new GestorCsvContenido();
        CatalogoAudiovisual catalogo = new CatalogoAudiovisual();
        ControladorAudiovisual controlador = new ControladorAudiovisual(catalogo, gestor, gestor);

        SerieDeTV serie = controlador.crearSerieDeTV("Lost", 42, "Aventura", 6);
        assertThrows(IllegalArgumentException.class,
                () -> controlador.agregarActorAPelicula(serie.getId(), new Actor("Actor", 30, "Chilena")));
    }
}