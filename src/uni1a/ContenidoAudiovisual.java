package uni1a;

import java.util.Objects;

public abstract class ContenidoAudiovisual {
    private static int contadorId = 1;

    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        this(generarSiguienteId(), titulo, duracionEnMinutos, genero);
    }

    protected ContenidoAudiovisual(int id, String titulo, int duracionEnMinutos, String genero) {
        validarId(id);
        this.id = id;
        actualizarContadorSiEsMayor(id);
        setTitulo(titulo);
        setDuracionEnMinutos(duracionEnMinutos);
        setGenero(genero);
    }

    private static synchronized int generarSiguienteId() {
        return contadorId++;
    }

    private static synchronized void actualizarContadorSiEsMayor(int idActual) {
        if (idActual >= contadorId) {
            contadorId = idActual + 1;
        }
    }

    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser mayor que cero.");
        }
    }

    private String validarTextoNoVacio(String valor, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' no puede estar vacío.");
        }
        return valor.trim();
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = validarTextoNoVacio(titulo, "titulo");
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        if (duracionEnMinutos <= 0) {
            throw new IllegalArgumentException("La duración en minutos debe ser mayor que cero.");
        }
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = validarTextoNoVacio(genero, "genero");
    }

    public abstract String getTipoContenido();

    public String describirBasico() {
        return String.format("[%s #%d] %s (%s) - %d min",
                getTipoContenido(), id, titulo, genero, duracionEnMinutos);
    }

    @Override
    public String toString() {
        return describirBasico();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ContenidoAudiovisual otro)) {
            return false;
        }
        return id == otro.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}