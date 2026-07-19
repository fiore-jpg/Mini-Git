<div align="center">

# 🔀 MiniGit

### Simulador Visual de Operaciones Git con Grafos

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-007396?style=for-the-badge&logo=java&logoColor=white)

---

**MiniGit** es una aplicación de escritorio desarrollada en Java que simula las operaciones fundamentales de Git mediante una representación visual basada en grafos. Permite crear commits, ramas y realizar merges, visualizando el historial como un grafo de adyacencia en tiempo real.

</div>


## ✨ Características

| Característica | Descripción |
|----------------|-------------|
| **Crear Commits** | Añade nuevos commits a cualquier rama con ID, mensaje y archivo modificado |
| **Crear Ramas** | Crea nuevas ramas desde cualquier commit existente en el historial |
| **Merge con Detección de Conflictos** | Fusiona dos ramas y detecta automáticamente conflictos por archivo modificado |
| **Visualización en Grafo** | Representa el historial de commits como un grafo interactivo en pantalla |
| **Matriz de Adyacencia** | Muestra la matriz de adyacencia del grafo de commits en tiempo real |
| **Información de Commits** | Al hacer clic en un nodo, se muestra información detallada del commit |
| **Recorrido BFS** | Implementa recorrido en anchura para encontrar ancestros comunes entre ramas |
| **Datos Iniciales de Ejemplo** | Incluye un repositorio precargado para probar las funcionalidades |

---

## 🔧 Requisitos Previos

Para compilar y ejecutar este proyecto necesitarás tener instalado:

