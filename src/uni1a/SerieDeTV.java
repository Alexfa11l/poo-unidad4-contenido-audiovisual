package uni1a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class SerieDeTV extends ContenidoAudiovisual {
    private int numeroTemporadas;
    private final List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int numeroTemporadas) {
        super(titulo, duracionEnMinutos, genero);
        setNumeroTemporadas(numeroTemporadas);
        this.temporadas = new ArrayList<>();
    }

    public SerieDeTV(int id, String titulo, int duracionEnMinutos, String genero, int numeroTemporadas) {
        super(id, titulo, duracionEnMinutos, genero);
        setNumeroTemporadas(numeroTemporadas);
        this.temporadas = new ArrayList<>();
    }

    public void agregarTemporada(Temporada temporada) {
        if (temporada == null) {
            throw new IllegalArgumentException("La temporada no puede ser nula.");
        }
        if (!temporadas.contains(temporada)) {
            temporadas.add(temporada);
        }
    }

    public List<Temporada> getTemporadasLista() {
        return Collections.unmodifiableList(temporadas);
    }

    public int getNumeroTemporadas() {
        return numeroTemporadas;
    }

    public void setNumeroTemporadas(int numeroTemporadas) {
        if (numeroTemporadas <= 0) {
            throw new IllegalArgumentException("El número de temporadas debe ser mayor que cero.");
        }
        this.numeroTemporadas = numeroTemporadas;
    }

    @Override
    public String getTipoContenido() {
        return "SERIE_TV";
    }

    @Override
    public String describirBasico() {
        return String.format("%s | Temporadas: %d (registradas: %d)",
                super.describirBasico(), numeroTemporadas, temporadas.size());
    }

    public String describirDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("Detalles de la serie de TV:\n");
        sb.append("  ID: ").append(getId()).append("\n");
        sb.append("  Título: ").append(getTitulo()).append("\n");
        sb.append("  Duración en minutos: ").append(getDuracionEnMinutos()).append("\n");
        sb.append("  Género: ").append(getGenero()).append("\n");
        sb.append("  Temporadas: ").append(numeroTemporadas).append("\n");
        sb.append("  Lista de Temporadas:");

        if (temporadas.isEmpty()) {
            sb.append(" Sin temporadas registradas\n");
        } else {
            sb.append("\n");
            for (Temporada temporada : temporadas) {
                sb.append("    - ").append(temporada).append("\n");
            }
        }
        return sb.toString().trim();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (!(o instanceof SerieDeTV otra)) {
            return false;
        }
        return numeroTemporadas == otra.numeroTemporadas;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), numeroTemporadas);
    }
}