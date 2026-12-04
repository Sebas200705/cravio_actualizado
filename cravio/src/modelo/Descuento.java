package modelo;

import java.io.Serializable;

/**
 * Clase abstracta base para aplicar estrategias polimorficas de descuento sobre el precio de un producto.
 */
public abstract class Descuento implements Serializable {
    private static final long serialVersionUID = 1L;

    public abstract double aplicar(double precio);

    public abstract String getTipo();

    public abstract double getValor();

    public double getAhorro(double precio) {
        return precio - aplicar(precio);
    }

    public boolean estaActivo() {
        return getValor() > 0;
    }
}
