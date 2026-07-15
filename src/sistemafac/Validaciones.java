package sistemafac;
import java.awt.Color;
import javax.swing.JTextField;


public class Validaciones {

    private static final Color COLOR_FALTANTE = new Color(255, 190, 190);
    private static final Color COLOR_NORMAL = Color.WHITE;


    public static boolean estaVacio(JTextField campo) {
        if (campo.getText().trim().isEmpty()) {
            campo.setBackground(COLOR_FALTANTE);
            return true;
        } else {
            campo.setBackground(COLOR_NORMAL);
            return false;
        }
    }

    public static void limpiarColor(JTextField campo) {
        campo.setBackground(COLOR_NORMAL);
    }
}
