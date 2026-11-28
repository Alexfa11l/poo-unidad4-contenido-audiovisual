package uni1a.persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import uni1a.ContenidoAudiovisual;

public interface EscritorContenidoCsv {
    void guardarEnCsv(Path rutaArchivo, List<ContenidoAudiovisual> contenidos) throws IOException;
}