package modelo;

import java.io.Serializable;

/**
 * Entidad que representa una linea de detalle dentro de un pedido con cantidad, precio, costo y ahorro.
 */
public class ItemPedido implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombreProducto;
    private int    cantidad;
    private double precioUnitario;
    private double costoUnitario;
    private double descuentoUnitario;

    public ItemPedido() {
    }

    public ItemPedido(String nombreProducto, int cantidad, double precioUnitario, double costoUnitario) {
        this.nombreProducto = nombreProducto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.costoUnitario = costoUnitario;
    }

    public ItemPedido(String nombreProducto, int cantidad, double precioUnitario, double costoUnitario,
                      double descuentoUnitario) {
        this(nombreProducto, cantidad, precioUnitario, costoUnitario);
        this.descuentoUnitario = descuentoUnitario;
    }

    public double getDescuentoUnitario() {
        return descuentoUnitario;
    }

    public void setDescuentoUnitario(double descuentoUnitario) {
        this.descuentoUnitario = descuentoUnitario;
    }

    public double getAhorro() {
        return cantidad * descuentoUnitario;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public void sumarCantidad(int mas) {
        this.cantidad += mas;
    }

    public double getSubtotal() {
        return cantidad * precioUnitario;
    }

    public double getCostoTotal() {
        return cantidad * costoUnitario;
    }
}