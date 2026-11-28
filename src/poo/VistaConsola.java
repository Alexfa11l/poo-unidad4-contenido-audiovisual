package poo;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import uni1a.Actor;
import uni1a.Audiolibro;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.Podcast;
import uni1a.SerieDeTV;
import uni1a.Temporada;

public class VistaConsola {
    private final ControladorAudiovisual controlador;
    private final Scanner scanner;
    private Path rutaCsvActual;

    public VistaConsola(ControladorAudiovisual controlador, Path rutaCsvInicial) {
        if (controlador == null) {
            throw new IllegalArgumentException("El controlador no puede ser nulo.");
        }
        if (rutaCsvInicial == null) {
            throw new IllegalArgumentException("La ruta CSV inicial no puede ser nula.");
        }
        this.controlador = controlador;
        this.rutaCsvActual = rutaCsvInicial;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenuPrincipal();
            int opcion = leerEntero("Elige una opción: ");
            ejecutando = procesarOpcion(opcion);
        }
        scanner.close();
    }

    private void mostrarMenuPrincipal() {
        System.out.println("\n=== SISTEMA DE CONTENIDO AUDIOVISUAL (MVC) ===");
        System.out.println("Archivo CSV actual: " + rutaCsvActual);
        System.out.println("1. Listar todos los contenidos (resumen)");
        System.out.println("2. Ver detalle completo de un contenido por ID");
        System.out.println("3. Buscar contenidos por título");
        System.out.println("4. Agregar nueva Película");
        System.out.println("5. Agregar nueva Serie de TV");
        System.out.println("6. Agregar nuevo Documental");
        System.out.println("7. Agregar nuevo Podcast");
        System.out.println("8. Agregar nuevo Audiolibro");
        System.out.println("9. Asociar Actor a Película / Temporada a Serie / Investigador a Documental");
        System.out.println("10. Eliminar contenido por ID");
        System.out.println("11. Guardar estado actual en CSV");
        System.out.println("12. Cargar contenidos desde CSV");
        System.out.println("0. Salir");
    }

    private boolean procesarOpcion(int opcion) {
        try {
            return switch (opcion) {
                case 1 -> {
                    listarContenidos();
                    yield true;
                }
                case 2 -> {
                    verDetallePorId();
                    yield true;
                }
                case 3 -> {
                    buscarPorTitulo();
                    yield true;
                }
                case 4 -> {
                    crearPeliculaDesdeConsola();
                    yield true;
                }
                case 5 -> {
                    crearSerieDesdeConsola();
                    yield true;
                }
                case 6 -> {
                    crearDocumentalDesdeConsola();
                    yield true;
                }
                case 7 -> {
                    crearPodcastDesdeConsola();
                    yield true;
                }
                case 8 -> {
                    crearAudiolibroDesdeConsola();
                    yield true;
                }
                case 9 -> {
                    asociarRelacionDesdeConsola();
                    yield true;
                }
                case 10 -> {
                    eliminarContenidoDesdeConsola();
                    yield true;
                }
                case 11 -> {
                    guardarEnCsvDesdeConsola();
                    yield true;
                }
                case 12 -> {
                    cargarDesdeCsvDesdeConsola();
                    yield true;
                }
                case 0 -> {
                    System.out.println("Saliendo del sistema...");
                    yield false;
                }
                default -> {
                    System.out.println("Opción no válida. Intenta de nuevo.");
                    yield true;
                }
            };
        } catch (IllegalArgumentException ex) {
            System.out.println("Error de validación: " + ex.getMessage());
            return true;
        } catch (IOException ex) {
            System.out.println("Error de archivo CSV: " + ex.getMessage());
            return true;
        }
    }

    private void listarContenidos() {
        List<ContenidoAudiovisual> lista = controlador.listarContenidos();
        if (lista.isEmpty()) {
            System.out.println("No hay contenidos registrados.");
            return;
        }
        System.out.println("\n--- Contenidos registrados (" + lista.size() + ") ---");
        for (ContenidoAudiovisual item : lista) {
            System.out.println("  ID " + item.getId() + " -> " + item.describirBasico());
        }
    }

    private void verDetallePorId() {
        int id = leerEntero("Ingresa el ID del contenido: ");
        Optional<ContenidoAudiovisual> encontrado = controlador.buscarPorId(id);
        if (encontrado.isEmpty()) {
            System.out.println("No se encontró ningún contenido con ID " + id + ".");
            return;
        }
        System.out.println();
        System.out.println(describirDetallePolimorfico(encontrado.get()));
    }

    private void buscarPorTitulo() {
        String texto = leerTexto("Ingresa parte del título a buscar: ");
        List<ContenidoAudiovisual> resultados = controlador.buscarPorTitulo(texto);
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron coincidencias para '" + texto + "'.");
            return;
        }
        System.out.println("\n--- Resultados de búsqueda ---");
        for (ContenidoAudiovisual item : resultados) {
            System.out.println("  ID " + item.getId() + " -> " + item.describirBasico());
        }
    }

    private void crearPeliculaDesdeConsola() {
        String titulo = leerTexto("Título: ");
        int duracion = leerEntero("Duración en minutos: ");
        String genero = leerTexto("Género: ");
        String estudio = leerTexto("Estudio: ");

        Pelicula pelicula = controlador.crearPelicula(titulo, duracion, genero, estudio);
        System.out.println("Película creada con ID " + pelicula.getId() + ".");
    }

    private void crearSerieDesdeConsola() {
        String titulo = leerTexto("Título: ");
        int duracion = leerEntero("Duración promedio del episodio en minutos: ");
        String genero = leerTexto("Género: ");
        int temporadas = leerEntero("Número total de temporadas: ");

        SerieDeTV serie = controlador.crearSerieDeTV(titulo, duracion, genero, temporadas);
        System.out.println("Serie de TV creada con ID " + serie.getId() + ".");
    }

    private void crearDocumentalDesdeConsola() {
        String titulo = leerTexto("Título: ");
        int duracion = leerEntero("Duración en minutos: ");
        String genero = leerTexto("Género: ");
        String tema = leerTexto("Tema: ");

        Investigador investigador = solicitarInvestigadorOpcional();
        Documental doc = controlador.crearDocumental(titulo, duracion, genero, tema, investigador);
        System.out.println("Documental creado con ID " + doc.getId() + ".");
    }

    private void crearPodcastDesdeConsola() {
        String titulo = leerTexto("Título: ");
        int duracion = leerEntero("Duración en minutos: ");
        String genero = leerTexto("Género: ");
        String host = leerTexto("Nombre del host: ");
        int episodio = leerEntero("Número de episodio: ");

        Podcast pod = controlador.crearPodcast(titulo, duracion, genero, host, episodio);
        System.out.println("Podcast creado con ID " + pod.getId() + ".");
    }

    private void crearAudiolibroDesdeConsola() {
        String titulo = leerTexto("Título: ");
        int duracion = leerEntero("Duración base en minutos: ");
        String genero = leerTexto("Género: ");
        String narrador = leerTexto("Nombre del narrador: ");
        int duracionAudio = leerEntero("Duración del audio en minutos: ");

        Audiolibro audio = controlador.crearAudiolibro(titulo, duracion, genero, narrador, duracionAudio);
        System.out.println("Audiolibro creado con ID " + audio.getId() + ".");
    }

    private void asociarRelacionDesdeConsola() {
        System.out.println("¿Qué relación deseas agregar?");
        System.out.println("1. Actor a una Película");
        System.out.println("2. Temporada a una Serie de TV");
        System.out.println("3. Investigador a un Documental");
        int tipoRelacion = leerEntero("Elige una opción: ");

        switch (tipoRelacion) {
            case 1 -> {
                int idPelicula = leerEntero("ID de la película: ");
                String nombre = leerTexto("Nombre del actor: ");
                int edad = leerEntero("Edad del actor: ");
                String nacionalidad = leerTexto("Nacionalidad: ");
                controlador.agregarActorAPelicula(idPelicula, new Actor(nombre, edad, nacionalidad));
                System.out.println("Actor agregado correctamente.");
            }
            case 2 -> {
                int idSerie = leerEntero("ID de la serie de TV: ");
                int numTemp = leerEntero("Número de temporada: ");
                int episodios = leerEntero("Cantidad de episodios: ");
                controlador.agregarTemporadaASerie(idSerie, new Temporada(numTemp, episodios));
                System.out.println("Temporada agregada correctamente.");
            }
            case 3 -> {
                int idDoc = leerEntero("ID del documental: ");
                Investigador inv = solicitarInvestigadorObligatorio();
                controlador.asignarInvestigadorADocumental(idDoc, inv);
                System.out.println("Investigador asignado correctamente.");
            }
            default -> System.out.println("Opción de relación no válida.");
        }
    }

    private void eliminarContenidoDesdeConsola() {
        int id = leerEntero("Ingresa el ID a eliminar: ");
        boolean eliminado = controlador.eliminarPorId(id);
        if (eliminado) {
            System.out.println("Contenido eliminado.");
        } else {
            System.out.println("No se encontró un contenido con el ID " + id + ".");
        }
    }

    private void guardarEnCsvDesdeConsola() throws IOException {
        Path ruta = solicitarRutaCsv();
        controlador.guardarEnCsv(ruta);
        rutaCsvActual = ruta;
        System.out.println("Datos guardados correctamente en: " + rutaCsvActual);
    }

    private void cargarDesdeCsvDesdeConsola() throws IOException {
        Path ruta = solicitarRutaCsv();
        int totalCargados = controlador.cargarDesdeCsv(ruta);
        rutaCsvActual = ruta;
        System.out.println("Se cargaron " + totalCargados + " contenidos desde: " + rutaCsvActual);
    }

    private Investigador solicitarInvestigadorOpcional() {
        String respuesta = leerTexto("¿Deseas asociar un investigador ahora? (s/n): ");
        if (!respuesta.equalsIgnoreCase("s")) {
            return null;
        }
        return solicitarInvestigadorObligatorio();
    }

    private Investigador solicitarInvestigadorObligatorio() {
        String nombre = leerTexto("Nombre del investigador: ");
        String especialidad = leerTexto("Especialidad: ");
        String universidad = leerTexto("Universidad: ");
        return new Investigador(nombre, especialidad, universidad);
    }

    private Path solicitarRutaCsv() {
        System.out.println("Ruta actual: " + rutaCsvActual);
        String entrada = leerTexto("Ingresa nueva ruta o presiona ENTER para usar la actual: ");
        if (entrada.isBlank()) {
            return rutaCsvActual;
        }
        return Paths.get(entrada.trim());
    }

    private String describirDetallePolimorfico(ContenidoAudiovisual contenido) {
        if (contenido instanceof Pelicula pelicula) {
            return pelicula.describirDetalles();
        }
        if (contenido instanceof SerieDeTV serie) {
            return serie.describirDetalles();
        }
        if (contenido instanceof Documental documental) {
            return documental.describirDetalles();
        }
        if (contenido instanceof Podcast podcast) {
            return podcast.describirDetalles();
        }
        if (contenido instanceof Audiolibro audiolibro) {
            return audiolibro.describirDetalles();
        }
        return contenido.describirBasico();
    }

    private String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return scanner.nextLine();
    }

    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine();
            try {
                return Integer.parseInt(linea.trim());
            } catch (NumberFormatException ex) {
                System.out.println("Debes ingresar un número entero válido.");
            }
        }
    }
}