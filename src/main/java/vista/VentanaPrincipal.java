package vista;
import controlador.ControladorGit;
import java.awt.BorderLayout;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import modelo.Commit;
import modelo.Branch;
import util.DescripcionCommits;

public class VentanaPrincipal extends javax.swing.JFrame {
    
    private ControladorGit controlador;
    
    private PanelGrafo panelGrafo;
    
    private PanelMatriz panelMatriz;
    
    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal(ControladorGit controlador) {

        this.controlador = controlador;

        initComponents();

        inicializarVentana();

    }
    
    private void inicializarVentana() {

        setTitle("MiniGit");

        setLocationRelativeTo(null);

        setResizable(false);
        
        panelGrafo = new PanelGrafo(controlador);
        
        panelGrafo.setVentanaPrincipal(this);

        panelMatriz = new PanelMatriz(controlador);
        
        JScrollPane scrollMatriz = new JScrollPane(panelMatriz);

        contenedorGrafo.setLayout(new BorderLayout());

        contenedorGrafo.add(panelGrafo, BorderLayout.CENTER);

        contenedorMatriz.setLayout(new BorderLayout());

        contenedorMatriz.add(scrollMatriz, BorderLayout.CENTER);
        
        txtInformacion.setEditable(false);

        txtInformacion.setLineWrap(true);

        txtInformacion.setWrapStyleWord(true);

        txtInformacion.setMargin(new java.awt.Insets(10, 10, 10, 10));
        
        revalidate();

        repaint();

    }
    
