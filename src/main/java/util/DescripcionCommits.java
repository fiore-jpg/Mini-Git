package util;
import java.util.HashMap;
import java.util.Map;


// Proporciona una descripcion detallada para cada commit del repositorio inicial, dando mas contexto

public class DescripcionCommits {

    
    //relaciona el identificador del commit con su descripcion
    
    private static final Map<String, String> DESCRIPCIONES = new HashMap<>();

    
    //evita crear objetos de esta clase
    
    private DescripcionCommits() {

    }

    // inicialización de datos

    static {

        DESCRIPCIONES.put(
                "A",
                "Se inició el desarrollo del sistema de alquiler de herramientas. "
                + "En esta primera versión se creó la estructura básica del proyecto "
                + "y la documentación inicial."
        );

        DESCRIPCIONES.put(
                "B",
                "Se implementó el módulo de clientes, permitiendo registrar a las "
                + "personas que podrán alquilar herramientas."
        );

        DESCRIPCIONES.put(
                "C",
                "Se desarrolló el módulo de préstamos. A partir de este cambio el "
                + "sistema pudo registrar qué herramienta fue alquilada, quién la "
                + "solicitó y el total a pagar."
        );

        DESCRIPCIONES.put(
                "D",
                "Durante las pruebas se detectaron errores en la gestión de las "
                + "herramientas disponibles. Se creó una rama de corrección para "
                + "resolver estos problemas sin afectar el desarrollo de la rama Principal."
        );

        DESCRIPCIONES.put(
                "E",
                "Se corrigieron los errores encontrados en la gestión de "
                + "herramientas y se optimizó el gestor de préstamos. La rama de "
                + "corrección quedó lista para integrarse nuevamente con la rama "
                + "Principal."
        );

    }

    /**
    Devuelve la descripción correspondiente a un commit
    @param id identificador del commit
    @return descripción del commit o un mensaje por defecto
     */
    public static String obtenerDescripcion(String id) {

        return DESCRIPCIONES.getOrDefault(
                id,
                "No existe una descripción para este commit."
        );

    }
    
    public static void agregarDescripcion(String id, String descripcion) {
            
            DESCRIPCIONES.put(id, descripcion);
    }
    
}
