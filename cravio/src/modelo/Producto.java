package modelo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Clase abstracta base para los productos del menu con su receta de ingredientes y descuento asociado.
 */
public abstract class Producto implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombre;
    private double precio;
    private String foto = "";
    private ArrayList<IngredienteReceta> receta = new ArrayList<>();
    private Descuento descuento = new SinDescuento();

    public Producto() {
    }

    public Producto(String nombre, double precio, String foto) {
        this.nombre = nombre;
        this.precio = precio;
        this.foto = foto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getFoto() {
        return foto == null ? "" : foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }

    public ArrayList<IngredienteReceta> getReceta() {
        return receta;
    }

    public void setReceta(ArrayList<IngredienteReceta> receta) {
        this.receta = receta;
    }

    public Descuento getDescuento() {
        return descuento == null ? new SinDescuento() : descuento;
    }

    public void setDescuento(Descuento descuento) {
        this.descuento = descuento;
    }

    public double getPrecioFinal() {
        return getDescuento().aplicar(precio);
    }

    public void agregarIngrediente(String nombreIngrediente, double cantidad) {
        receta.add(new IngredienteReceta(nombreIngrediente, cantidad));
    }

    public abstract String getCategoria();

    public abstract String getEtiqueta();
}
