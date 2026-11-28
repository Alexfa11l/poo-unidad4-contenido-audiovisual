package uni1a;

import java.util.Objects;

public class Audiolibro extends ContenidoAudiovisual {
    private String narrador;
    private int duracionAudioMinutos;

    public Audiolibro(String titulo, int duracionEnMinutos, String genero,
                      String narrador, int duracionAudioMinutos) {
        super(titulo, duracionEnMinutos, genero);
        setNarrador(narrador);
        setDuracionAudioMinutos(duracionAudioMinutos);
    }

    public Audiolibro(int id, String titulo, int duracionEnMinutos, String genero,
                      String narrador, int duracionAudioMinutos) {
        super(id, titulo, duracionEnMinutos, genero);
        setNarrador(narrador);
        setDuracionAudioMinutos(duracionAudioMinutos);
    }

    public String getNarrador() {
        return narrador;
    }

    public void setNarrador(String narrador) {
        if (narrador == null || narrador.isBlank()) {
            throw new IllegalArgumentException("El nombre del narrador no puede estar vacío.");
        }
        this.narrador = narrador.trim();
    }

    public int getDuracionAudioMinutos() {
        return duracionAudioMinutos;
    }

    public void setDuracionAudioMinutos(int duracionAudioMinutos) {
        if (duracionAudioMinutos <= 0) {
            throw new IllegalArgumentException("La duración del audio en minutos debe ser mayor que cero.");
        }
        this.duracionAudioMinutos = duracionAudioMinutos;
    }

    @Override
    public String getTipoContenido() {
        return "AUDIOLIBRO";
    }

    @Override
    public String describirBasico() {
        return String.format("%s | Narrador: %s | Audio: %d min",
                super.describirBasico(), narrador, duracionAudioMinutos);
    }

    public String describirDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("Detalles del audiolibro:\n");
        sb.append("  ID: ").append(getId()).append("\n");
        sb.append("  Título: ").append(getTitulo()).append("\n");
        sb.append("  Duración base en minutos: ").append(getDuracionEnMinutos()).append("\n");
        sb.append("  Género: ").append(getGenero()).append("\n");
        sb.append("  Narrador: ").append(narrador).append("\n");
        sb.append("  Duración del audio: ").append(duracionAudioMinutos).append(" min");
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (!(o instanceof Audiolibro otro)) {
            return false;
        }
        return duracionAudioMinutos == otro.duracionAudioMinutos
                && Objects.equals(narrador, otro.narrador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), narrador, duracionAudioMinutos);
    }
}