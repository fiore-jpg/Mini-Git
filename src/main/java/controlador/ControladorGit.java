package controlador;
import java.util.ArrayList;
import modelo.Branch;
import modelo.Commit;
import modelo.Repositorio;
import servicio.GestorGit;
import util.DatosIniciales;
import util.DescripcionCommits;


//intermediario entre la interfaz y la lógica

public class ControladorGit {

    //Gestiona las operaciones principales del sistema

    private GestorGit gestorGit;

    
    //Construye el controlador e inicializa el repositorio con los datos predeterminados
    
    public ControladorGit() {

        Repositorio repositorio = DatosIniciales.crearRepositorio();

        gestorGit = new GestorGit(repositorio);

    }

    /**
    Devuelve el repositorio administrado
    @return repositorio del sistema
     */
    public Repositorio getRepositorio() {

        return gestorGit.getRepositorio();

    }

    /**
    Devuelve todos los commits del repositorio
    @return lista de commits
     */
    public ArrayList<Commit> getCommits() {

        return gestorGit.getCommits();

    }

    /**
    Devuelve todas las ramas del repositorio
    @return lista de ramas
     */
    public ArrayList<Branch> getRamas() {

        return gestorGit.getRamas();

    }
    
    public String getUltimoConflicto() {
        
        return gestorGit.getUltimoConflicto();
    }

    /**
    Crea un nuevo commit sobre una rama
    @param nombreRama rama donde se agregara el commit
    @param id identificador del commit
    @param mensaje mensaje descriptivo
    @param archivo archivo modificado
    @return commit creado o null si no fue posible crearlo
     */
    public Commit crearCommit(String nombreRama, String id, String mensaje, String archivo) {

        return gestorGit.crearCommit(nombreRama, id, mensaje, archivo);

    }
    
    public Commit buscarCommit(String id) {

        for (Commit commit : gestorGit.getCommits()) {

            if (commit.getId().equalsIgnoreCase(id)) {

                return commit;

            }

        }

        return null;

    }

    /**
    Crea una nueva rama
    @param nombre nombre de la rama
    @param commitBase commit desde donde nace la rama
    @return true si la rama fue creada correctamente
     */
    public boolean crearRama(String nombre, Commit commitBase) {

        return gestorGit.crearRama(nombre, commitBase);

    }

    /**
    Actualiza el último commit de una rama
    @param nombreRama nombre de la rama
    @param nuevoCommit nuevo commit de la rama
    @return true si la operación fue exitosa
     */
    public boolean cambiarRama(String nombreRama, Commit nuevoCommit) {

        return gestorGit.cambiarRama(nombreRama, nuevoCommit);

    }

    /**
    Realiza un merge entre dos ramas
    @param ramaOrigen eso mismo
    @param ramaDestino eso mismo
    @param id identificador del commit de merge
    @param mensaje mensaje del commit
    @param posicionX eso mismo
    @param posicionY eso mismo
    @return true si el merge se realizo correctamente
     */
    public boolean realizarMerge(String ramaOrigen,
                                 String ramaDestino,
                                 String id,
                                 String mensaje,
                                 int posicionX,
                                 int posicionY) {

        return gestorGit.realizarMerge(ramaOrigen, ramaDestino, id, mensaje, posicionX, posicionY);

    }

    public void agregarDescripcionCommit(String id, String descripcion) {

        DescripcionCommits.agregarDescripcion(id, descripcion);

    }
    
    /**
    Devuelve la descripción detallada de un commit
    @param id identificador del commit
    @return descripción asociada al commit
     */
    public String obtenerDescripcionCommit(String id) {

        return DescripcionCommits.obtenerDescripcion(id);

    }

}
