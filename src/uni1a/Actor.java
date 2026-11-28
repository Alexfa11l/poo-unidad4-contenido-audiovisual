package uni1a;

import java.util.Objects;

public class Actor {
    private String nombre;
    private int edad;
    private String nacionalidad;

    public Actor(String nombre, int edad, String nacionalidad) {
        setNombre(nombre);
        setEdad(edad);
        setNacionalidad(nacionalidad);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del actor no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        if (edad <= 0) {
            throw new IllegalArgumentException("La edad del actor debe ser mayor que cero.");
        }
        this.edad = edad;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public void setNacionalidad(String nacionalidad) {
        if (nacionalidad == null || nacionalidad.isBlank()) {
            throw new IllegalArgumentException("La nacionalidad del actor no puede estar vacía.");
        }
        this.nacionalidad = nacionalidad.trim();
    }

    public String describir() {
        return String.format("Actor: %s (%d años, %s)", nombre, edad, nacionalidad);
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
        if (!(o instanceof Actor otro)) {
            return false;
        }
        return edad == otro.edad
                && Objects.equals(nombre, otro.nombre)
                && Objects.equals(nacionalidad, otro.nacionalidad);
    }

    @Override
    public int hashCode() {
        return Objects.hash(nombre, edad, nacionalidad);
    }
}