MINI-GIT - INFORMACION DEL PROYECTO

Nombre:
MiniGit

Descripción:
Aplicación de escritorio en Java que simula las operaciones de un sistema de control de versiones simple.
Permite crear commits, ramas y realizar merges detectando conflictos, visualizando el historial como un grafo dirigido y su matriz de adyacencia.

Tecnología
- Lenguaje: Java (JDK 26)
- Framework GUI: Swing (con NetBeans Form Editor)
- Build: Maven (pom.xml)
- Arquitectura: MVC (Modelo-Vista-Controlador)

Estructura del proyecto:

- principal
  - Main.java                          Punto de entrada

- modelo
  - Commit.java                        Representa un commit
  - Branch.java                        Representa una rama
  - Repositorio.java                   Almacena commits, ramas y matriz de adyacencia

- servicio
  - GestorGit.java                     Lógica: crear commits, ramas y merges
  - RecorridoGrafos.java               Algoritmo BFS y búsqueda de ancestro común

- controlador
  - ControladorGit.java                Intermediario entre vista y lógica

- vista
  - VentanaPrincipal.java              Ventana principal de la aplicación
  - PanelGrafo.java                    Panel que dibuja el grafo de commits
  - PanelMatriz.java                   Panel que dibuja la matriz de adyacencia
  - FormularioCommit.java              Diálogo para crear un commit
  - FormularioRama.java                Diálogo para crear una rama
  - FormularioMerge.java               Diálogo para realizar un merge

- util
  - DatosIniciales.java                Crea el repositorio con datos de ejemplo, cargando un DAG por defecto
  - DescripcionCommits.java            Almacena las descripciones de cada commit

Modelo de datos:
- Commit: id, mensaje, archivoModificado, indiceMatriz, posicionX, posicionY, lista de padres
- Branch: nombre, ultimoCommit
- Repositorio: lista de commits, lista de ramas, ramaActual, matriz de adyacencia (20x20)
- 
Funcionalidades:
1. Crear Commit: Crea un nuevo commit sobre una rama existente, vinculándolo a su commit padre.
2. Crear Rama: Crea una nueva rama a partir de un commit existente.
3. Merge: Fusiona dos ramas en un commit con dos padres. Detecta conflictos si ambas ramas modifican el mismo archivo.
4. Grafo de commits: Visualización gráfica del historial como un grafo dirigido con flechas.
5. Matriz de adyacencia: Representacion matricial de las relaciones padre-hijo entre commits.
6. Información de commit: Al hacer clic en un commit se muestra su archivo modificado y descripción detallada.

Algoritmos
- BFS (Breadth-First Search): Usado en la clase RecorridoGrafos para recorrer el grafo de commits desde un punto hacia sus padres.
- Ancestro común: Se busca el commit común más cercano entre dos ramas para determinar los cambios propios de cada una durante un merge.
- Detección de conflictos: Si ambas ramas modifican el mismo archivo, el merge falla y se notifica el conflicto.

Cómo compilar y ejecutar
Requisitos: JDK 26 o superior, Maven
comandos:
  mvn clean package
  mvn exec:java -Dexec.mainClass="principal.Main"
comandos:
  mvn clean package
  mvn exec:java -Dexec.mainClass="principal.Main"
