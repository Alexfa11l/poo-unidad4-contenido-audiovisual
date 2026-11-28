package uni1a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private final List<Actor> actores;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        setEstudio(estudio);
        this.actores = new ArrayList<>();
    }

    public Pelicula(int id, String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(id, titulo, duracionEnMinutos, genero);
        setEstudio(estudio);
        this.actores = new ArrayList<>();
    }

    public void agregarActor(Actor actor) {
        if (actor == null) {
            throw new IllegalArgumentException("El actor no puede ser nulo.");
        }
        if (!actores.contains(actor)) {
            actores.add(actor);
        }
    }

    public List<Actor> getActores() {
        return Collections.unmodifiableList(actores);
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        if (estudio == null || estudio.isBlank()) {
            throw new IllegalArgumentException("El estudio no puede estar vacío.");
        }
        this.estudio = estudio.trim();
    }

    @Override
    public String getTipoContenido() {
        return "PELICULA";
    }

    @Override
    public String describirBasico() {
        return String.format("%s | Estudio: %s | Actores: %d",
                super.describirBasico(), estudio, actores.size());
    }

    public String describirDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("Detalles de la película:\n");
        sb.append("  ID: ").append(getId()).append("\n");
        sb.append("  Título: ").append(getTitulo()).append("\n");
        sb.append("  Duración en minutos: ").append(getDuracionEnMinutos()).append("\n");
        sb.append("  Género: ").append(getGenero()).append("\n");
        sb.append("  Estudio: ").append(estudio).append("\n");
        sb.append("  Actores:");

        if (actores.isEmpty()) {
            sb.append(" Sin actores registrados\n");
        } else {
            sb.append("\n");
            for (Actor actor : actores) {
                sb.append("    - ").append(actor).append("\n");
            }
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (!(o instanceof Pelicula otra)) {
            return false;
        }
        return Objects.equals(estudio, otra.estudio);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), estudio);
    }
}