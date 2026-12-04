package modelo;

/**
 * Entidad concreta que representa un producto alimenticio de categoria Vegetal.
 */
public class Vegetal extends Producto {
    private static final long serialVersionUID = 1L;

    public Vegetal() {
    }

    public Vegetal(String nombre, double precio, String foto) {
        super(nombre, precio, foto);
    }

    public String getCategoria() {
        return "VEGETAL";
    }

    public String getEtiqueta() {
        return "Vegetal";
    }
}
