package vista;
import controlador.ControladorGit;
import java.awt.Graphics;
import java.awt.Point;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.BasicStroke;
import java.util.HashMap;
import modelo.Commit;
import modelo.Branch;

public class PanelGrafo extends javax.swing.JPanel {
    
    private ControladorGit controlador;
    
    private VentanaPrincipal ventana;
    
    private static final int DIAMETRO_COMMIT = 40;
    
    
    //commit actualmente seleccionado
    private Commit commitSeleccionado;

    //commit sobre el cual esta el cursor
    private Commit commitHover;

    /**
     * Creates new form PanelGrafo
     */
    public PanelGrafo(ControladorGit controlador) {

        this.controlador = controlador;

        initComponents();
        
        inicializarPanel();
        
        registrarEventos();
        
        setPreferredSize(new java.awt.Dimension(600, 250));

    }
    
    /**
    Asocia este panel con la ventana principal
    @param ventana ventana principal
     */
    public void setVentanaPrincipal(VentanaPrincipal ventana) {

        this.ventana = ventana;

    }
    
    
    //inicializa las propiedades del panel
    
    private void inicializarPanel() {

        setOpaque(true);

    }
    
    
    //registra los eventos del raton sobre el panel

    private void registrarEventos() {

        addMouseMotionListener(new java.awt.event.MouseMotionAdapter() {

            @Override
            public void mouseMoved(java.awt.event.MouseEvent e) {

                actualizarHover(e.getX(), e.getY());

            }

        });

        addMouseListener(new java.awt.event.MouseAdapter() {

            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {

                seleccionarCommit(e.getX(), e.getY());

            }

        });

    }
    
    /**
    Actualiza el commit sobre el cual se encuentra el cursor
    @param x posicion horizontal del cursor
    @param y posicion vertical del cursor
     */
    private void actualizarHover(int x, int y) {

        commitHover = null;

        for (Commit commit : controlador.getCommits()) {

            if (estaDentroDelCommit(commit, x, y)) {

                commitHover = commit;

                break;

            }

        }

        repaint();

    }
    
    /**
    Selecciona el commit sobre el cual se hizo clic
    @param x posicion horizontal del cursor
    @param y posicion vertical del cursor
     */
    private void seleccionarCommit(int x, int y) {

        commitSeleccionado = null;

        for (Commit commit : controlador.getCommits()) {

            if (estaDentroDelCommit(commit, x, y)) {

                commitSeleccionado = commit;

                break;

            }

        }
        
        if (ventana != null) {

            ventana.actualizarInformacion(commitSeleccionado);

        }

        repaint();

    }
    
    /**
    Determina si una posicion pertenece al interior de un commit
    @param commit commit que sera evaluado
    @param x p horizontal del cursor
    @param y P vertical del cursor
    @return true si el cursor está dentro del commit
     */
    private boolean estaDentroDelCommit(Commit commit, int x, int y) {

        int izquierda = commit.getposicionX();

        int derecha = izquierda + DIAMETRO_COMMIT;

        int arriba = commit.getposicionY();

        int abajo = arriba + DIAMETRO_COMMIT;

        return x >= izquierda
                && x <= derecha
                && y >= arriba
                && y <= abajo;

    }
    
    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        
        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setRenderingHint(
                RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        g2.setStroke(new BasicStroke(1f));
        
        dibujarConexiones(g2);
        
        dibujarCommits(g2);
        
        dibujarRamas(g2);

    }
    
    /**
    Dibuja todos los commits del repositorio
    @param g objeto utilizado para dibujar
     */
    private void dibujarCommits(Graphics g) {

        for (Commit commit : controlador.getCommits()) {

            dibujarCommit(g, commit);

        }

    }
    
    /**
    Dibuja las conexiones entre cada commit y sus padres
    @param g objeto utilizado para dibujar
     */
    private void dibujarConexiones(Graphics g) {

        for (Commit commit : controlador.getCommits()) {

            for (Commit padre : commit.getPadres()) {

                dibujarConexion(g, padre, commit);

            }

        }

    }
    
    /**
    Dibuja una linea entre un commit padre y su hijo
    @param g obj utilizado para dibujar
    @param padre commit padre
    @param hijo commit hijo
     */
    private void dibujarConexion(Graphics g, Commit padre, Commit hijo) {

        Point centroPadre = obtenerCentro(padre);

        Point centroHijo = obtenerCentro(hijo);

        Point inicio = obtenerBorde(centroPadre, centroHijo);

        Point fin = obtenerBorde(centroHijo, centroPadre);

        g.drawLine(inicio.x, inicio.y, fin.x, fin.y);
        
        dibujarFlecha(g, inicio, fin);

    }
    
