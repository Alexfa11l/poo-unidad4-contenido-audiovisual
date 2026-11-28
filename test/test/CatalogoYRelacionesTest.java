package test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import poo.CatalogoAudiovisual;
import uni1a.Actor;
import uni1a.Audiolibro;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.Podcast;
import uni1a.SerieDeTV;
import uni1a.Temporada;

class CatalogoYRelacionesTest {
    private CatalogoAudiovisual catalogo;

    @BeforeEach
    void setUp() {
        catalogo = new CatalogoAudiovisual();
    }

    // --- Casos normales ---

    @Test
    void agregarYBuscarContenidoPorIdYTituloFunciona() {
        Pelicula pelicula = new Pelicula("Interestelar", 169, "Ciencia Ficcion", "Paramount");
        pelicula.agregarActor(new Actor("Matthew McConaughey", 55, "Estadounidense"));
        catalogo.agregar(pelicula);

        assertEquals(1, catalogo.cantidadContenidos());
        Optional<ContenidoAudiovisual> porId = catalogo.buscarPorId(pelicula.getId());
        assertTrue(porId.isPresent());
        assertEquals("Interestelar", porId.get().getTitulo());

        List<ContenidoAudiovisual> porTitulo = catalogo.buscarPorTitulo("inter");
        assertEquals(1, porTitulo.size());
        assertEquals(pelicula, porTitulo.get(0));
    }

    @Test
    void relacionesEnPeliculaSerieYDocumentalSeRegistranCorrectamente() {
        Pelicula peli = new Pelicula("Matrix", 136, "Accion", "Warner Bros");
        Actor actor = new Actor("Keanu Reeves", 60, "Canadiense");
        peli.agregarActor(actor);
        assertEquals(1, peli.getActores().size());
        assertTrue(peli.describirDetalles().contains("Keanu Reeves"));

        SerieDeTV serie = new SerieDeTV("Dark", 55, "Misterio", 3);
        serie.agregarTemporada(new Temporada(1, 10));
        assertEquals(1, serie.getTemporadasLista().size());
        assertTrue(serie.describirDetalles().contains("Temporada 1 (10 episodios)"));

        Investigador inv = new Investigador("Jane Goodall", "Primatologia", "Cambridge");
        Documental doc = new Documental("Chimpances", 90, "Naturaleza", "Fauna", inv);
        assertTrue(doc.describirDetalles().contains("Jane Goodall"));

        Podcast pod = new Podcast("Charlas Tech", 40, "Tecnologia", "Luis Diaz", 12);
        Audiolibro audio = new Audiolibro("Duna", 400, "Ciencia Ficcion", "Marta Ruiz", 380);
        assertEquals("PODCAST", pod.getTipoContenido());
        assertEquals("AUDIOLIBRO", audio.getTipoContenido());
    }

    // --- Casos límite ---

    @Test
    void catalogoVacioYEliminacionDeElementoInexistenteDevuelvenValoresEsperados() {
        assertTrue(catalogo.estaVacio());
        assertEquals(0, catalogo.cantidadContenidos());
        assertTrue(catalogo.buscarPorId(999).isEmpty());
        assertTrue(catalogo.buscarPorTitulo("   ").isEmpty());
        assertFalse(catalogo.eliminarPorId(999));
    }

    @Test
    void duracionMinimaValidaDeUnMinutoEsAceptada() {
        Podcast corto = new Podcast("Flash News", 1, "Noticias", "Sofia Vera", 1);
        catalogo.agregar(corto);
        assertEquals(1, corto.getDuracionEnMinutos());
        assertEquals(1, catalogo.cantidadContenidos());
    }

    // --- Casos excepcionales ---

    @Test
    void agregarContenidoDuplicadoONuloLanzaExcepcion() {
        Pelicula p1 = new Pelicula(50, "Origen", 148, "Accion", "Warner");
        Pelicula p2 = new Pelicula(50, "Otra Pelicula", 100, "Drama", "Fox");

        catalogo.agregar(p1);
        assertThrows(IllegalArgumentException.class, () -> catalogo.agregar(null));
        assertThrows(IllegalArgumentException.class, () -> catalogo.agregar(p2));
    }

    @Test
    void datosInvalidosEnEntidadesLanzanExcepcion() {
        assertThrows(IllegalArgumentException.class,
                () -> new Pelicula("   ", 120, "Drama", "Estudio"));
        assertThrows(IllegalArgumentException.class,
                () -> new SerieDeTV("Serie", 0, "Drama", 2));
        assertThrows(IllegalArgumentException.class,
                () -> new Actor("Actor", -5, "Ecuatoriana"));
        assertThrows(IllegalArgumentException.class,
                () -> new Temporada(0, 10));
    }
}