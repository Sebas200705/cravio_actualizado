package modelo;

import java.io.Serializable;

/**
 * Entidad que vincula un ingrediente con la cantidad requerida dentro de la receta de un producto.
 */
public class IngredienteReceta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombreIngrediente;
    private double cantidadNecesaria;

    public IngredienteReceta() {
    }

    public IngredienteReceta(String nombreIngrediente, double cantidadNecesaria) {
        this.nombreIngrediente = nombreIngrediente;
        this.cantidadNecesaria = cantidadNecesaria;
    }

    public String getNombreIngrediente() {
        return nombreIngrediente;
    }

    public void setNombreIngrediente(String nombreIngrediente) {
        this.nombreIngrediente = nombreIngrediente;
    }

    public double getCantidadNecesaria() {
        return cantidadNecesaria;
    }

    public void setCantidadNecesaria(double cantidadNecesaria) {
        this.cantidadNecesaria = cantidadNecesaria;
    }
}