package sistemafac;
import java.awt.Color;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDate;
import java.util.ArrayList;
import javax.swing.JOptionPane;


public class VentanaFacturas extends javax.swing.JFrame {

    private Usuario usuarioActivo;
    private Cliente clienteSeleccionado;
    private ArrayList<DetalleFactura> detalleActual;
    private Factura facturaCargada; 

    public VentanaFacturas(Usuario usuarioActivo) {
        this.usuarioActivo = usuarioActivo;
        this.detalleActual = new ArrayList<>();
        initComponents();
        txtFecha.setEditable(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblId = new javax.swing.JLabel();
        txtId = new javax.swing.JTextField();
        lblFecha = new javax.swing.JLabel();
        txtFecha = new javax.swing.JTextField();
        lblCedula = new javax.swing.JLabel();
        txtCedula = new javax.swing.JTextField();
        btnBuscarCliente = new javax.swing.JButton();
        lblClienteEncontrado = new javax.swing.JLabel();
        lblIdProducto = new javax.swing.JLabel();
        txtIdProducto = new javax.swing.JTextField();
        lblCantidad = new javax.swing.JLabel();
        txtCantidadProducto = new javax.swing.JTextField();
        btnAgregarProducto = new javax.swing.JButton();
        lblDetalle = new javax.swing.JLabel();
        txtDetalle = new javax.swing.JTextArea();
        lblSubtotal = new javax.swing.JLabel();
        lblImpuesto = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblMensaje = new javax.swing.JLabel();
        btnCrear = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnImprimir = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();
        btnVolver = new javax.swing.JButton();

        setTitle("Gestión de Facturas");

        lblId.setText("ID Factura:");

        lblFecha.setText("Fecha:");

        lblCedula.setText("Cédula Cliente:");

        btnBuscarCliente.setText("Buscar Cliente");
        btnBuscarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarClienteActionPerformed(evt);
            }
        });

        lblClienteEncontrado.setText(" ");

        lblIdProducto.setText("ID Producto:");

        lblCantidad.setText("Cantidad:");

        btnAgregarProducto.setText("Agregar Producto");
        btnAgregarProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarProductoActionPerformed(evt);
            }
        });

        lblDetalle.setText("Detalle:");

        txtDetalle.setColumns(20);
        txtDetalle.setRows(8);

        lblSubtotal.setText("Subtotal: ₡0");

        lblImpuesto.setText("Impuesto (13%): ₡0");

        lblTotal.setText("Total: ₡0");

        lblMensaje.setText(" ");

        btnCrear.setText("Crear");
        btnCrear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCrearActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnModificar.setText("Modificar");
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnImprimir.setText("Imprimir");
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        btnVolver.setText("Volver");
        btnVolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVolverActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(120, 120, 120)
                        .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(lblCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(40, 40, 40)
                        .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(170, 170, 170)
                        .addComponent(btnBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(lblClienteEncontrado, javax.swing.GroupLayout.PREFERRED_SIZE, 370, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(lblIdProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(60, 60, 60)
                        .addComponent(txtIdProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(100, 100, 100)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(txtCantidadProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(370, 370, 370)
                        .addComponent(btnAgregarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(50, 50, 50)
                        .addComponent(lblDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(80, 80, 80)
                        .addComponent(txtDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 580, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblMensaje, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(252, 252, 252)
                        .addComponent(btnImprimir, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(189, 189, 189)
                        .addComponent(btnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(30, 30, 30)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblImpuesto, javax.swing.GroupLayout.PREFERRED_SIZE, 392, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(46, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtId, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(txtCedula, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(btnBuscarCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(10, 10, 10)
                .addComponent(lblClienteEncontrado, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblIdProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIdProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCantidadProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(20, 20, 20)
                .addComponent(btnAgregarProducto, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(txtDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(20, 20, 20)
                .addComponent(lblSubtotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblImpuesto, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblTotal, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(lblMensaje, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnCrear, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnModificar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnImprimir, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnVolver, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarClienteActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (Validaciones.estaVacio(txtCedula)) {
            lblMensaje.setText("Debe ingresar la cédula del cliente");
            return;
        }

        int cedula;
        try {
            cedula = Integer.parseInt(txtCedula.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("La cédula debe ser un número");
            return;
        }

        clienteSeleccionado = GestorDatos.buscarCliente(cedula);

        if (clienteSeleccionado == null) {
            lblClienteEncontrado.setText("Cliente no encontrado. Debe crearlo primero en Clientes.");
            lblClienteEncontrado.setForeground(new Color(200, 0, 0));
        } else {
            lblClienteEncontrado.setText("Cliente: " + clienteSeleccionado.getNombreCliente());
            lblClienteEncontrado.setForeground(new Color(0, 130, 0));
        }
    }//GEN-LAST:event_btnBuscarClienteActionPerformed

    private void btnAgregarProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarProductoActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        boolean vacioId = Validaciones.estaVacio(txtIdProducto);
        boolean vacioCantidad = Validaciones.estaVacio(txtCantidadProducto);

        if (vacioId || vacioCantidad) {
            lblMensaje.setText("Falta información del producto");
            return;
        }

        int idProducto;
        int cantidad;
        try {
            idProducto = Integer.parseInt(txtIdProducto.getText().trim());
            cantidad = Integer.parseInt(txtCantidadProducto.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID y la cantidad deben ser números");
            return;
        }

        Producto producto = GestorDatos.buscarProducto(idProducto);
        if (producto == null) {
            lblMensaje.setText("No existe un producto con ese ID");
            return;
        }

        if (cantidad <= 0) {
            lblMensaje.setText("La cantidad debe ser mayor a cero");
            return;
        }

        detalleActual.add(new DetalleFactura(producto, cantidad));
        actualizarDetalle();

        txtIdProducto.setText("");
        txtCantidadProducto.setText("");
        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Producto agregado a la factura");
    }//GEN-LAST:event_btnAgregarProductoActionPerformed

    private void btnCrearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCrearActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (clienteSeleccionado == null) {
            lblMensaje.setText("Debe buscar y seleccionar un cliente válido");
            return;
        }

        if (detalleActual.isEmpty()) {
            lblMensaje.setText("Debe agregar al menos un producto");
            return;
        }

        int idNuevo = GestorDatos.obtenerSiguienteIdFactura();
        Factura nueva = new Factura(idNuevo, LocalDate.now(), usuarioActivo, clienteSeleccionado);
        for (DetalleFactura d : detalleActual) {
            nueva.agregarDetalle(d);
        }

        GestorDatos.facturas.add(nueva);
        facturaCargada = nueva;

        txtId.setText(String.valueOf(idNuevo));
        txtFecha.setText(nueva.getFechaFactura().toString());

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Factura #" + idNuevo + " creada correctamente");
        actualizarTotales();
    }//GEN-LAST:event_btnCrearActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (Validaciones.estaVacio(txtId)) {
            lblMensaje.setText("Debe ingresar el ID de la factura para buscar");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(txtId.getText().trim());
        } catch (NumberFormatException e) {
            lblMensaje.setText("El ID debe ser un número");
            return;
        }

        Factura encontrada = GestorDatos.buscarFactura(id);
        if (encontrada == null) {
            lblMensaje.setText("No se encontró la factura");
            return;
        }

        facturaCargada = encontrada;
        clienteSeleccionado = encontrada.getCliente();
        detalleActual = new ArrayList<>(encontrada.getDetalle());

        txtFecha.setText(encontrada.getFechaFactura().toString());
        txtCedula.setText(String.valueOf(clienteSeleccionado.getIdCliente()));
        lblClienteEncontrado.setForeground(new Color(0, 130, 0));
        lblClienteEncontrado.setText("Cliente: " + clienteSeleccionado.getNombreCliente());

        actualizarDetalle();

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Factura encontrada");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (facturaCargada == null) {
            lblMensaje.setText("Primero debe buscar una factura para modificar");
            return;
        }

        if (clienteSeleccionado == null) {
            lblMensaje.setText("Debe tener un cliente válido seleccionado");
            return;
        }

        if (detalleActual.isEmpty()) {
            lblMensaje.setText("La factura debe tener al menos un producto");
            return;
        }

        facturaCargada.setCliente(clienteSeleccionado);
        facturaCargada.setDetalle(detalleActual);

        lblMensaje.setForeground(new Color(0, 130, 0));
        lblMensaje.setText("Factura #" + facturaCargada.getIdFactura() + " modificada correctamente");
        actualizarTotales();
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

        Factura existente = GestorDatos.buscarFactura(id);
        if (existente == null) {
            lblMensaje.setText("No existe una factura con ese ID");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(this, "¿Seguro que desea eliminar la factura?", "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            GestorDatos.facturas.remove(existente);
            if (facturaCargada == existente) {
                facturaCargada = null;
            }
            lblMensaje.setForeground(new Color(0, 130, 0));
            lblMensaje.setText("Factura eliminada correctamente");
            limpiarFormulario();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
        lblMensaje.setForeground(new Color(200, 0, 0));

        if (facturaCargada == null) {
            lblMensaje.setText("Debe crear o buscar una factura antes de imprimir");
            return;
        }

        String resumen = generarResumen(facturaCargada);
        JOptionPane.showMessageDialog(this, resumen, "Factura #" + facturaCargada.getIdFactura(), JOptionPane.PLAIN_MESSAGE);


        try (PrintWriter escritor = new PrintWriter(new FileWriter("Factura_" + facturaCargada.getIdFactura() + ".txt"))) {
            escritor.print(resumen);
            lblMensaje.setForeground(new Color(0, 130, 0));
            lblMensaje.setText("Factura impresa (se guardó también Factura_" + facturaCargada.getIdFactura() + ".txt)");
        } catch (IOException e) {
            lblMensaje.setText("No se pudo guardar el archivo de la factura");
        }
    }//GEN-LAST:event_btnImprimirActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnVolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVolverActionPerformed
        this.dispose();
    }//GEN-LAST:event_btnVolverActionPerformed

    private String generarResumen(Factura factura) {
        StringBuilder texto = new StringBuilder();
        texto.append("===== FACTURA #").append(factura.getIdFactura()).append(" =====\n");
        texto.append("Fecha: ").append(factura.getFechaFactura()).append("\n");
        texto.append("Atendido por: ").append(factura.getUsuario().getNombreUsuario()).append("\n");
        texto.append("Cliente: ").append(factura.getCliente().getNombreCliente()).append("\n\n");
        texto.append("Detalle:\n");
        for (DetalleFactura d : factura.getDetalle()) {
            texto.append("  ").append(d.toString()).append("\n");
        }
        texto.append("\nSubtotal: ₡").append(factura.calcularSubtotal()).append("\n");
        texto.append("Impuesto (13%): ₡").append(factura.calcularImpuesto()).append("\n");
        texto.append("TOTAL: ₡").append(factura.calcularTotal()).append("\n");
        return texto.toString();
    }

    private void actualizarDetalle() {
        StringBuilder texto = new StringBuilder();
        for (DetalleFactura d : detalleActual) {
            texto.append(d.toString()).append("\n");
        }
        txtDetalle.setText(texto.toString());
        actualizarTotales();
    }

    private void actualizarTotales() {
        double subtotal = 0;
        for (DetalleFactura d : detalleActual) {
            subtotal += d.getSubtotal();
        }
        double impuesto = subtotal * Factura.PORCENTAJE_IMPUESTO;
        double total = subtotal + impuesto;

        lblSubtotal.setText("Subtotal: ₡" + subtotal);
        lblImpuesto.setText("Impuesto (13%): ₡" + impuesto);
        lblTotal.setText("Total: ₡" + total);
    }

    private void limpiarFormulario() {
        txtId.setText("");
        txtFecha.setText("");
        txtCedula.setText("");
        txtIdProducto.setText("");
        txtCantidadProducto.setText("");
        txtDetalle.setText("");
        lblClienteEncontrado.setText(" ");
        lblSubtotal.setText("Subtotal: ₡0");
        lblImpuesto.setText("Impuesto (13%): ₡0");
        lblTotal.setText("Total: ₡0");
        Validaciones.limpiarColor(txtId);
        Validaciones.limpiarColor(txtCedula);
        Validaciones.limpiarColor(txtIdProducto);
        Validaciones.limpiarColor(txtCantidadProducto);
        clienteSeleccionado = null;
        detalleActual = new ArrayList<>();
        facturaCargada = null;
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAgregarProducto;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnBuscarCliente;
    private javax.swing.JButton btnCrear;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnVolver;
    private javax.swing.JLabel lblCantidad;
    private javax.swing.JLabel lblCedula;
    private javax.swing.JLabel lblClienteEncontrado;
    private javax.swing.JLabel lblDetalle;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblIdProducto;
    private javax.swing.JLabel lblImpuesto;
    private javax.swing.JLabel lblMensaje;
    private javax.swing.JLabel lblSubtotal;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JTextField txtCantidadProducto;
    private javax.swing.JTextField txtCedula;
    private javax.swing.JTextArea txtDetalle;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtId;
    private javax.swing.JTextField txtIdProducto;
    // End of variables declaration//GEN-END:variables
}
