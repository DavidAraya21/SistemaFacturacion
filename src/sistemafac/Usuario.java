package sistemafac;
import java.io.Serializable;


public class Usuario implements Serializable {

    private int idUsuario;
    private String nombreUsuario;
    private String correoUsuario;
    private int celularUsuario;
    private String contrasenaUsuario;

    public Usuario(int idUsuario, String nombreUsuario, String correoUsuario, int celularUsuario, String contrasenaUsuario) {
        this.idUsuario = idUsuario;
        this.nombreUsuario = nombreUsuario;
        this.correoUsuario = correoUsuario;
        this.celularUsuario = celularUsuario;
        this.contrasenaUsuario = contrasenaUsuario;
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = nombreUsuario;
    }

    public String getCorreoUsuario() {
        return correoUsuario;
    }

    public void setCorreoUsuario(String correoUsuario) {
        this.correoUsuario = correoUsuario;
    }

    public int getCelularUsuario() {
        return celularUsuario;
    }

    public void setCelularUsuario(int celularUsuario) {
        this.celularUsuario = celularUsuario;
    }

    public String getContrasenaUsuario() {
        return contrasenaUsuario;
    }

    public void setContrasenaUsuario(String contrasenaUsuario) {
        this.contrasenaUsuario = contrasenaUsuario;
    }

    @Override
    public String toString() {
        return idUsuario + " - " + nombreUsuario;
    }
}
