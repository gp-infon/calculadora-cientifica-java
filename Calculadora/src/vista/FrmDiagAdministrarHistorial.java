package vista;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.AdminHistorial_calculosDB;
import modelo.Historial_calculos;

public class FrmDiagAdministrarHistorial extends javax.swing.JDialog {

    DefaultTableModel modeloTabla;
    AdminHistorial_calculosDB objADMHistorial = new AdminHistorial_calculosDB();
    private int idUsuarioActivo = 0;
    private String expresionSeleccionada = null;

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarHistorial.class.getName());

    public FrmDiagAdministrarHistorial(java.awt.Frame parent, boolean modal) {
        this(parent, modal, 0);
    }

    public FrmDiagAdministrarHistorial(java.awt.Frame parent, boolean modal, int idUsuarioActivo) {
        super(parent, modal);
        initComponents();
        this.idUsuarioActivo = idUsuarioActivo;
        this.setLocationRelativeTo(null);
        this.configurarTabla();
        this.configurarEventosTabla();
        this.refrescarTabla();
    }

    public String getExpresionSeleccionada() {
        return expresionSeleccionada;
    }

    private void configurarTabla() {
        String cabecera[] = {"ID", "Expresión", "Resultado", "Estado"};
        String datos[][] = {};
        this.modeloTabla = new DefaultTableModel(datos, cabecera) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        this.tblListaDeUsuarios.setModel(this.modeloTabla);
    }

    private void configurarEventosTabla() {
        this.tblListaDeUsuarios.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    int fila = tblListaDeUsuarios.getSelectedRow();
                    if (fila >= 0) {
                        expresionSeleccionada = tblListaDeUsuarios.getValueAt(fila, 1).toString();
                        dispose();
                    }
                }
            }
        });
    }

    private void refrescarTabla() {
        this.modeloTabla.setNumRows(0);

        String filaDeTabla[] = new String[4];

        for (Object obj : objADMHistorial.listarTodo()) {
            Historial_calculos objHist = (Historial_calculos) obj;

            if (this.idUsuarioActivo > 0 && objHist.getId_usuario() != this.idUsuarioActivo) {
                continue;
            }

            filaDeTabla[0] = String.valueOf(objHist.getId_calculo());
            filaDeTabla[1] = objHist.getExpresion_completa();
            filaDeTabla[2] = objHist.getResultado_formateado();
            filaDeTabla[3] = objHist.getEstado();

            this.modeloTabla.addRow(filaDeTabla);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel20 = new javax.swing.JPanel();
        jLabel39 = new javax.swing.JLabel();
        jScrollPane20 = new javax.swing.JScrollPane();
        tblListaDeUsuarios = new javax.swing.JTable();
        Eliminar = new javax.swing.JButton();
        Salir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel20.setBackground(new java.awt.Color(51, 51, 51));

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("Historial");

        tblListaDeUsuarios.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane20.setViewportView(tblListaDeUsuarios);

        Eliminar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Eliminar.setText("Eliminar");
        Eliminar.addActionListener(this::EliminarActionPerformed);

        Salir.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Salir.setText("Salir");
        Salir.addActionListener(this::SalirActionPerformed);

        javax.swing.GroupLayout jPanel20Layout = new javax.swing.GroupLayout(jPanel20);
        jPanel20.setLayout(jPanel20Layout);
        jPanel20Layout.setHorizontalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(122, 122, 122)
                        .addComponent(Eliminar)
                        .addGap(132, 132, 132)
                        .addComponent(Salir))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(239, 239, 239)
                        .addComponent(jLabel39))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 539, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGap(33, 33, 33)
                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(30, 30, 30)
                .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Eliminar)
                    .addComponent(Salir))
                .addGap(31, 31, 31))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel20, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel20, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        int fila = this.tblListaDeUsuarios.getSelectedRow();

        if (fila >= 0) {
            int id_calculo = Integer.parseInt(this.tblListaDeUsuarios.getValueAt(fila, 0).toString());

            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro que quiere eliminar este cálculo del historial?",
                    "Eliminar registro",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                Historial_calculos objHist = new Historial_calculos();
                objHist.setId_calculo(id_calculo);

                boolean sePudoEliminar = objADMHistorial.eliminar(objHist);

                if (sePudoEliminar) {
                    JOptionPane.showMessageDialog(this, "Registro eliminado exitosamente.");
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "No se pudo eliminar el registro seleccionado.",
                            "Error de Base de Datos",
                            JOptionPane.ERROR_MESSAGE
                    );
                }

                this.refrescarTabla();
            }
        } else {
            JOptionPane.showMessageDialog(this, "!!! Por favor, seleccione una fila de la tabla !!!");
        }
    }//GEN-LAST:event_EliminarActionPerformed

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        this.dispose();//Solo cierra la ventana
    }//GEN-LAST:event_SalirActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                FrmDiagAdministrarHistorial dialog = new FrmDiagAdministrarHistorial(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Eliminar;
    private javax.swing.JButton Salir;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JTable tblListaDeUsuarios;
    // End of variables declaration//GEN-END:variables
}