package uni1a;

import java.util.Objects;

public class Podcast extends ContenidoAudiovisual {
    private String nombreHost;
    private int numeroEpisodio;

    public Podcast(String titulo, int duracionEnMinutos, String genero,
                   String nombreHost, int numeroEpisodio) {
        super(titulo, duracionEnMinutos, genero);
        setNombreHost(nombreHost);
        setNumeroEpisodio(numeroEpisodio);
    }

    public Podcast(int id, String titulo, int duracionEnMinutos, String genero,
                   String nombreHost, int numeroEpisodio) {
        super(id, titulo, duracionEnMinutos, genero);
        setNombreHost(nombreHost);
        setNumeroEpisodio(numeroEpisodio);
    }

    public String getNombreHost() {
        return nombreHost;
    }

    public void setNombreHost(String nombreHost) {
        if (nombreHost == null || nombreHost.isBlank()) {
            throw new IllegalArgumentException("El nombre del host no puede estar vacío.");
        }
        this.nombreHost = nombreHost.trim();
    }

    public int getNumeroEpisodio() {
        return numeroEpisodio;
    }

    public void setNumeroEpisodio(int numeroEpisodio) {
        if (numeroEpisodio <= 0) {
            throw new IllegalArgumentException("El número de episodio debe ser mayor que cero.");
        }
        this.numeroEpisodio = numeroEpisodio;
    }

    @Override
    public String getTipoContenido() {
        return "PODCAST";
    }

    @Override
    public String describirBasico() {
        return String.format("%s | Host: %s | Ep. %d",
                super.describirBasico(), nombreHost, numeroEpisodio);
    }

    public String describirDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("Detalles del podcast:\n");
        sb.append("  ID: ").append(getId()).append("\n");
        sb.append("  Título: ").append(getTitulo()).append("\n");
        sb.append("  Duración en minutos: ").append(getDuracionEnMinutos()).append("\n");
        sb.append("  Género: ").append(getGenero()).append("\n");
        sb.append("  Host / Conductor: ").append(nombreHost).append("\n");
        sb.append("  Número de Episodio: ").append(numeroEpisodio);
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (!(o instanceof Podcast otro)) {
            return false;
        }
        return numeroEpisodio == otro.numeroEpisodio
                && Objects.equals(nombreHost, otro.nombreHost);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), nombreHost, numeroEpisodio);
    }
}