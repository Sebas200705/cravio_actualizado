package modelo;

/**
 * Implementacion nula de Descuento que conserva el precio original del producto sin rebaja.
 */
public class SinDescuento extends Descuento {
    private static final long serialVersionUID = 1L;

    public double aplicar(double precio) {
        return precio;
    }

    public String getTipo() {
        return "NINGUNO";
    }

    public double getValor() {
        return 0;
    }
}
