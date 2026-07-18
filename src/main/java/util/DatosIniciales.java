package util;
import modelo.Branch;
import modelo.Commit;
import modelo.Repositorio;


//Construye el repositorio inicial

public class DatosIniciales {

    // Posiciones de los commits

    private static final int X_A = 70;
    private static final int Y_A = 120;

    private static final int X_B = 180;
    private static final int Y_B = 120;

    private static final int X_C = 330;
    private static final int Y_C = 60;

    private static final int X_D = 330;
    private static final int Y_D = 180;

    private static final int X_E = 480;
    private static final int Y_E = 180;

    
    //evita crear objetos de esta clase
    
    private DatosIniciales() {

    }

    
    /**
    Construye el repositorio inicial
    @return repositorio listo para utilizar
     */
    public static Repositorio crearRepositorio() {

        Repositorio repositorio = new Repositorio();

        
        // creacion de commits

        Commit commitA = new Commit(
                "A", //identificador
                "Se inició el proyecto.", //mensaje
                "README.md", //archivo modificado (ficticio)
                0, //indice en la matriz
                X_A, //posicion en x
                Y_A); //posicion en y

        Commit commitB = new Commit("B", "Se implementó el módulo de clientes.", "Cliente.java", 1, X_B, Y_B);

        Commit commitC = new Commit("C", "Se implementó el módulo de préstamos.", "Prestamo.java", 2, X_C, Y_C);

        Commit commitD = new Commit("D", "Se corrigieron errores en herramientas.", "Herramienta.java", 3, X_D, Y_D);

        Commit commitE = new Commit("E", "Se optimizó el gestor de préstamos.", "GestorPrestamos.java", 4, X_E, Y_E);
        

        // relaciones padre-hijo por defecto

        commitB.agregarPadre(commitA);

        commitC.agregarPadre(commitB);

        commitD.agregarPadre(commitC);

        commitE.agregarPadre(commitD);


        // registro de commits

        Commit[] commits = {commitA, commitB, commitC, commitD, commitE};

        for (Commit commit : commits) {

            repositorio.agregarCommit(commit);

        }


        // creacion de ramas

        Branch principal = new Branch("Principal", commitC);

        Branch correccion = new Branch("Corrección", commitE);

        Branch[] ramas = {principal, correccion};

        for (Branch rama : ramas) {

            repositorio.agregarRama(rama);

        }

        return repositorio;

    }

}
