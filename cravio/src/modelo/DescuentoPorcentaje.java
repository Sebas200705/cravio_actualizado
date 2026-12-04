package modelo;

/**
 * Implementacion de descuento que reduce un porcentaje sobre el precio del producto.
 */
public class DescuentoPorcentaje extends Descuento {
    private static final long serialVersionUID = 1L;

    private double porcentaje;

    public DescuentoPorcentaje() {
    }

    public DescuentoPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public void setPorcentaje(double porcentaje) {
        this.porcentaje = porcentaje;
    }

    public double aplicar(double precio) {
        return Math.round(precio * (100 - porcentaje) / 100.0);
    }

    public String getTipo() {
        return "PORCENTAJE";
    }

    public double getValor() {
        return porcentaje;
    }
}
