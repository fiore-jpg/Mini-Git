package modelo;
import java.util.ArrayList;

/**
Representa un commit, donde cada uno almacena la información de una versión del proyecto,
el archivo modificado y la lista de sus commits padre
 */

public class Commit {
    
    private String id;
    private String mensaje;
    private String archivoModificado;

    private int indiceMatriz;

    private int posicionX;
    private int posicionY;

    private ArrayList<Commit> padres;

    public Commit(String id, String mensaje, String archivoModificado, int indiceMatriz, int posicionX, int posicionY) {

        this.id = id; // identificador
        this.mensaje = mensaje; // descripcion
        this.archivoModificado = archivoModificado; // eso mismo
        this.indiceMatriz = indiceMatriz; // indice para la matriz de adyacencia
        this.posicionX = posicionX; //coordenada horizontal para dibujar el grafo
        this.posicionY = posicionY; //coordenada vertical

        padres = new ArrayList<>();
    
}
    
    /**
    Agrega un commit padre al commit actual
    @param padre commit que sera agregado como padre
     */
    public void agregarPadre(Commit padre) {

        if (padre != null && !padres.contains(padre)) {
            padres.add(padre); //validacion para no agregar un padre null o el mismo dos veces
        }

    }
    
    public String getId() {
        return id;
    }
    
    public String getMensaje() {
        return mensaje;
    }
    
    public String getArchivoModificado() {
        return archivoModificado;
    }
    
    public int getindiceMatriz() {
        return indiceMatriz;
    }
    
    public int getposicionX() {
        return posicionX;
    }
    
    public int getposicionY() {
        return posicionY;
    }
    
    public ArrayList<Commit> getPadres() {
        return new ArrayList<>(padres); //devuelve una copia de la lista de padres para que no se borre
    }
    
    /**
    Dos commits son iguales si tienen el mismo identificador
    @param obj Objeto a comparar
    @return true si son iguales, false en caso contrario
     */
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Commit)) {
            return false;
        }

        Commit otro = (Commit) obj;

        return id.equals(otro.id);

    }
    
    /**
    Devuelve el hash asociado al identificador del commit
    @return codigo hash
     */
    @Override
    public int hashCode() {

        return id.hashCode();

    }
    
    @Override
    public String toString() {
        return id + " - " + mensaje; //representa el commit como texto
    }
    
}
