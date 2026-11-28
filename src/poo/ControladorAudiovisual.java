package poo;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import uni1a.Actor;
import uni1a.Audiolibro;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.Podcast;
import uni1a.SerieDeTV;
import uni1a.Temporada;
import uni1a.persistencia.EscritorContenidoCsv;
import uni1a.persistencia.LectorContenidoCsv;

public class ControladorAudiovisual {
    private final CatalogoAudiovisual catalogo;
    private final LectorContenidoCsv lectorCsv;
    private final EscritorContenidoCsv escritorCsv;

    public ControladorAudiovisual(CatalogoAudiovisual catalogo,
                                  LectorContenidoCsv lectorCsv,
                                  EscritorContenidoCsv escritorCsv) {
        if (catalogo == null) {
            throw new IllegalArgumentException("El catálogo no puede ser nulo.");
        }
        if (lectorCsv == null) {
            throw new IllegalArgumentException("El lector CSV no puede ser nulo.");
        }
        if (escritorCsv == null) {
            throw new IllegalArgumentException("El escritor CSV no puede ser nulo.");
        }
        this.catalogo = catalogo;
        this.lectorCsv = lectorCsv;
        this.escritorCsv = escritorCsv;
    }

    public void cargarDatosIniciales() {
        catalogo.limpiar();

        Pelicula peli = new Pelicula("Avatar", 125, "Accion", "20th Century Studios");
        peli.agregarActor(new Actor("Sam Worthington", 48, "Australiana"));
        peli.agregarActor(new Actor("Zoe Saldana", 46, "Estadounidense"));
        catalogo.agregar(peli);

        SerieDeTV serie = new SerieDeTV("Game of Thrones", 60, "Fantasy", 8);
        serie.agregarTemporada(new Temporada(1, 10));
        serie.agregarTemporada(new Temporada(2, 10));
        catalogo.agregar(serie);

        Investigador inv = new Investigador("Carl Sagan", "Astronomía y Astrofísica", "Universidad de Cornell");
        Documental doc = new Documental("Cosmos", 45, "Science", "Astronomy", inv);
        catalogo.agregar(doc);

        Audiolibro audio = new Audiolibro("El Principito", 2023, "Literatura", "Juan Pérez", 120);
        catalogo.agregar(audio);

        Podcast pod = new Podcast("Tecnología al Día", 30, "Tecnología", "Ana Gómez", 45);
        catalogo.agregar(pod);
    }

    public Pelicula crearPelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        Pelicula pelicula = new Pelicula(titulo, duracionEnMinutos, genero, estudio);
        catalogo.agregar(pelicula);
        return pelicula;
    }

    public SerieDeTV crearSerieDeTV(String titulo, int duracionEnMinutos, String genero, int numeroTemporadas) {
        SerieDeTV serie = new SerieDeTV(titulo, duracionEnMinutos, genero, numeroTemporadas);
        catalogo.agregar(serie);
        return serie;
    }

    public Documental crearDocumental(String titulo, int duracionEnMinutos, String genero,
                                      String tema, Investigador investigador) {
        Documental documental = new Documental(titulo, duracionEnMinutos, genero, tema, investigador);
        catalogo.agregar(documental);
        return documental;
    }

    public Podcast crearPodcast(String titulo, int duracionEnMinutos, String genero,
                                String nombreHost, int numeroEpisodio) {
        Podcast podcast = new Podcast(titulo, duracionEnMinutos, genero, nombreHost, numeroEpisodio);
        catalogo.agregar(podcast);
        return podcast;
    }

    public Audiolibro crearAudiolibro(String titulo, int duracionEnMinutos, String genero,
                                      String narrador, int duracionAudioMinutos) {
        Audiolibro audiolibro = new Audiolibro(titulo, duracionEnMinutos, genero, narrador, duracionAudioMinutos);
        catalogo.agregar(audiolibro);
        return audiolibro;
    }

    public void agregarActorAPelicula(int idPelicula, Actor actor) {
        ContenidoAudiovisual contenido = obtenerContenidoObligatorio(idPelicula);
        if (!(contenido instanceof Pelicula pelicula)) {
            throw new IllegalArgumentException("El ID " + idPelicula + " no corresponde a una película.");
        }
        pelicula.agregarActor(actor);
    }

    public void agregarTemporadaASerie(int idSerie, Temporada temporada) {
        ContenidoAudiovisual contenido = obtenerContenidoObligatorio(idSerie);
        if (!(contenido instanceof SerieDeTV serie)) {
            throw new IllegalArgumentException("El ID " + idSerie + " no corresponde a una serie de TV.");
        }
        serie.agregarTemporada(temporada);
    }

    public void asignarInvestigadorADocumental(int idDocumental, Investigador investigador) {
        ContenidoAudiovisual contenido = obtenerContenidoObligatorio(idDocumental);
        if (!(contenido instanceof Documental documental)) {
            throw new IllegalArgumentException("El ID " + idDocumental + " no corresponde a un documental.");
        }
        documental.setInvestigador(investigador);
    }

    public List<ContenidoAudiovisual> listarContenidos() {
        return catalogo.obtenerTodos();
    }

    public Optional<ContenidoAudiovisual> buscarPorId(int id) {
        return catalogo.buscarPorId(id);
    }

    public List<ContenidoAudiovisual> buscarPorTitulo(String titulo) {
        return catalogo.buscarPorTitulo(titulo);
    }

    public boolean eliminarPorId(int id) {
        return catalogo.eliminarPorId(id);
    }

    public void guardarEnCsv(Path rutaArchivo) throws IOException {
        escritorCsv.guardarEnCsv(rutaArchivo, catalogo.obtenerTodos());
    }

    public int cargarDesdeCsv(Path rutaArchivo) throws IOException {
        List<ContenidoAudiovisual> cargados = lectorCsv.leerDesdeCsv(rutaArchivo);
        catalogo.reemplazarContenidos(cargados);
        return cargados.size();
    }

    private ContenidoAudiovisual obtenerContenidoObligatorio(int id) {
        return catalogo.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe contenido con el ID " + id + "."));
    }
}