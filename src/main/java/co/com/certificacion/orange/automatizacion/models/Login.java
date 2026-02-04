package co.com.certificacion.orange.automatizacion.models;

public class Login {
    private String usuario;
    private String contrasena;

    public Login(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public String getUsuario() { return usuario; }
    public String getContrasena() { return contrasena; }

}
