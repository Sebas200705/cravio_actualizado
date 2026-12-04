package modelo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Entidad que agrupa los items comprados por un cliente, el metodo de pago y el calculo de totales.
 */
public class Pedido implements Serializable {
    private static final long serialVersionUID = 1L;

    private int numero;
    private String nombreCliente;
    private String usuario;
    private String fecha;
    private String metodoPago = "EFECTIVO";
    private ArrayList<ItemPedido> items = new ArrayList<>();

    public Pedido() {
    }

    public Pedido(int numero, String nombreCliente, String usuario, String fecha) {
        this.numero = numero;
        this.nombreCliente = nombreCliente;
        this.usuario = usuario;
        this.fecha = fecha;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getMetodoPago() {
        return metodoPago == null ? "EFECTIVO" : metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public ArrayList<ItemPedido> getItems() {
        return items;
    }

    public void setItems(ArrayList<ItemPedido> items) {
        this.items = items;
    }

    public void agregarItem(ItemPedido nuevo) {
        for (ItemPedido it : items) {
            if (it.getNombreProducto().equalsIgnoreCase(nuevo.getNombreProducto())) {
                it.sumarCantidad(nuevo.getCantidad());
                return;
            }
        }
        items.add(nuevo);
    }

    public double getTotal() {
        double total = 0;
        for (ItemPedido it : items) {
            total += it.getSubtotal();
        }
        return total;
    }

    public double getAhorro() {
        double ahorro = 0;
        for (ItemPedido it : items) {
            ahorro += it.getAhorro();
        }
        return ahorro;
    }

    public double getCostoTotal() {
        double costo = 0;
        for (ItemPedido it : items) {
            costo += it.getCostoTotal();
        }
        return costo;
    }
}