| Requisito | Versión Mínima | Enlace de Descarga |
|-----------|----------------|---------------------|
| **JDK**   | 26 o superior  | [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) |
| **Maven** | 3.6+           | [Apache Maven](https://maven.apache.org/install.html) |

---

## 📦 Instalación

### 1. Clonar el repositorio

```bash
git clone https://github.com/TU_USUARIO/Mini-Git.git
cd Mini-Git
```

### 2. Compilar el proyecto

```bash
mvn clean compile
```

### 3. Empaquetar como JAR

```bash
mvn package
```
**O ejecutar directamente con Maven:**

```bash
mvn exec:java
```

---

## ▶️ Ejecución Rápida

Si solo quieres compilar y ejecutar en un solo comando:

```bash
mvn clean compile exec:java
```

---

## 📖 Uso

### Interfaz Principal

Al iniciar la aplicación se carga un repositorio de ejemplo con:

```
Commits iniciales:
  A → B → C (rama Principal)
              ↘
               D → E (rama Corrección)
```

### Crear un Commit

1. Haz clic en el botón **"Crear Commit"**
2. Selecciona la rama destino
3. Ingresa el ID del commit, el mensaje descriptivo y el archivo modificado
4. Haz clic en **Aceptar**
5. El nuevo nodo aparecerá en el grafo conectado al último commit de la rama

### Crear una Rama

1. Haz clic en el botón **"Crear Rama"**
2. Ingresa el nombre de la nueva rama
3. Selecciona el commit base desde el cual nacerá la rama
4. Haz clic en **Aceptar**

### Realizar un Merge

1. Haz clic en el botón **"Merge"**
2. Selecciona la rama origen y la rama destino
3. Ingresa el ID y mensaje del commit de merge
4. Haz clic en **Aceptar**
5. Si ambas ramas modificaron el mismo archivo, se mostrará un aviso de **conflicto**

### Ver Información de un Commit

- Haz clic sobre cualquier nodo del grafo para ver sus detalles en el panel inferior derecho

---

## 🏗️ Arquitectura del Proyecto

El proyecto sigue el patrón **MVC (Modelo-Vista-Controlador)**:

```
┌─────────────────────────────────────────────────────┐
│                    VISTA (vista/)                   │
│  ┌──────────────┐  ┌─────────────┐  ┌────────────┐  │
│  │ VentanaPrinc │  │ PanelGrafo  │  │ PanelMatriz│  │
│  │    ipal      │  │             │  │            │  │
│  └──────┬───────┘  └──────┬──────┘  └─────┬──────┘  │
│         │                 │               │         │
│  ┌──────┴───────┐  ┌──────┴──────┐  ┌─────┴──────┐  │
│  │Formulario    │  │Formulario   │  │Formulario  │  │
│  │Commit/Rama   │  │Merge        │  │            │  │
│  └──────────────┘  └─────────────┘  └────────────┘  │
└─────────────────────┬───────────────────────────────┘
                      │
                      ▼
┌─────────────────────────────────────────────────────┐
│              CONTROLADOR (controlador/)             │
│              ┌──────────────────┐                   │
│              │  ControladorGit  │                   │
│              └────────┬─────────┘                   │
└───────────────────────┼─────────────────────────────┘
                        │
                        ▼
┌─────────────────────────────────────────────────────┐
│                   SERVICIO (servicio/)              │
│  ┌──────────────┐  ┌─────────────────────┐          │
│  │   GestorGit  │  │  RecorridoGrafos    │          │
│  │              │  │  (BFS + ancestro)   │          │ 
│  └──────┬───────┘  └─────────────────────┘          │
└─────────┼───────────────────────────────────────────┘
          │
          ▼
┌─────────────────────────────────────────────────────┐
│                   MODELO (modelo/)                  │
│  ┌────────────┐  ┌────────┐  ┌──────────────────┐   │
│  │Repositorio │  │ Commit │  │     Branch       │   │
│  │  (Grafo)   │  │        │  │                  │   │
│  └────────────┘  └────────┘  └──────────────────┘   │
└─────────────────────────────────────────────────────┘
```

---

## 📁 Estructura de Directorios

```
Mini-Git/
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            ├── principal/
            │   └── Main.java                    # Punto de entrada
            ├── modelo/
            │   ├── Commit.java                  # Modelo de un commit
            │   ├── Branch.java                  # Modelo de una rama
            │   └── Repositorio.java             # Grafo de commits (matriz de adyacencia)
            ├── servicio/
            │   ├── GestorGit.java               # Lógica de negocio (commits, ramas, merges)
            │   └── RecorridoGrafos.java         # BFS y búsqueda de ancestro común
            ├── vista/
            │   ├── VentanaPrincipal.java         # Ventana principal de la aplicación
            │   ├── PanelGrafo.java               # Panel de dibujo del grafo
            │   ├── PanelMatriz.java              # Panel de la matriz de adyacencia
            │   ├── FormularioCommit.java         # Formulario para crear commits
            │   ├── FormularioRama.java           # Formulario para crear ramas
            │   └── FormularioMerge.java          # Formulario para realizar merges
            ├── controlador/
            │   └── ControladorGit.java           # Intermediario vista-servicio
            └── util/
                ├── DatosIniciales.java           # Repositorio precargado de ejemplo
                └── DescripcionCommits.java       # Descripciones de commits
```

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Uso |
|------------|-----|
| **Java 26** | Lenguaje de programación principal |
| **Apache Maven** | Sistema de construcción y gestión de dependencias |
| **Java Swing** | Framework para la interfaz gráfica de usuario (GUI) |
| **Grafos (Matriz de Adyacencia)** | Estructura de datos para representar el historial de commits |
| **BFS (Breadth-First Search)** | Algoritmo de recorrido para encontrar ancestros comunes |

---

## 📊 Modelo de Datos

### Commit
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `id` | `String` | Identificador único del commit |
| `mensaje` | `String` | Descripción del cambio realizado |
| `archivoModificado` | `String` | Archivo que fue modificado en este commit |
| `indiceMatriz` | `int` | Posición en la matriz de adyacencia |
| `posicionX / posicionY` | `int` | Coordenadas para dibujar el nodo en el grafo |
| `padres` | `ArrayList<Commit>` | Lista de commits padre (relaciones en el grafo) |

### Branch
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `nombre` | `String` | Nombre de la rama |
| `ultimoCommit` | `Commit` | Commit al que apunta la rama actualmente |

### Repositorio
| Campo | Tipo | Descripción |
|-------|------|-------------|
| `commits` | `ArrayList<Commit>` | Todos los commits del repositorio |
| `ramas` | `ArrayList<Branch>` | Todas las ramas del repositorio |
| `matrizAdyacencia` | `int[][]` | Matriz de adyacencia del grafo (máx. 20 nodos) |

---

## 🎮 Datos de Ejemplo

Al iniciar la aplicación, se carga un repositorio con la siguiente estructura:

```
         ┌───┐     ┌───┐     ┌───┐
    ───▶ │A │ ──▶ │ B │ ──▶ │ C │ ◀── Rama "Principal"
         └───┘     └───┘     └───┘
                              │
                              ▼
                         ┌───┐     ┌───┐
                         │ D │ ──▶ │ E │ ◀── Rama "Corrección"
                         └───┘     └───┘
```

| Commit | Mensaje | Archivo |
|--------|---------|---------|
| A | Se inició el proyecto | README.md |
| B | Se implementó el módulo de clientes | Cliente.java |
| C | Se implementó el módulo de préstamos | Prestamo.java |
| D | Se corrigieron errores en herramientas | Herramienta.java |
| E | Se optimizó el gestor de préstamos | GestorPrestamos.java |

---
