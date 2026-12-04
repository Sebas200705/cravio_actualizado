package modelo;

/**
 * Entidad concreta que representa a un usuario cliente sin permisos de administracion.
 */
public class Comprador extends Usuario {
    private static final long serialVersionUID = 1L;

    public Comprador() {
    }

    public Comprador(String nombre, String usuario, String clave) {
        super(nombre, usuario, clave);
    }

    public String getTipo() {
        return "COMPRADOR";
    }

    public boolean puedeAdministrar() {
        return false;
    }
}
