# Sistema de Gestion de Contenido Audiovisual - Unidad 4

Proyecto de Programacion Orientada a Objetos en Java para la Universidad Politecnica Salesiana. Amplia el sistema de contenidos audiovisuales incorporando persistencia en archivos CSV, refactorizacion y codigo limpio, principios SOLID, patron MVC y pruebas unitarias con JUnit.

## Cambios realizados

Se implemento la lectura y escritura de archivos CSV dentro del paquete uni1a.persistencia para cargar y guardar contenidos audiovisuales junto con sus entidades asociadas (actores, temporadas e investigadores). Tambien se refactorizo el codigo para dividir metodos largos, mejorar nombres, eliminar duplicados y dejar comentarios utiles. Se aplicaron los principios SOLID, se reorganizo la aplicacion bajo el patron Modelo-Vista-Controlador (MVC) y se agregaron pruebas unitarias con JUnit en la carpeta test/ para probar casos normales, casos limite y excepciones. Ademas, se incluye el diagrama de clases actualizado y el informe de la unidad.

## Estructura del proyecto

```text
poo_unidad2/
├── src/
│   ├── poo/                        # Vista, controlador y punto de entrada (MVC)
│   │   ├── CatalogoAudiovisual.java
│   │   ├── ControladorAudiovisual.java
│   │   ├── PruebaAudioVisual.java
│   │   └── VistaConsola.java
│   └── uni1a/                      # Modelo de dominio y persistencia CSV
│       ├── persistencia/           # Lectura y escritura en archivos CSV
│       │   ├── EscritorContenidoCsv.java
│       │   ├── GestorCsvContenido.java
│       │   └── LectorContenidoCsv.java
│       ├── Actor.java
│       ├── Audiolibro.java
│       ├── ContenidoAudiovisual.java
│       ├── Documental.java
│       ├── Investigador.java
│       ├── Pelicula.java
│       ├── Podcast.java
│       ├── SerieDeTV.java
│       └── Temporada.java
├── test/
│   └── test/                       # Pruebas unitarias con JUnit
│       ├── CatalogoYRelacionesTest.java
│       └── PersistenciaYControladorTest.java
├── docs/                           # Diagrama de clases actualizado
│   └── diagrama_clases.png
├── .gitignore                      # Exclusion de binarios y temporales
├── README.md                       # Documentacion del proyecto
└── Farez_Alex_POO_U4.pdf           # Informe de la Unidad 4
```

## Como clonar y ejecutar

Clona el repositorio desde GitHub:

```bash
git clone https://github.com/Alexfa11l/poo-unidad4-contenido-audiovisual.git
cd poo-unidad4-contenido-audiovisual
```

Abre el proyecto en Eclipse IDE y ejecuta la clase principal poo.PruebaAudioVisual (clic derecho sobre el archivo -> Run As -> Java Application) para usar el menu por consola.

## Como ejecutar las pruebas

Asegurate de tener JUnit agregado al Build Path del proyecto en Eclipse. Luego haz clic derecho sobre la carpeta test o sobre las clases en test/test (CatalogoYRelacionesTest y PersistenciaYControladorTest) y selecciona Run As -> JUnit Test.