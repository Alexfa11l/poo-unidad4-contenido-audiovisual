package uni1a.persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import uni1a.Actor;
import uni1a.Audiolibro;
import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.Podcast;
import uni1a.SerieDeTV;
import uni1a.Temporada;

public class GestorCsvContenido implements LectorContenidoCsv, EscritorContenidoCsv {
    private static final String SEPARADOR_CAMPOS = ";";
    private static final String SEPARADOR_ITEMS = "\\|";
    private static final String UNION_ITEMS = "|";
    private static final String SEPARADOR_SUBCAMPOS = "~";
    private static final String REGEX_SUBCAMPOS = "~";

    @Override
    public List<ContenidoAudiovisual> leerDesdeCsv(Path rutaArchivo) throws IOException {
        if (rutaArchivo == null) {
            throw new IllegalArgumentException("La ruta del archivo no puede ser nula.");
        }
        if (!Files.exists(rutaArchivo)) {
            throw new IOException("No se encontró el archivo CSV en: " + rutaArchivo);
        }

        List<ContenidoAudiovisual> cargados = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;

            while ((linea = reader.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank()) {
                    continue;
                }
                ContenidoAudiovisual contenido = parsearLinea(linea, numeroLinea);
                cargados.add(contenido);
            }
        }

        return cargados;
    }

    @Override
    public void guardarEnCsv(Path rutaArchivo, List<ContenidoAudiovisual> contenidos) throws IOException {
        if (rutaArchivo == null) {
            throw new IllegalArgumentException("La ruta del archivo no puede ser nula.");
        }
        if (contenidos == null) {
            throw new IllegalArgumentException("La lista de contenidos no puede ser nula.");
        }

        Path carpetaPadre = rutaArchivo.getParent();
        if (carpetaPadre != null && !Files.exists(carpetaPadre)) {
            Files.createDirectories(carpetaPadre);
        }

        try (BufferedWriter writer = Files.newBufferedWriter(rutaArchivo, StandardCharsets.UTF_8)) {
            for (ContenidoAudiovisual contenido : contenidos) {
                writer.write(formatearLinea(contenido));
                writer.newLine();
            }
        }
    }

    private ContenidoAudiovisual parsearLinea(String linea, int numeroLinea) {
        String[] partes = linea.split(SEPARADOR_CAMPOS, -1);
        if (partes.length < 7) {
            throw new IllegalArgumentException("Línea " + numeroLinea + " inválida: faltan columnas.");
        }

        String tipo = partes[0].trim().toUpperCase();
        int id = parsearEntero(partes[1], "id", numeroLinea);
        String titulo = partes[2].trim();
        int duracion = parsearEntero(partes[3], "duracion", numeroLinea);
        String genero = partes[4].trim();
        String extra1 = partes[5].trim();
        String extra2 = partes[6].trim();
        String relaciones = partes.length >= 8 ? partes[7].trim() : "";

        return switch (tipo) {
            case "PELICULA" -> construirPelicula(id, titulo, duracion, genero, extra1, relaciones);
            case "SERIE_TV" -> construirSerie(id, titulo, duracion, genero, extra1, relaciones, numeroLinea);
            case "DOCUMENTAL" -> construirDocumental(id, titulo, duracion, genero, extra1, relaciones, numeroLinea);
            case "PODCAST" -> construirPodcast(id, titulo, duracion, genero, extra1, extra2, numeroLinea);
            case "AUDIOLIBRO" -> construirAudiolibro(id, titulo, duracion, genero, extra1, extra2, numeroLinea);
            default -> throw new IllegalArgumentException(
                    "Tipo de contenido no soportado en línea " + numeroLinea + ": " + tipo);
        };
    }

    private Pelicula construirPelicula(int id, String titulo, int duracion, String genero,
                                      String estudio, String relaciones) {
        Pelicula pelicula = new Pelicula(id, titulo, duracion, genero, estudio);
        for (Actor actor : parsearActores(relaciones)) {
            pelicula.agregarActor(actor);
        }
        return pelicula;
    }

    private SerieDeTV construirSerie(int id, String titulo, int duracion, String genero,
                                     String numTemporadasTexto, String relaciones, int numeroLinea) {
        int numTemporadas = parsearEntero(numTemporadasTexto, "numeroTemporadas", numeroLinea);
        SerieDeTV serie = new SerieDeTV(id, titulo, duracion, genero, numTemporadas);
        for (Temporada temporada : parsearTemporadas(relaciones, numeroLinea)) {
            serie.agregarTemporada(temporada);
        }
        return serie;
    }

    private Documental construirDocumental(int id, String titulo, int duracion, String genero,
                                           String tema, String relaciones, int numeroLinea) {
        Investigador investigador = parsearInvestigadorUnico(relaciones, numeroLinea);
        return new Documental(id, titulo, duracion, genero, tema, investigador);
    }

    private Podcast construirPodcast(int id, String titulo, int duracion, String genero,
                                     String host, String episodioTexto, int numeroLinea) {
        int episodio = parsearEntero(episodioTexto, "numeroEpisodio", numeroLinea);
        return new Podcast(id, titulo, duracion, genero, host, episodio);
    }

    private Audiolibro construirAudiolibro(int id, String titulo, int duracion, String genero,
                                           String narrador, String duracionAudioTexto, int numeroLinea) {
        int duracionAudio = parsearEntero(duracionAudioTexto, "duracionAudio", numeroLinea);
        return new Audiolibro(id, titulo, duracion, genero, narrador, duracionAudio);
    }

    private List<Actor> parsearActores(String texto) {
        List<Actor> lista = new ArrayList<>();
        if (texto == null || texto.isBlank()) {
            return lista;
        }
        for (String item : texto.split(SEPARADOR_ITEMS)) {
            if (item.isBlank()) {
                continue;
            }
            String[] datos = item.split(REGEX_SUBCAMPOS, -1);
            if (datos.length != 3) {
                throw new IllegalArgumentException("Formato de actor inválido: " + item);
            }
            int edad = Integer.parseInt(datos[1].trim());
            lista.add(new Actor(datos[0].trim(), edad, datos[2].trim()));
        }
        return lista;
    }

    private List<Temporada> parsearTemporadas(String texto, int numeroLinea) {
        List<Temporada> lista = new ArrayList<>();
        if (texto == null || texto.isBlank()) {
            return lista;
        }
        for (String item : texto.split(SEPARADOR_ITEMS)) {
            if (item.isBlank()) {
                continue;
            }
            String[] datos = item.split(REGEX_SUBCAMPOS, -1);
            if (datos.length != 2) {
                throw new IllegalArgumentException("Formato de temporada inválido en línea " + numeroLinea + ": " + item);
            }
            int numTemp = parsearEntero(datos[0].trim(), "numeroTemporada", numeroLinea);
            int episodios = parsearEntero(datos[1].trim(), "cantidadEpisodios", numeroLinea);
            lista.add(new Temporada(numTemp, episodios));
        }
        return lista;
    }

    private Investigador parsearInvestigadorUnico(String texto, int numeroLinea) {
        if (texto == null || texto.isBlank()) {
            return null;
        }
        String[] datos = texto.split(REGEX_SUBCAMPOS, -1);
        if (datos.length != 3) {
            throw new IllegalArgumentException("Formato de investigador inválido en línea " + numeroLinea + ": " + texto);
        }
        return new Investigador(datos[0].trim(), datos[1].trim(), datos[2].trim());
    }

    private String formatearLinea(ContenidoAudiovisual c) {
        if (c == null) {
            throw new IllegalArgumentException("No se puede formatear un contenido nulo.");
        }

        String base = String.join(SEPARADOR_CAMPOS,
                c.getTipoContenido(),
                String.valueOf(c.getId()),
                limpiarTexto(c.getTitulo()),
                String.valueOf(c.getDuracionEnMinutos()),
                limpiarTexto(c.getGenero()));

        if (c instanceof Pelicula pelicula) {
            String actoresTexto = serializarActores(pelicula.getActores());
            return base + SEPARADOR_CAMPOS + limpiarTexto(pelicula.getEstudio())
                    + SEPARADOR_CAMPOS + ""
                    + SEPARADOR_CAMPOS + actoresTexto;
        }
        if (c instanceof SerieDeTV serie) {
            String temporadasTexto = serializarTemporadas(serie.getTemporadasLista());
            return base + SEPARADOR_CAMPOS + serie.getNumeroTemporadas()
                    + SEPARADOR_CAMPOS + ""
                    + SEPARADOR_CAMPOS + temporadasTexto;
        }
        if (c instanceof Documental doc) {
            String invTexto = serializarInvestigador(doc.getInvestigador());
            return base + SEPARADOR_CAMPOS + limpiarTexto(doc.getTema())
                    + SEPARADOR_CAMPOS + ""
                    + SEPARADOR_CAMPOS + invTexto;
        }
        if (c instanceof Podcast pod) {
            return base + SEPARADOR_CAMPOS + limpiarTexto(pod.getNombreHost())
                    + SEPARADOR_CAMPOS + pod.getNumeroEpisodio()
                    + SEPARADOR_CAMPOS + "";
        }
        if (c instanceof Audiolibro audio) {
            return base + SEPARADOR_CAMPOS + limpiarTexto(audio.getNarrador())
                    + SEPARADOR_CAMPOS + audio.getDuracionAudioMinutos()
                    + SEPARADOR_CAMPOS + "";
        }

        throw new IllegalArgumentException("Tipo de contenido no soportado para escritura: " + c.getClass().getName());
    }

    private String serializarActores(List<Actor> actores) {
        List<String> items = new ArrayList<>();
        for (Actor a : actores) {
            items.add(String.join(SEPARADOR_SUBCAMPOS,
                    limpiarTexto(a.getNombre()),
                    String.valueOf(a.getEdad()),
                    limpiarTexto(a.getNacionalidad())));
        }
        return String.join(UNION_ITEMS, items);
    }

    private String serializarTemporadas(List<Temporada> temporadas) {
        List<String> items = new ArrayList<>();
        for (Temporada t : temporadas) {
            items.add(String.join(SEPARADOR_SUBCAMPOS,
                    String.valueOf(t.getNumeroTemporada()),
                    String.valueOf(t.getCantidadEpisodios())));
        }
        return String.join(UNION_ITEMS, items);
    }

    private String serializarInvestigador(Investigador inv) {
        if (inv == null) {
            return "";
        }
        return String.join(SEPARADOR_SUBCAMPOS,
                limpiarTexto(inv.getNombre()),
                limpiarTexto(inv.getEspecialidad()),
                limpiarTexto(inv.getUniversidad()));
    }

    private int parsearEntero(String valor, String campo, int numeroLinea) {
        try {
            return Integer.parseInt(valor.trim());
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(
                    "Valor numérico inválido en '" + campo + "' (línea " + numeroLinea + "): " + valor, ex);
        }
    }

    private String limpiarTexto(String texto) {
        return texto == null ? "" : texto.replace(";", ",").replace("|", "/").replace("~", "-").trim();
    }
}