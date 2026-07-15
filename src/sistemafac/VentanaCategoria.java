package sistemafac;
import javax.swing.JOptionPane;


public class VentanaCategoria extends javax.swing.JFrame {

    public VentanaCategoria() {
        initComponents();
        actualizarListado();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblMensaje = new javax.swing.JLabel();
        btnCrear = new javax.swing.JButton();
        btnConsultar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        lblListado = new javax.swing.JLabel();
        txtListado = new javax.swing.JTextArea();
        btnCerrar = new javax.swing.JButton();

        setTitle("Gestión de Categorías");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblNombre.setText("Nombre de Categoría:");
        getContentPane().add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 120, 30));
        getContentPane().add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 250, 30));

        lblMensaje.setText(" ");
        getContentPane().add(lblMensaje, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 60, 340, 40));

        btnCrear.setText("Crear");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        getContentPane().add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 450, 80, 30));

        btnConsultar.setText("Consultar");
        btnConsultar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnConsultarActionPerformed(evt);
            }
        });
        getContentPane().add(btnConsultar, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 450, 100, 30));

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        getContentPane().add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 450, 90, 30));

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 450, 90, 30));

        lblListado.setText("Categorías registradas:");
        getContentPane().add(lblListado, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 110, 130, 30));

        txtListado.setColumns(20);
        txtListado.setRows(8);
        getContentPane().add(txtListado, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 160, 450, 260));

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });
        getContentPane().add(btnCerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 450, 80, 30));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        if (Validaciones.estaVacio(txtNombre)) {
            lblMensaje.setText("Falta información");
            return;
        }

        String nombre = txtNombre.getText().trim();

        if (GestorDatos.buscarCategoria(nombre) != null) {
            lblMensaje.setText("Ya existe una categoría con ese nombre");
            return;
        }

        GestorDatos.categorias.add(new Categoria(nombre));
        lblMensaje.setForeground(new java.awt.Color(0, 130, 0));
        lblMensaje.setText("Categoría creada correctamente");
        txtNombre.setText("");
        actualizarListado();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnConsultarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnConsultarActionPerformed
        lblMensaje.setForeground(new java.awt.Color(200, 0, 0));

        if (Validaciones.estaVacio(txtNombre)) {
            lblMensaje.setText("No ingresó ningún dato");
            return;
        }

        Categoria encontrada = GestorDatos.buscarCategoria(txtNombre.getText().trim());
        if (encontrada == null) {
            lblMensaje.setText("No existe esa categoría");
        } else {
            lblMensaje.setForeground(new java.awt.Color(0, 130, 0));
            lblMensaje.setText("La categoría existe: " + encontrada.getNombreCategoria());
        }
    }//GEN-LAST:event_btnConsultarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        lblMensaje.setForeground(new java.awt.Color(200, 0, 0));

        if (Validaciones.estaVacio(txtNombre)) {
            lblMensaje.setText("Falta información");
            return;
        }

        Categoria encontrada = GestorDatos.buscarCategoria(txtNombre.getText().trim());
        if (encontrada == null) {
            lblMensaje.setText("No existe esa categoría");
            return;
        }

        String nuevoNombre = JOptionPane.showInputDialog(this, "Nuevo nombre para la categoría:", encontrada.getNombreCategoria());
        if (nuevoNombre == null || nuevoNombre.trim().isEmpty()) {
            lblMensaje.setText("No se modificó (no ingresó un nombre nuevo)");
            return;
        }

        encontrada.setNombreCategoria(nuevoNombre.trim());
        lblMensaje.setForeground(new java.awt.Color(0, 130, 0));
        lblMensaje.setText("Categoría modificada correctamente");
        txtNombre.setText("");
        actualizarListado();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        lblMensaje.setForeground(new java.awt.Color(200, 0, 0));

        if (Validaciones.estaVacio(txtNombre)) {
            lblMensaje.setText("No ingresó ningún dato");
            return;
        }

        Categoria encontrada = GestorDatos.buscarCategoria(txtNombre.getText().trim());
        if (encontrada == null) {
            lblMensaje.setText("No existe esa categoría");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar la categoría?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            GestorDatos.categorias.remove(encontrada);
            lblMensaje.setForeground(new java.awt.Color(0, 130, 0));
            lblMensaje.setText("Categoría eliminada correctamente");
            txtNombre.setText("");
            actualizarListado();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void actualizarListado() {
        StringBuilder texto = new StringBuilder();
        for (Categoria c : GestorDatos.categorias) {
            texto.append("- ").append(c.getNombreCategoria()).append("\n");
        }
        txtListado.setText(texto.toString());
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrar;
    private javax.swing.JButton btnConsultar;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JLabel lblListado;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JTextArea txtListado;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
