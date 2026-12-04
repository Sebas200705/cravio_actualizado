package modelo;

/**
 * Entidad concreta que representa al administrador del negocio con acceso total de gestion.
 */
public class Emprendedor extends Usuario {
    private static final long serialVersionUID = 1L;

    public Emprendedor() {
    }

    public Emprendedor(String nombre, String usuario, String clave) {
        super(nombre, usuario, clave);
    }

    public String getTipo() {
        return "VENDEDOR";
    }

    public boolean puedeAdministrar() {
        return true;
    }
}
