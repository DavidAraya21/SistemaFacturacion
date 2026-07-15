package sistemafac;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

public class Factura implements Serializable {

    private int idFactura;
    private LocalDate fechaFactura;
    private Usuario usuario;
    private Cliente cliente;
    private ArrayList<DetalleFactura> detalle;

    public static final double PORCENTAJE_IMPUESTO = 0.13; 

    public Factura(int idFactura, LocalDate fechaFactura, Usuario usuario, Cliente cliente) {
        this.idFactura = idFactura;
        this.fechaFactura = fechaFactura;
        this.usuario = usuario;
        this.cliente = cliente;
        this.detalle = new ArrayList<>();
    }

    public int getIdFactura() {
        return idFactura;
    }

    public void setIdFactura(int idFactura) {
        this.idFactura = idFactura;
    }

    public LocalDate getFechaFactura() {
        return fechaFactura;
    }

    public void setFechaFactura(LocalDate fechaFactura) {
        this.fechaFactura = fechaFactura;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<DetalleFactura> getDetalle() {
        return detalle;
    }

    public void setDetalle(ArrayList<DetalleFactura> detalle) {
        this.detalle = detalle;
    }

    public void agregarDetalle(DetalleFactura d) {
        detalle.add(d);
    }

    public double calcularSubtotal() {
        double subtotal = 0;
        for (DetalleFactura d : detalle) {
            subtotal += d.getSubtotal();
        }
        return subtotal;
    }

    public double calcularImpuesto() {
        return calcularSubtotal() * PORCENTAJE_IMPUESTO;
    }

    public double calcularTotal() {
        return calcularSubtotal() + calcularImpuesto();
    }

    @Override
    public String toString() {
        return "Factura #" + idFactura + " - " + fechaFactura;
    }
}
