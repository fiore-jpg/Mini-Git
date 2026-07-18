package servicio;
import java.util.ArrayList;
import modelo.Branch;
import modelo.Commit;
import modelo.Repositorio;

/**
Gestiona las operaciones principales del sistema
Crea commits, ramas y realiza merges
 */
public class GestorGit {

    private Repositorio repositorio;
    
    private static final int DISTANCIA_HORIZONTAL = 150;

    private String ultimoConflicto;
    
    /**
    Crea un gestor asociado a un repositorio
    @param repositorio repositorio del sistema
     */
    public GestorGit(Repositorio repositorio) {

        this.repositorio = repositorio;

    }

    /**
    Devuelve el repositorio administrado
    @return repositorio
     */
    public Repositorio getRepositorio() {
        return repositorio;

    }
    
    //conflicto en archivo modificado
    public String getUltimoConflicto() {
        return ultimoConflicto;
    }
    
    /**
    Devuelve todos los commits del repositorio
    @return lista de commits
    */
    public ArrayList<Commit> getCommits() {
        return repositorio.getCommits();

    }
    
    
    /**
    Devuelve todas las ramas del repositorio
    @return lista de ramas
    */
    public ArrayList<Branch> getRamas() {
        return repositorio.getRamas();

    }
    

    /**
    Crea un nuevo commit sobre una rama
    @param nombreRama rama donde se agregara
    @param id identificador del commit
    @param mensaje descripcion del commit
    @param archivo archivo modificado
    @return commit creado o null si la rama no existe
     */
    public Commit crearCommit(String nombreRama, String id, String mensaje, String archivo) {

        Branch rama = repositorio.buscarRama(nombreRama);

        if (rama == null) {

            return null;

        }

        Commit padre = rama.getUltimoCommit();

        int posicionX = padre.getposicionX() + DISTANCIA_HORIZONTAL;

        int posicionY = padre.getposicionY();

        int indice = getCommits().size();

        Commit nuevo = new Commit(id, mensaje, archivo, indice, posicionX, posicionY);

        nuevo.agregarPadre(rama.getUltimoCommit());

        repositorio.agregarCommit(nuevo);

        rama.setUltimoCommit(nuevo);

        return nuevo;

    }

    /**
    Crea una nueva rama
    @param nombre nombre de la rama
    @param commitBase commit desde donde nace
    @return true si fue creada
     */
    public boolean crearRama(String nombre, Commit commitBase) {

        if (repositorio.buscarRama(nombre) != null) {
            return false;

        }

        Branch rama = new Branch(nombre, commitBase);

        repositorio.agregarRama(rama);

        return true;

    }

    /**
    Cambia el ultimo commit de una rama
    @param nombreRama rama a modificar
    @param nuevoCommit nuevo commit
    @return true si la rama existe
     */
    public boolean cambiarRama(String nombreRama, Commit nuevoCommit) {

        Branch rama = repositorio.buscarRama(nombreRama);

        if (rama == null) {
            return false;

        }

        rama.setUltimoCommit(nuevoCommit);
        return true;

    }

    /**
    Obtiene unicamente los commits posteriores al ancestro comun
    @param recorrido recorrido BFS
    @param ancestro ancestro comun
    @return lista de commits propios de la rama
     */
    private ArrayList<Commit> obtenerCambios(ArrayList<Commit> recorrido, Commit ancestro) {

        ArrayList<Commit> cambios = new ArrayList<>();

        for (Commit commit : recorrido) {

            if (commit.equals(ancestro)) {

                break;

            }

            cambios.add(commit);

        }

        return cambios;

    }

    /**
    Determina si dos ramas presentan conflictos
    @param cambiosOrigen cambios de la rama origen
    @param cambiosDestino cambios de la rama destino
    @return true si existe conflicto
     */
    private boolean existeConflicto(ArrayList<Commit> cambiosOrigen, ArrayList<Commit> cambiosDestino) {

        for (Commit origen : cambiosOrigen) {

            for (Commit destino : cambiosDestino) {

                if (origen.getArchivoModificado()
                        .equals(destino.getArchivoModificado())) {
                    
                    ultimoConflicto = origen.getArchivoModificado();

                    return true;

                }

            }

        }
        
        ultimoConflicto = null;

        return false;

    }

    /**
    Fusiona dos ramas creando un commit con dos padres
    @param ramaOrigen esoeso
    @param ramaDestino esoeso
    @param id identificador del nuevo commit de merge
    @param mensaje mensaje del merge
    @param posicionX eso mismo
    @param posicionY eso mismo
    @return true si el merge fue exitoso
     */
    public boolean realizarMerge(String ramaOrigen, String ramaDestino, String id, String mensaje, int posicionX, int posicionY) {

        Branch origen = repositorio.buscarRama(ramaOrigen);
        Branch destino = repositorio.buscarRama(ramaDestino);

        if (origen == null || destino == null) {

            return false;

        }

        if (ramaOrigen.equalsIgnoreCase(ramaDestino)) {

            return false;

        }

        ArrayList<Commit> recorridoOrigen =
                RecorridoGrafos.recorridoBFS(origen.getUltimoCommit());

        ArrayList<Commit> recorridoDestino =
                RecorridoGrafos.recorridoBFS(destino.getUltimoCommit());

        Commit ancestro =
                RecorridoGrafos.buscarAncestroComun(recorridoOrigen, recorridoDestino);

        ArrayList<Commit> cambiosOrigen =
                obtenerCambios(recorridoOrigen, ancestro);

        ArrayList<Commit> cambiosDestino =
                obtenerCambios(recorridoDestino, ancestro);

        if (existeConflicto(cambiosOrigen, cambiosDestino)) {

            return false;

        }

        int indice = getCommits().size();

        Commit merge = new Commit(id, mensaje, "MERGE", indice, posicionX, posicionY);

        merge.agregarPadre(origen.getUltimoCommit());
        merge.agregarPadre(destino.getUltimoCommit());

        repositorio.agregarCommit(merge);

        destino.setUltimoCommit(merge);

        return true;

    }

}
