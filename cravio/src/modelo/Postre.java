package modelo;

/**
 * Entidad concreta que representa un producto alimenticio de categoria Postre.
 */
public class Postre extends Producto {
    private static final long serialVersionUID = 1L;

    public Postre() {
    }

    public Postre(String nombre, double precio, String foto) {
        super(nombre, precio, foto);
    }

    public String getCategoria() {
        return "POSTRE";
    }

    public String getEtiqueta() {
        return "Postre";
    }
}
