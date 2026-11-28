package uni1a;

import java.util.Objects;

public class Investigador {
    private String nombre;
    private String especialidad;
    private String universidad;

    public Investigador(String nombre, String especialidad, String universidad) {
        setNombre(nombre);
        setEspecialidad(especialidad);
        setUniversidad(universidad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = validarCampoNoVacio(nombre, "nombre");
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = validarCampoNoVacio(especialidad, "especialidad");
    }

    public String getUniversidad() {
        return universidad;
    }

    public void setUniversidad(String universidad) {
        this.universidad = validarCampoNoVacio(universidad, "universidad");
    }

    private String validarCampoNoVacio(String valor, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new IllegalArgumentException("El campo '" + nombreCampo + "' no puede estar vacío.");
        }
        return valor.trim();
    }

    public String describir() {
        return String.format("Investigador: %s (Especialidad: %s, Univ: %s)",
                nombre, especialidad, universidad);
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
        if (!(o instanceof Investigador otro)) {
            return false;
        }
        return Objects.equals(nombre, otro.nombre)
                && Objects.equals(especialidad, otro.especialidad)
                && Objects.equals(universidad, otro.universidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, especialidad, universidad);
    }
}