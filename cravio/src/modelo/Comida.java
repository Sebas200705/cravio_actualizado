package modelo;

/**
 * Entidad concreta que representa un producto alimenticio de categoria Comida.
 */
public class Comida extends Producto {
    private static final long serialVersionUID = 1L;

    public Comida() {
    }

    public Comida(String nombre, double precio, String foto) {
        super(nombre, precio, foto);
    }

    public String getCategoria() {
        return "COMIDA";
    }

    public String getEtiqueta() {
        return "Comida";
    }
}