    /**
    Dibuja un unico commit
    @param g obj para dibujar
    @param commit commit que sera dibujado
     */
    private void dibujarCommit(Graphics g, Commit commit) {

        int x = commit.getposicionX();

        int y = commit.getposicionY();

        if (commit.equals(commitSeleccionado)) {

            g.setColor(new Color(190, 220, 255));

            g.fillOval(x, y, DIAMETRO_COMMIT, DIAMETRO_COMMIT);

        } else if (commit.equals(commitHover)) {

            g.setColor(new Color(235, 242, 250));

            g.fillOval(x, y, DIAMETRO_COMMIT, DIAMETRO_COMMIT);

        }

        g.setColor(Color.BLACK);

        g.drawOval(x, y, DIAMETRO_COMMIT, DIAMETRO_COMMIT);

        g.drawString(commit.getId(), x + 15, y + 25);

    }
    
    /**
    Dibuja la punta de una flecha al final de una conexion
    @param g obj para dibujar
    @param inicio punto inicial de la linea
    @param fin punto final de la linea
     */
    private void dibujarFlecha(Graphics g, Point inicio, Point fin) {

        double angulo = Math.atan2(fin.y - inicio.y,fin.x - inicio.x);

        int longitud = 12;

        double apertura = Math.toRadians(25);

        int x1 = (int) (fin.x - longitud * Math.cos(angulo - apertura));

        int y1 = (int) (fin.y - longitud * Math.sin(angulo - apertura));

        int x2 = (int) (fin.x - longitud * Math.cos(angulo + apertura));

        int y2 = (int) (fin.y - longitud * Math.sin(angulo + apertura));

        g.drawLine(fin.x, fin.y, x1, y1);

        g.drawLine(fin.x, fin.y, x2, y2);

    }
    
    /**
    Dibuja el nombre de cada rama junto a su último commit
    @param g para dibujar
     */
    private void dibujarRamas(Graphics g) {

        HashMap<Commit, Integer> etiquetas = new HashMap<>();

        FontMetrics fm = g.getFontMetrics();

        for (Branch rama : controlador.getRamas()) {

            Commit ultimo = rama.getUltimoCommit();

            int numeroEtiqueta = etiquetas.getOrDefault(ultimo, 0);

            int x = ultimo.getposicionX();

            int y = ultimo.getposicionY();

            String nombre = rama.getNombre();

            int ancho = fm.stringWidth(nombre) + 12;

            int alto = 20;
            
            // posicion de la etiqueta
            int textoX = x + 22;
            int textoY = y - 18 - numeroEtiqueta * 22;

            // fondo
            g.setColor(new Color(245, 245, 245));
            g.fillRoundRect(textoX, textoY - 13, ancho, alto, 10, 10);

            // borde
            g.setColor(new Color(190, 190, 190));
            g.drawRoundRect(textoX, textoY - 13, ancho, alto, 10, 10);

            // texto
            g.setColor(Color.BLACK);
            
            int yTexto = textoY - 13 + ((alto - fm.getHeight()) / 2) + fm.getAscent();

            g.drawString(nombre, textoX + 6, yTexto);

            etiquetas.put(ultimo, numeroEtiqueta + 1);

        }

    }
    
    /**
    Devuelve el centro de un commit
    @param commit commit del cual se obtiene el centro
    @return punto central del commit
     */
    private Point obtenerCentro(Commit commit) {

        int x = commit.getposicionX() + DIAMETRO_COMMIT / 2;

        int y = commit.getposicionY() + DIAMETRO_COMMIT / 2;

        return new Point(x, y);

    }
    
    /**
    Obtiene el punto donde una línea debe tocar el borde del commit
    @param origen centro del commit de origen
    @param destino centro del commit de destino
    @return punto sobre el borde del círculo
     */
    private Point obtenerBorde(Point origen, Point destino) {

        double dx = destino.x - origen.x;

        double dy = destino.y - origen.y;

        double distancia = Math.sqrt(dx * dx + dy * dy);

        double radio = DIAMETRO_COMMIT / 2.0;

        int x = (int) (origen.x + dx * radio / distancia);

        int y = (int) (origen.y + dy * radio / distancia);

        return new Point(x, y);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setBackground(new java.awt.Color(253, 253, 236));
        setFont(new java.awt.Font("Poppins", 0, 14)); // NOI18N

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
