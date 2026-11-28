package uni1a.persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import uni1a.ContenidoAudiovisual;

public interface LectorContenidoCsv {
    List<ContenidoAudiovisual> leerDesdeCsv(Path rutaArchivo) throws IOException;
}