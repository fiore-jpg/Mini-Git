package servicio;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;
import modelo.Commit;

/**
 Algoritmos de recorrido sobre el grafo de commits
 Implementa el recorrido en anchura (BFS) y la búsqueda del ancestro común entre dos historiales
 */
public class RecorridoGrafos {

    
    //Constructor privado que evita que se creen objetos de esta clase, porque es utilitaria
    
    private RecorridoGrafos() {

    }

    /**
    Recorrido BFS sobre el historial de commits
    El recorrido comienza en el commit indicado y avanza hacia sus padres
    @param inicio commit desde donde inicia el recorrido
    @return lista con los commits recorridos
     */
    public static ArrayList<Commit> recorridoBFS(Commit inicio) {

        ArrayList<Commit> recorrido = new ArrayList<>();

        if (inicio == null) {

            return recorrido;

        }

        Queue<Commit> cola = new LinkedList<>();

        ArrayList<Commit> visitados = new ArrayList<>();

        cola.offer(inicio);

        visitados.add(inicio);

        while (!cola.isEmpty()) {

            Commit actual = cola.poll();

            recorrido.add(actual);

            for (Commit padre : actual.getPadres()) {

                if (!visitados.contains(padre)) {

                    visitados.add(padre);

                    cola.offer(padre);

                }

            }

        }

        return recorrido;

    }

    /**
    Busca el ancestro comun entre dos recorridos BFS
    @param recorrido1 primer recorrido
    @param recorrido2 segundo recorrido
    @return commit ancestro comun o null si no existe
     */
    public static Commit buscarAncestroComun(ArrayList<Commit> recorrido1, ArrayList<Commit> recorrido2) {

        for (Commit commit : recorrido1) {

            if (recorrido2.contains(commit)) {

                return commit;

            }

        }

        return null;

    }

}