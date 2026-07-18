package modelo;


// representa una rama, donde cada una conoce su nombre y el ultimo commit al que apunta.

public class Branch {

    private String nombre;

    private Commit ultimoCommit;

    /**
    Crea una nueva rama
    @param nombre nombre de la rama
    @param ultimoCommit ultimo commit de la rama
     */
    public Branch(String nombre, Commit ultimoCommit) {

        this.nombre = nombre;
        this.ultimoCommit = ultimoCommit;

    }

    public String getNombre() {
        return nombre;
    }

    public Commit getUltimoCommit() {
        return ultimoCommit;
    }

    /**
    Actualiza el ultimo commit de la rama
    @param ultimoCommit nuevo ultimo commit
     */
    public void setUltimoCommit(Commit ultimoCommit) {
        if (ultimoCommit != null) {
        this.ultimoCommit = ultimoCommit; //para asegurar que una rama siempre apunte a un commit
        }
    }

    @Override
    public String toString() {
        return nombre;

    }

}