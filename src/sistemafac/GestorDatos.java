package sistemafac;
import java.util.ArrayList;


public class GestorDatos {

    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static ArrayList<Cliente> clientes = new ArrayList<>();
    public static ArrayList<Categoria> categorias = new ArrayList<>();
    public static ArrayList<Producto> productos = new ArrayList<>();
    public static ArrayList<Factura> facturas = new ArrayList<>();

    private static int siguienteIdFactura = 1;


    static {
        usuarios.add(new Usuario(1, "admin", "admin@facturacion.com", 88880000, "admin"));
        categorias.add(new Categoria("General"));
        categorias.add(new Categoria("Electronica"));
    }

    public static int obtenerSiguienteIdFactura() {
        int id = siguienteIdFactura;
        siguienteIdFactura++;
        return id;
    }

    public static Usuario buscarUsuario(int idUsuario) {
        for (Usuario u : usuarios) {
            if (u.getIdUsuario() == idUsuario) {
                return u;
            }
        }
        return null;
    }

    public static Cliente buscarCliente(int idCliente) {
        for (Cliente c : clientes) {
            if (c.getIdCliente() == idCliente) {
                return c;
            }
        }
        return null;
    }

    public static Producto buscarProducto(int idProducto) {
        for (Producto p : productos) {
            if (p.getIdProducto() == idProducto) {
                return p;
            }
        }
        return null;
    }

    public static Factura buscarFactura(int idFactura) {
        for (Factura f : facturas) {
            if (f.getIdFactura() == idFactura) {
                return f;
            }
        }
        return null;
    }

    public static Categoria buscarCategoria(String nombre) {
        for (Categoria c : categorias) {
            if (c.getNombreCategoria().equalsIgnoreCase(nombre)) {
                return c;
            }
        }
        return null;
    }
}
