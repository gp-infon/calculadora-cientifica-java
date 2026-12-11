package vista;

import modelo.AdminUsuariosDB;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Usuarios;

public class FrmDiagAdministrarUsuario extends javax.swing.JDialog {

    DefaultTableModel modeloTabla;
    AdminUsuariosDB objADMUsuario = new AdminUsuariosDB();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarUsuario.class.getName());

    public FrmDiagAdministrarUsuario(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.configurarTabla();
        this.refrescarTabla();
    }

    private void configurarTabla() {
    String cabecera[] = {"ID", "Nombre de Usuario", "Clave (SHA-256)", "Fecha de Creación"};
    String datos[][] = {};
    this.modeloTabla = new DefaultTableModel(datos, cabecera) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };
    this.tblListaDeUsuarios.setModel(this.modeloTabla);
}

    private void refrescarTabla() {
        this.modeloTabla.setNumRows(0);
        String filaDeTabla[] = new String[4];

        for (Object obj : objADMUsuario.listarTodo()) {
            Usuarios objUsu = (Usuarios) obj;
            String hash = objUsu.getContrasena_hash();
            String vistaPreviaHash = (hash != null && hash.length() >= 10) ? hash.substring(0, 10) + "..." : "Sin clave";

            filaDeTabla[0] = String.valueOf(objUsu.getId_usuario());
            filaDeTabla[1] = objUsu.getNombre_usuario();
            filaDeTabla[2] = vistaPreviaHash;
            filaDeTabla[3] = (objUsu.getFecha_registro() != null) ? objUsu.getFecha_registro().toString() : "";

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
        Agregar19 = new javax.swing.JButton();
        Modificar = new javax.swing.JButton();
        Eliminar = new javax.swing.JButton();
        Salir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel20.setBackground(new java.awt.Color(51, 51, 51));

        jLabel39.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel39.setForeground(new java.awt.Color(255, 255, 255));
        jLabel39.setText("Administrar Usuarios");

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

        Agregar19.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Agregar19.setText("Agregar");
        Agregar19.addActionListener(this::Agregar19ActionPerformed);

        Modificar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Modificar.setText("Modificar");
        Modificar.addActionListener(this::ModificarActionPerformed);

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
                        .addGap(56, 56, 56)
                        .addComponent(Agregar19)
                        .addGap(34, 34, 34)
                        .addComponent(Modificar)
                        .addGap(34, 34, 34)
                        .addComponent(Eliminar)
                        .addGap(36, 36, 36)
                        .addComponent(Salir))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 548, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel20Layout.createSequentialGroup()
                        .addGap(177, 177, 177)
                        .addComponent(jLabel39)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel20Layout.setVerticalGroup(
            jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel20Layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addComponent(jLabel39, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(jScrollPane20, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(jPanel20Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Agregar19)
                    .addComponent(Modificar)
                    .addComponent(Eliminar)
                    .addComponent(Salir))
                .addContainerGap(39, Short.MAX_VALUE))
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

    private void Agregar19ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Agregar19ActionPerformed
        Usuarios objUsu = new Usuarios();

        FrmDiagAdministrarUsuarioAgregar objFDADMUsuAgregar = new FrmDiagAdministrarUsuarioAgregar(null, true, objUsu);
        objFDADMUsuAgregar.setLocationRelativeTo(null);
        objFDADMUsuAgregar.setVisible(true);

        // Solo inserta si el usuario presionó Guardar y llenó el nombre (evita registros vacíos si cierra con X)
        if (objUsu.getNombre_usuario() != null && !objUsu.getNombre_usuario().trim().isEmpty()) {
            objADMUsuario.insertar(objUsu);
            this.refrescarTabla();
        }
    }//GEN-LAST:event_Agregar19ActionPerformed

    private void ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarActionPerformed
        int fila = this.tblListaDeUsuarios.getSelectedRow();

        if (fila >= 0) {
            int idUsuario = Integer.parseInt(this.tblListaDeUsuarios.getValueAt(fila, 0).toString());

            Usuarios objUsuario = new Usuarios();
            objUsuario.setId_usuario(idUsuario);

            objUsuario = (Usuarios) objADMUsuario.listarUno(objUsuario);

            FrmDiagAdministrarUsuarioModificar objFDAUsuMod = new FrmDiagAdministrarUsuarioModificar(null, true, objUsuario);
            objFDAUsuMod.setLocationRelativeTo(null);
            objFDAUsuMod.setVisible(true);

            objADMUsuario.actualizar(objUsuario);
            this.refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(this, "!!! Por favor, seleccione una fila de la tabla !!!");
        }
    }//GEN-LAST:event_ModificarActionPerformed

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        int fila = this.tblListaDeUsuarios.getSelectedRow();

        if (fila >= 0) {
            int idUsuario = Integer.parseInt(this.tblListaDeUsuarios.getValueAt(fila, 0).toString());

            int respuesta = JOptionPane.showConfirmDialog(
                    this,
                    "¿Está seguro que quiere eliminar este usuario?",
                    "Eliminar usuario",
                    JOptionPane.YES_NO_OPTION
            );

            if (respuesta == JOptionPane.YES_OPTION) {
                Usuarios objUsu = new Usuarios();
                objUsu.setId_usuario(idUsuario);

                boolean sePudoEliminar = objADMUsuario.eliminar(objUsu);

                if (sePudoEliminar) {
                    JOptionPane.showMessageDialog(this, "Usuario eliminado exitosamente.");
                } else {
                    JOptionPane.showMessageDialog(
                            this,
                            "No se puede eliminar este usuario porque ya tiene cálculos guardados en el historial.",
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
                FrmDiagAdministrarUsuario dialog = new FrmDiagAdministrarUsuario(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton Agregar19;
    private javax.swing.JButton Eliminar;
    private javax.swing.JButton Modificar;
    private javax.swing.JButton Salir;
    private javax.swing.JLabel jLabel39;
    private javax.swing.JPanel jPanel20;
    private javax.swing.JScrollPane jScrollPane20;
    private javax.swing.JTable tblListaDeUsuarios;
    // End of variables declaration//GEN-END:variables
}