    /**
    Actualiza el panel de info con los datos del commit
    @param commit commit seleccionado
     */
    public void actualizarInformacion(Commit commit) {

        if (commit == null) {

            txtInformacion.setText("");

            return;

        }

        String descripcion = controlador.obtenerDescripcionCommit(commit.getId());

        txtInformacion.setText("Archivo modificado: " + commit.getArchivoModificado() + "\n\n" + descripcion);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        VentanaPrincipal = new javax.swing.JPanel();
        panelInferior = new javax.swing.JPanel();
        contenedorMatriz = new javax.swing.JPanel();
        panelInformacion = new javax.swing.JPanel();
        scrollInformacion = new javax.swing.JScrollPane();
        txtInformacion = new javax.swing.JTextArea();
        contenedorGrafo = new javax.swing.JPanel();
        panelBotones = new javax.swing.JPanel();
        btnCrearCommit = new javax.swing.JButton();
        btnCrearRama = new javax.swing.JButton();
        btnMerge = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        VentanaPrincipal.setBackground(new java.awt.Color(253, 253, 236));
        VentanaPrincipal.setPreferredSize(new java.awt.Dimension(900, 685));
        VentanaPrincipal.setRequestFocusEnabled(false);

        panelInferior.setBackground(new java.awt.Color(240, 240, 240));
        panelInferior.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        contenedorMatriz.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout contenedorMatrizLayout = new javax.swing.GroupLayout(contenedorMatriz);
        contenedorMatriz.setLayout(contenedorMatrizLayout);
        contenedorMatrizLayout.setHorizontalGroup(
            contenedorMatrizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        contenedorMatrizLayout.setVerticalGroup(
            contenedorMatrizLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 125, Short.MAX_VALUE)
        );

        panelInformacion.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        txtInformacion.setEditable(false);
        txtInformacion.setColumns(20);
        txtInformacion.setFont(new java.awt.Font("Poppins", 0, 12)); // NOI18N
        txtInformacion.setLineWrap(true);
        txtInformacion.setRows(5);
        txtInformacion.setWrapStyleWord(true);
        scrollInformacion.setViewportView(txtInformacion);

        javax.swing.GroupLayout panelInformacionLayout = new javax.swing.GroupLayout(panelInformacion);
        panelInformacion.setLayout(panelInformacionLayout);
        panelInformacionLayout.setHorizontalGroup(
            panelInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 335, Short.MAX_VALUE)
            .addGroup(panelInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(scrollInformacion, javax.swing.GroupLayout.DEFAULT_SIZE, 335, Short.MAX_VALUE))
        );
        panelInformacionLayout.setVerticalGroup(
            panelInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
            .addGroup(panelInformacionLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(scrollInformacion, javax.swing.GroupLayout.DEFAULT_SIZE, 112, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout panelInferiorLayout = new javax.swing.GroupLayout(panelInferior);
        panelInferior.setLayout(panelInferiorLayout);
        panelInferiorLayout.setHorizontalGroup(
            panelInferiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInferiorLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(contenedorMatriz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(18, 18, 18)
                .addComponent(panelInformacion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelInferiorLayout.setVerticalGroup(
            panelInferiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelInferiorLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelInferiorLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(contenedorMatriz, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelInformacion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        contenedorGrafo.setBackground(new java.awt.Color(253, 253, 224));
        contenedorGrafo.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        contenedorGrafo.setFont(new java.awt.Font("Copperplate Gothic Bold", 0, 12)); // NOI18N
        contenedorGrafo.setPreferredSize(new java.awt.Dimension(4, 290));

        javax.swing.GroupLayout contenedorGrafoLayout = new javax.swing.GroupLayout(contenedorGrafo);
        contenedorGrafo.setLayout(contenedorGrafoLayout);
        contenedorGrafoLayout.setHorizontalGroup(
            contenedorGrafoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        contenedorGrafoLayout.setVerticalGroup(
            contenedorGrafoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 286, Short.MAX_VALUE)
        );

        panelBotones.setBackground(new java.awt.Color(253, 253, 236));

        btnCrearCommit.setBackground(new java.awt.Color(240, 240, 240));
        btnCrearCommit.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        btnCrearCommit.setText("Crear Commit");
        btnCrearCommit.addActionListener(this::btnCrearCommitActionPerformed);

        btnCrearRama.setBackground(new java.awt.Color(240, 240, 240));
        btnCrearRama.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        btnCrearRama.setText("Crear Rama");
        btnCrearRama.addActionListener(this::btnCrearRamaActionPerformed);

        btnMerge.setBackground(new java.awt.Color(240, 240, 240));
        btnMerge.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        btnMerge.setText("Merge");
        btnMerge.addActionListener(this::btnMergeActionPerformed);

        btnSalir.setBackground(new java.awt.Color(240, 240, 240));
        btnSalir.setFont(new java.awt.Font("Poppins Medium", 0, 12)); // NOI18N
        btnSalir.setText("Salir");
        btnSalir.addActionListener(this::btnSalirActionPerformed);

        javax.swing.GroupLayout panelBotonesLayout = new javax.swing.GroupLayout(panelBotones);
        panelBotones.setLayout(panelBotonesLayout);
        panelBotonesLayout.setHorizontalGroup(
            panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBotonesLayout.createSequentialGroup()
                .addGap(50, 50, 50)
                .addComponent(btnCrearCommit, javax.swing.GroupLayout.PREFERRED_SIZE, 122, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                .addComponent(btnCrearRama, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(103, 103, 103)
                .addComponent(btnMerge, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(101, 101, 101)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(50, 50, 50))
        );
        panelBotonesLayout.setVerticalGroup(
            panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBotonesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBotonesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCrearCommit)
                    .addComponent(btnCrearRama)
                    .addComponent(btnMerge)
                    .addComponent(btnSalir))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout VentanaPrincipalLayout = new javax.swing.GroupLayout(VentanaPrincipal);
        VentanaPrincipal.setLayout(VentanaPrincipalLayout);
        VentanaPrincipalLayout.setHorizontalGroup(
            VentanaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaPrincipalLayout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addGroup(VentanaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(contenedorGrafo, javax.swing.GroupLayout.DEFAULT_SIZE, 834, Short.MAX_VALUE)
                    .addComponent(panelInferior, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBotones, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(33, Short.MAX_VALUE))
        );
        VentanaPrincipalLayout.setVerticalGroup(
            VentanaPrincipalLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(VentanaPrincipalLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(contenedorGrafo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelInferior, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(panelBotones, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(VentanaPrincipal, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearCommitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearCommitActionPerformed
        
        FormularioCommit formulario = new FormularioCommit(this, true, controlador);
        
        formulario.setVisible(true);
        
        if (formulario.fueAceptado()) {

            controlador.crearCommit(
                    formulario.getNombreRama(),
                    formulario.getIdCommit(),
                    formulario.getMensaje(),
                    formulario.getArchivo());
            
            controlador.agregarDescripcionCommit(
                    formulario.getIdCommit(),
                    formulario.getMensaje());

            panelGrafo.repaint();

            panelMatriz.repaint();

        }
        
    }//GEN-LAST:event_btnCrearCommitActionPerformed

    private void btnMergeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMergeActionPerformed
        
        FormularioMerge formulario = new FormularioMerge(this, true, controlador);

        formulario.setVisible(true);

        if (formulario.fueAceptado()) {

            Branch origen
                    = controlador.getRepositorio()
                            .buscarRama(formulario.getRamaOrigen());

            Branch destino
                    = controlador.getRepositorio()
                            .buscarRama(formulario.getRamaDestino());

            Commit commitOrigen = origen.getUltimoCommit();

            Commit commitDestino = destino.getUltimoCommit();

            int posicionX = Math.max(
                    commitOrigen.getposicionX(),
                    commitDestino.getposicionX()) + 80;

            int posicionY = (commitOrigen.getposicionY()
                    + commitDestino.getposicionY()) / 2;

            boolean exito = controlador.realizarMerge(
                    formulario.getRamaOrigen(),
                    formulario.getRamaDestino(),
                    formulario.getIdCommit(),
                    formulario.getMensaje(),
                    posicionX,
                    posicionY);

            if (exito) {

                DescripcionCommits.agregarDescripcion(
                        formulario.getIdCommit(),
                        formulario.getMensaje());

                panelGrafo.repaint();

                panelMatriz.repaint();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "No fue posible realizar el merge.\n\n"
                        + "Conflicto detectado:\n"
                        + "Ambas ramas modifican el archivo:\n"
                        + controlador.getUltimoConflicto(),
                        "Conflicto de Merge",
                        JOptionPane.WARNING_MESSAGE);

            }

        }
        
    }//GEN-LAST:event_btnMergeActionPerformed

    private void btnCrearRamaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearRamaActionPerformed
        
        FormularioRama formulario = new FormularioRama(this, true, controlador);

        formulario.setVisible(true);

        if (formulario.fueAceptado()) {

            Commit commitBase = controlador.buscarCommit(formulario.getCommitBase());

            controlador.crearRama(formulario.getNombreRama(),commitBase);

        }
        
    }//GEN-LAST:event_btnCrearRamaActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        
        String[] opciones = {"Aceptar", "Cancelar"};
        
        int opcion = JOptionPane.showOptionDialog(
                this,
                "¿Seguro que desea salir de MiniGit?",
                "Confirmar salida",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        if (opcion == 0) {

            dispose();

        }
    }//GEN-LAST:event_btnSalirActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel VentanaPrincipal;
    private javax.swing.JButton btnCrearCommit;
    private javax.swing.JButton btnCrearRama;
    private javax.swing.JButton btnMerge;
    private javax.swing.JButton btnSalir;
    private javax.swing.JPanel contenedorGrafo;
    private javax.swing.JPanel contenedorMatriz;
    private javax.swing.JPanel panelBotones;
    private javax.swing.JPanel panelInferior;
    private javax.swing.JPanel panelInformacion;
    private javax.swing.JScrollPane scrollInformacion;
    private javax.swing.JTextArea txtInformacion;
    // End of variables declaration//GEN-END:variables
}
