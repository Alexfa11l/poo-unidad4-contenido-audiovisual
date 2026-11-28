package poo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import uni1a.ContenidoAudiovisual;

public class CatalogoAudiovisual {
    private final List<ContenidoAudiovisual> contenidos;

    public CatalogoAudiovisual() {
        this.contenidos = new ArrayList<>();
    }

    public void agregar(ContenidoAudiovisual contenido) {
        if (contenido == null) {
            throw new IllegalArgumentException("El contenido audiovisual no puede ser nulo.");
        }
        boolean idDuplicado = contenidos.stream()
                .anyMatch(item -> item.getId() == contenido.getId());
        if (idDuplicado) {
            throw new IllegalArgumentException("Ya existe un contenido con el ID " + contenido.getId() + ".");
        }
        contenidos.add(contenido);
    }

    public boolean eliminarPorId(int id) {
        return contenidos.removeIf(item -> item.getId() == id);
    }

    public Optional<ContenidoAudiovisual> buscarPorId(int id) {
        return contenidos.stream()
                .filter(item -> item.getId() == id)
                .findFirst();
    }

    public List<ContenidoAudiovisual> buscarPorTitulo(String textoTitulo) {
        if (textoTitulo == null || textoTitulo.isBlank()) {
            return Collections.emptyList();
        }
        String filtro = textoTitulo.trim().toLowerCase(Locale.ROOT);
        List<ContenidoAudiovisual> resultados = new ArrayList<>();
        for (ContenidoAudiovisual item : contenidos) {
            if (item.getTitulo().toLowerCase(Locale.ROOT).contains(filtro)) {
                resultados.add(item);
            }
        }
        return Collections.unmodifiableList(resultados);
    }

    public List<ContenidoAudiovisual> obtenerTodos() {
        return Collections.unmodifiableList(contenidos);
    }

    public int cantidadContenidos() {
        return contenidos.size();
    }

    public boolean estaVacio() {
        return contenidos.isEmpty();
    }

    public void limpiar() {
        contenidos.clear();
    }

    public void reemplazarContenidos(List<ContenidoAudiovisual> nuevosContenidos) {
        if (nuevosContenidos == null) {
            throw new IllegalArgumentException("La lista de nuevos contenidos no puede ser nula.");
        }
        List<ContenidoAudiovisual> copiaValidada = new ArrayList<>();
        for (ContenidoAudiovisual item : nuevosContenidos) {
            if (item == null) {
                throw new IllegalArgumentException("La lista contiene un elemento nulo.");
            }
            boolean idDuplicado = copiaValidada.stream()
                    .anyMatch(existente -> existente.getId() == item.getId());
            if (idDuplicado) {
                throw new IllegalArgumentException("Se encontraron IDs duplicados al cargar: " + item.getId());
            }
            copiaValidada.add(item);
        }
        contenidos.clear();
        contenidos.addAll(copiaValidada);
    }
}