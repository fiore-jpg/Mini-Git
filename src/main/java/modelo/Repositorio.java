package modelo;
import java.util.ArrayList;

/**
Representa el repositorio que almacena los commits, las ramas, la rama actual
y la matriz de adyacencia del grafo
 */
public class Repositorio {

    // tamaño máximo de la matriz de adyacencia
    private static final int MAX_COMMITS = 20;

    // lista de commits del repositorio
    private ArrayList<Commit> commits;

    // lista de ramas del repositorio
    private ArrayList<Branch> ramas;

    // rama actualmente seleccionada
    private Branch ramaActual;

    // matriz de adyacencia del grafo
    private int[][] matrizAdyacencia;

    
    // crea un repositorio vacío
    
    public Repositorio() {

        commits = new ArrayList<>();
        ramas = new ArrayList<>();

        ramaActual = null;

        matrizAdyacencia = new int[MAX_COMMITS][MAX_COMMITS];

    }

    /**
    Agrega un commit al repositorio
    @param commit commit que sera agregado
     */
    public void agregarCommit(Commit commit) {

        if (commit != null) {

            commits.add(commit);
            actualizarMatriz();

        }

    }

    /**
    Agrega una rama al repositorio
    @param rama rama que sera agregada
     */
    public void agregarRama(Branch rama) {

        if (rama != null) {

            ramas.add(rama);

        }

    }

    /**
    Busca un commit por su identificador
    @param id identificador del commit
    @return commit encontrado o null si no existe
     */
    public Commit buscarCommit(String id) {

        for (Commit commit : commits) {

            if (commit.getId().equals(id)) {

                return commit;

            }

        }

        return null;

    }

    /**
    Busca una rama por su nombre
    @param nombre nombre de la rama
    @return rama encontrada o null si no existe
     */
    public Branch buscarRama(String nombre) {

        for (Branch rama : ramas) {

            if (rama.getNombre().equalsIgnoreCase(nombre)) {

                return rama;

            }

        }

        return null;

    }

    /**
    Devuelve una copia de la lista de commits
    @return lista de commits
     */
    public ArrayList<Commit> getCommits() {

        return new ArrayList<>(commits);

    }

    /**
    Devuelve una copia de la lista de ramas
    @return lista de ramas
     */
    public ArrayList<Branch> getRamas() {

        return new ArrayList<>(ramas);

    }

    /**
    Devuelve la rama actualmente seleccionada
    @return rama actual
     */
    public Branch getRamaActual() {

        return ramaActual;

    }

    /**
    Establece la rama actualmente seleccionada
    @param ramaActual nueva rama actual
     */
    public void setRamaActual(Branch ramaActual) {

        if (ramaActual != null) {

            this.ramaActual = ramaActual;

        }

    }

    /**
    Devuelve una copia de la matriz de adyacencia
    @return copia de la matriz de adyacencia
     */
    public int[][] getMatrizAdyacencia() {

        int[][] copia = new int[matrizAdyacencia.length][matrizAdyacencia[0].length];

        for (int fila = 0; fila < matrizAdyacencia.length; fila++) {

            for (int columna = 0; columna < matrizAdyacencia[fila].length; columna++) {

                copia[fila][columna] = matrizAdyacencia[fila][columna];

            }

        }

        return copia;

    }

    
    //reconstruye la matriz de adyacencia del grafo
    
    private void actualizarMatriz() {

        // Limpiar la matriz
        for (int fila = 0; fila < matrizAdyacencia.length; fila++) {

            for (int columna = 0; columna < matrizAdyacencia[fila].length; columna++) {

                matrizAdyacencia[fila][columna] = 0;

            }

        }

        // Registrar las relaciones padre - hijo
        for (Commit hijo : commits) {

            for (Commit padre : hijo.getPadres()) {

                int fila = padre.getindiceMatriz();
                int columna = hijo.getindiceMatriz();

                matrizAdyacencia[fila][columna] = 1;

            }

        }

    }

}