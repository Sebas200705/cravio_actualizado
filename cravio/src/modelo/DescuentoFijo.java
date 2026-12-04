package modelo;

/**
 * Implementacion de descuento que resta un monto fijo en pesos al precio del producto.
 */
public class DescuentoFijo extends Descuento {
    private static final long serialVersionUID = 1L;

    private double valor;

    public DescuentoFijo() {
    }

    public DescuentoFijo(double valor) {
        this.valor = valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public double aplicar(double precio) {
        return Math.max(0, precio - valor);
    }

    public String getTipo() {
        return "FIJO";
    }

    public double getValor() {
        return valor;
    }
}
