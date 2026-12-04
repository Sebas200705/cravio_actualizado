package modelo;

import java.io.Serializable;

/**
 * Clase abstracta base para los usuarios del sistema con encapsulamiento de credenciales y control de rol.
 */
public abstract class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String usuario;
    private String clave;

    public Usuario() {
    }

    public Usuario(String nombre, String usuario, String clave) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.clave = clave;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public boolean claveCorrecta(String claveIngresada) {
        return clave.equals(claveIngresada);
    }

    public abstract String getTipo();

    public abstract boolean puedeAdministrar();
}
