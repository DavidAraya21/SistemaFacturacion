package sistemafac;
import java.awt.Color;
import javax.swing.JOptionPane;


public class VentanaProductos extends javax.swing.JFrame {

    public VentanaProductos() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblNombre = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        txtCantidad = new javax.swing.JTextField();
        lblPrecio = new javax.swing.JLabel();
        txtPrecio = new javax.swing.JTextField();
        lblCategoria = new javax.swing.JLabel();
        txtCategoria = new javax.swing.JTextField();
        lblMensaje = new javax.swing.JLabel();
        btnCrear = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnCategorias = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setTitle("Gestión de Productos");
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblId.setText("ID de Producto:");
        getContentPane().add(lblId, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 50, 90, 30));
        getContentPane().add(txtId, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 50, 170, 30));

        lblNombre.setText("Nombre:");
        getContentPane().add(lblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 100, 60, 30));
        getContentPane().add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 100, 170, 30));

        lblCantidad.setText("Cantidad:");
        getContentPane().add(lblCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 160, 70, 30));
        getContentPane().add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 160, 170, 30));

        lblPrecio.setText("Precio (₡):");
        getContentPane().add(lblPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 220, 60, 30));
        getContentPane().add(txtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 220, 170, 30));

        lblCategoria.setText("Categoría:");
        getContentPane().add(lblCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 280, 70, 30));
        getContentPane().add(txtCategoria, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 280, 170, 30));

        lblMensaje.setText(" ");
        getContentPane().add(lblMensaje, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 360, 30));

        btnCrear.setText("Crear");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });
        getContentPane().add(btnCrear, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 340, 100, 30));

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        getContentPane().add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 340, 120, 30));

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        getContentPane().add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 340, 100, 30));

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });
        getContentPane().add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 340, 90, 30));

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        getContentPane().add(btnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 390, 90, 30));

        btnCategorias.setText("Categorías...");
        btnCategorias.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCategoriasActionPerformed(evt);
            }
        });
        getContentPane().add(btnCategorias, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 390, 120, 30));

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });
        getContentPane().add(btnVolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 390, 90, 30));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        if (hayCamposVacios()) {
            lblMensaje.setText("Falta información");
            return;
        }

        int id;
        int cantidad;
        int precio;
        try {
            id = Integer.parseInt(txtId.getText().trim());
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            precio = Integer.parseInt(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID, la cantidad y el precio deben ser números");
            return;
        }

        if (GestorDatos.buscarProducto(id) != null) {
            lblMensaje.setText("Ya existe un producto con ese ID");
            return;
        }

        Categoria categoria = obtenerOCrearCategoria(txtCategoria.getText().trim());

        Producto nuevo = new Producto(id, txtNombre.getText().trim(), cantidad, precio, categoria);
        GestorDatos.productos.add(nuevo);

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Producto creado correctamente");
        limpiarCampos();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (Validaciones.estaVacio(txtId)) {
            lblMensaje.setText("Debe ingresar el ID para buscar");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID debe ser un número");
            return;
        }

        Producto encontrado = GestorDatos.buscarProducto(id);
        if (encontrado == null) {
            lblMensaje.setText("No se encontró el producto");
            return;
        }

        txtNombre.setText(encontrado.getNombreProducto());
        txtCantidad.setText(String.valueOf(encontrado.getCantidadProducto()));
        txtPrecio.setText(String.valueOf(encontrado.getPrecioProducto()));
        txtCategoria.setText(encontrado.getCategoria() != null ? encontrado.getCategoria().getNombreCategoria() : "");
        lblMensaje.setText("Producto encontrado");
        lblMensaje.setForeground(new Color(0, 130, 0));
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        if (hayCamposVacios()) {
            lblMensaje.setText("Faltan datos por llenar");
            return;
        }

        int id;
        int cantidad;
        int precio;
        try {
            id = Integer.parseInt(txtId.getText().trim());
            cantidad = Integer.parseInt(txtCantidad.getText().trim());
            precio = Integer.parseInt(txtPrecio.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID, la cantidad y el precio deben ser números");
            return;
        }

        Producto existente = GestorDatos.buscarProducto(id);
        if (existente == null) {
            lblMensaje.setText("No existe un producto con ese ID");
            return;
        }

        existente.setNombreProducto(txtNombre.getText().trim());
        existente.setCantidadProducto(cantidad);
        existente.setPrecioProducto(precio);
        existente.setCategoria(obtenerOCrearCategoria(txtCategoria.getText().trim()));

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Producto modificado correctamente");
        limpiarCampos();
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (Validaciones.estaVacio(txtId)) {
            lblMensaje.setText("No hay ningún ID ingresado");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID debe ser un número");
            return;
        }

        Producto existente = GestorDatos.buscarProducto(id);
        if (existente == null) {
            lblMensaje.setText("No existe un producto con ese ID");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar al producto?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            GestorDatos.productos.remove(existente);
            lblMensaje.setForeground(new Color(0, 130, 0));
            lblMensaje.setText("Producto eliminado correctamente");
            limpiarCampos();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarCampos();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnCategoriasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCategoriasActionPerformed
        VentanaCategoria ventana = new VentanaCategoria();
        ventana.setVisible(true);
    }//GEN-LAST:event_btnCategoriasActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed


    private Categoria obtenerOCrearCategoria(String nombre) {
        Categoria categoria = GestorDatos.buscarCategoria(nombre);
        if (categoria == null) {
            categoria = new Categoria(nombre);
            GestorDatos.categorias.add(categoria);
        }
        return categoria;
    }

    private boolean hayCamposVacios() {
        boolean vacioId = Validaciones.estaVacio(txtId);
        boolean vacioNombre = Validaciones.estaVacio(txtNombre);
        boolean vacioCantidad = Validaciones.estaVacio(txtCantidad);
        boolean vacioPrecio = Validaciones.estaVacio(txtPrecio);
        boolean vacioCategoria = Validaciones.estaVacio(txtCategoria);

        lblMensaje.setForeground(new Color(200, 0, 0));

        return vacioId || vacioNombre || vacioCantidad || vacioPrecio || vacioCategoria;
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtCantidad.setText("");
        txtPrecio.setText("");
        txtCategoria.setText("");
        Validaciones.limpiarColor(txtId);
        Validaciones.limpiarColor(txtNombre);
        Validaciones.limpiarColor(txtCantidad);
        Validaciones.limpiarColor(txtPrecio);
        Validaciones.limpiarColor(txtCategoria);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCategorias;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCategoria;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblPrecio;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtCategoria;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPrecio;
    // End of variables declaration//GEN-END:variables
}
