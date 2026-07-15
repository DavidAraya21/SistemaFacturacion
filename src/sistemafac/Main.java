package sistemafac;

import javax.swing.SwingUtilities;

/**
 *
 * Usuario de prueba ya cargado para poder entrar de una vez:
 *   Usuario: admin
 *   Contraseña: admin
 */
public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                VentanaLogin ventana = new VentanaLogin();
                ventana.setVisible(true);
            }
        });
    }
}
