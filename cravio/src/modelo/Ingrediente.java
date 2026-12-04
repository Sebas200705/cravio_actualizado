package modelo;
import java.io.Serializable;

/**
 * Entidad que representa un insumo del inventario con su unidad de medida, stock y costo unitario.
 */
public class Ingrediente implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private String unidad;
    private double cantidad;
    private double costoUnitario;

    public Ingrediente() {
    }

    public Ingrediente(String nombre, String unidad, double cantidad, double costoUnitario) {
        this.nombre = nombre;
        this.unidad = unidad;
        this.cantidad = cantidad;
        this.costoUnitario = costoUnitario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public void agregarStock(double mas) {
        this.cantidad += mas;
    }

    public void descontar(double menos) {
        this.cantidad -= menos;
    }

    public String toString() {
        return nombre + " | " + cantidad + " " + unidad + " | costo por " + unidad + ": $" + costoUnitario;
    }
}
