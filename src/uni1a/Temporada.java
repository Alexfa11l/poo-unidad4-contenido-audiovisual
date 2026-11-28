package uni1a;

import java.util.Objects;

public class Temporada {
    private int numeroTemporada;
    private int cantidadEpisodios;

    public Temporada(int numeroTemporada, int cantidadEpisodios) {
        setNumeroTemporada(numeroTemporada);
        setCantidadEpisodios(cantidadEpisodios);
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        if (numeroTemporada <= 0) {
            throw new IllegalArgumentException("El número de temporada debe ser mayor que cero.");
        }
        this.numeroTemporada = numeroTemporada;
    }

    public int getCantidadEpisodios() {
        return cantidadEpisodios;
    }

    public void setCantidadEpisodios(int cantidadEpisodios) {
        if (cantidadEpisodios <= 0) {
            throw new IllegalArgumentException("La cantidad de episodios debe ser mayor que cero.");
        }
        this.cantidadEpisodios = cantidadEpisodios;
    }

    public String describir() {
        return String.format("Temporada %d (%d episodios)", numeroTemporada, cantidadEpisodios);
    }

    @Override
    public String toString() {
        return describir();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Temporada otra)) {
            return false;
        }
        return numeroTemporada == otra.numeroTemporada && cantidadEpisodios == otra.cantidadEpisodios;
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroTemporada, cantidadEpisodios);
    }
}