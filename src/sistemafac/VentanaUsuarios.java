package sistemafac;
import java.awt.Color;
import javax.swing.JOptionPane;


public class VentanaUsuarios extends javax.swing.JFrame {

    public VentanaUsuarios() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblCorreo = new javax.swing.JLabel();
        txtCorreo = new javax.swing.JTextField();
        lblCelular = new javax.swing.JLabel();
        txtCelular = new javax.swing.JTextField();
        lblContrasena = new javax.swing.JLabel();
        txtContrasena = new javax.swing.JTextField();
        lblMensaje = new javax.swing.JLabel();
        btnCrear = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setTitle("Gestión de Usuarios");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblId.setText("Código de Usuario:");
        getContentPane().add(lblId, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 40, 120, 30));
        getContentPane().add(txtId, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 40, 210, 30));

        lblNombre.setText("Nombre:");
        getContentPane().add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, 60, 30));
        getContentPane().add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, 210, 30));

        lblCorreo.setText("Correo:");
        getContentPane().add(lblCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 140, 50, 30));
        getContentPane().add(txtCorreo, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 140, 210, 30));

        lblCelular.setText("Celular:");
        getContentPane().add(lblCelular, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 190, 50, 30));
        getContentPane().add(txtCelular, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 190, 210, 30));

        lblContrasena.setText("Contraseña:");
        getContentPane().add(lblContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 240, 70, 30));
        getContentPane().add(txtContrasena, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 240, 210, 30));

        lblMensaje.setText(" ");
        getContentPane().add(lblMensaje, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 410, 30));

        btnCrear.setText("Crear");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        getContentPane().add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 300, 90, 30));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 300, 100, 30));

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        getContentPane().add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 300, 90, 30));

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 350, 90, 30));

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 350, 90, 30));

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 350, 80, 30));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        if (hayCamposVacios()) {
            lblMensaje.setText("Falta información");
            return;
        }

        int id;
        int celular;
        try {
            id = Integer.parseInt(txtId.getText().trim());
            celular = Integer.parseInt(txtCelular.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El código y el celular deben ser números");
            return;
        }

        if (GestorDatos.buscarUsuario(id) != null) {
            lblMensaje.setText("Ya existe un usuario con ese código");
            return;
        }

        Usuario nuevo = new Usuario(id, txtNombre.getText().trim(), txtCorreo.getText().trim(), celular, txtContrasena.getText().trim());
        GestorDatos.usuarios.add(nuevo);

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Usuario creado correctamente");
        limpiarCampos();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (Validaciones.estaVacio(txtId)) {
            lblMensaje.setText("No ingresó ningún dato");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El código debe ser un número");
            return;
        }

        Usuario encontrado = GestorDatos.buscarUsuario(id);
        if (encontrado == null) {
            lblMensaje.setText("No se encontró el usuario");
            return;
        }

        txtNombre.setText(encontrado.getNombreUsuario());
        txtCorreo.setText(encontrado.getCorreoUsuario());
        txtCelular.setText(String.valueOf(encontrado.getCelularUsuario()));
        txtContrasena.setText(encontrado.getContrasenaUsuario());
        lblMensaje.setText("Usuario encontrado");
        lblMensaje.setForeground(new Color(0, 130, 0));
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        if (hayCamposVacios()) {
            lblMensaje.setText("Falta información");
            return;
        }

        int id;
        int celular;
        try {
            id = Integer.parseInt(txtId.getText().trim());
            celular = Integer.parseInt(txtCelular.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El código y el celular deben ser números");
            return;
        }

        Usuario existente = GestorDatos.buscarUsuario(id);
        if (existente == null) {
            lblMensaje.setText("No existe un usuario con ese código");
            return;
        }

        existente.setNombreUsuario(txtNombre.getText().trim());
        existente.setCorreoUsuario(txtCorreo.getText().trim());
        existente.setCelularUsuario(celular);
        existente.setContrasenaUsuario(txtContrasena.getText().trim());

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Usuario modificado correctamente");
        limpiarCampos();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (Validaciones.estaVacio(txtId)) {
            lblMensaje.setText("No hay ningún código de usuario ingresado");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El código debe ser un número");
            return;
        }

        Usuario existente = GestorDatos.buscarUsuario(id);
        if (existente == null) {
            lblMensaje.setText("No existe un usuario con ese código");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar al usuario?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            GestorDatos.usuarios.remove(existente);
            lblMensaje.setForeground(new Color(0, 130, 0));
            lblMensaje.setText("Usuario eliminado correctamente");
            limpiarCampos();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private boolean hayCamposVacios() {
        boolean vacioId = Validaciones.estaVacio(txtId);
        boolean vacioNombre = Validaciones.estaVacio(txtNombre);
        boolean vacioCorreo = Validaciones.estaVacio(txtCorreo);
        boolean vacioCelular = Validaciones.estaVacio(txtCelular);
        boolean vacioContrasena = Validaciones.estaVacio(txtContrasena);

        lblMensaje.setForeground(new Color(200, 0, 0));

        return vacioId || vacioNombre || vacioCorreo || vacioCelular || vacioContrasena;
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtCorreo.setText("");
        txtCelular.setText("");
        txtContrasena.setText("");
        Validaciones.limpiarColor(txtId);
        Validaciones.limpiarColor(txtNombre);
        Validaciones.limpiarColor(txtCorreo);
        Validaciones.limpiarColor(txtCelular);
        Validaciones.limpiarColor(txtContrasena);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblCelular;
    private javax.swing.JLabel lblContrasena;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextField txtCelular;
    private javax.swing.JTextField txtContrasena;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
