package uni1a;

import java.util.Objects;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private Investigador investigador;

    public Documental(String titulo, int duracionEnMinutos, String genero,
                      String tema, Investigador investigador) {
        super(titulo, duracionEnMinutos, genero);
        setTema(tema);
        this.investigador = investigador;
    }

    public Documental(int id, String titulo, int duracionEnMinutos, String genero,
                      String tema, Investigador investigador) {
        super(id, titulo, duracionEnMinutos, genero);
        setTema(tema);
        this.investigador = investigador;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        if (tema == null || tema.isBlank()) {
            throw new IllegalArgumentException("El tema del documental no puede estar vacío.");
        }
        this.tema = tema.trim();
    }

    public Investigador getInvestigador() {
        return investigador;
    }

    public void setInvestigador(Investigador investigador) {
        this.investigador = investigador;
    }

    @Override
    public String getTipoContenido() {
        return "DOCUMENTAL";
    }

    @Override
    public String describirBasico() {
        String infoInvestigador = (investigador != null)
                ? investigador.getNombre()
                : "Sin investigador";
        return String.format("%s | Tema: %s | Investigador: %s",
                super.describirBasico(), tema, infoInvestigador);
    }

    public String describirDetalles() {
        StringBuilder sb = new StringBuilder();
        sb.append("Detalles del documental:\n");
        sb.append("  ID: ").append(getId()).append("\n");
        sb.append("  Título: ").append(getTitulo()).append("\n");
        sb.append("  Duración en minutos: ").append(getDuracionEnMinutos()).append("\n");
        sb.append("  Género: ").append(getGenero()).append("\n");
        sb.append("  Tema: ").append(tema).append("\n");
        sb.append("  Investigador: ");

        if (investigador == null) {
            sb.append("No asignado");
        } else {
            sb.append(investigador.describir());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        if (!(o instanceof Documental otro)) {
            return false;
        }
        return Objects.equals(tema, otro.tema)
                && Objects.equals(investigador, otro.investigador);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), tema, investigador);
    }
}