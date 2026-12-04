package modelo;

import java.io.Serializable;

/**
 * Entidad que representa un ingrediente con cantidad y unidad dentro del libro de recetas.
 */
public class ItemReceta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private double cantidad;
    private String unidad;

    public ItemReceta() {
    }

    public ItemReceta(String nombre, double cantidad, String unidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.unidad = unidad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCantidad() {
        return cantidad;
    }

    public void setCantidad(double cantidad) {
        this.cantidad = cantidad;
    }

    public String getUnidad() {
        return unidad;
    }

    public void setUnidad(String unidad) {
        this.unidad = unidad;
    }
}
