package servicio;

import modelo.Ingrediente;
import modelo.IngredienteReceta;
import modelo.ItemPedido;
import modelo.Pedido;
import modelo.Producto;
import persistencia.Datos;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Servicio que valida disponibilidad de ingredientes, confirma pedidos y descuenta inventario.
 */
public class PedidoService {
    private Datos datos;
    private ProductoService productos;
    private IngredienteService ingredientes;
    private NotificacionService notificaciones;

    public PedidoService(Datos datos, ProductoService productos, IngredienteService ingredientes,
                         NotificacionService notificaciones) {
        this.datos = datos;
        this.productos = productos;
        this.ingredientes = ingredientes;
        this.notificaciones = notificaciones;
    }

    public Datos getDatos()  { return datos; }
    public void  setDatos(Datos datos)  { this.datos = datos; }

    public ProductoService getProductos()  { return productos; }
    public void setProductos(ProductoService productos) { this.productos = productos; }

    public IngredienteService getIngredientes() { return ingredientes; }
    public void setIngredientes(IngredienteService ingredientes) { this.ingredientes = ingredientes; }

    public NotificacionService getNotificaciones() { return notificaciones; }
    public void setNotificaciones(NotificacionService notificaciones) { this.notificaciones = notificaciones; }

    public int siguienteNumero() {
        return datos.getContadorPedidos() + 1;
    }

    public ArrayList<Pedido> listar() {
        return datos.getPedidos();
    }

    public boolean sePuedeCumplir(Pedido pedido) {
        HashMap<String, Double> necesario = new HashMap<>();
        for (ItemPedido it : pedido.getItems()) {
            Producto p = productos.buscar(it.getNombreProducto());
            if (p == null) return false;
            for (IngredienteReceta r : p.getReceta()) {
                String clave = r.getNombreIngrediente().toLowerCase();
                double suma = necesario.getOrDefault(clave, 0.0) + r.getCantidadNecesaria() * it.getCantidad();
                necesario.put(clave, suma);
            }
        }
        for (String nombre : necesario.keySet()) {
            Ingrediente ing = ingredientes.buscar(nombre);
            if (ing == null || ing.getCantidad() < necesario.get(nombre)) return false;
        }
        return true;
    }

    public void confirmar(Pedido pedido) {
        for (ItemPedido it : pedido.getItems()) {
            Producto p = productos.buscar(it.getNombreProducto());
            for (IngredienteReceta r : p.getReceta()) {
                Ingrediente ing = ingredientes.buscar(r.getNombreIngrediente());
                ing.descontar(r.getCantidadNecesaria() * it.getCantidad());
            }
        }
        datos.sumarPedido();
        datos.getPedidos().add(pedido);
        revisarAgotados();
    }

    private void revisarAgotados() {
        for (Producto p : productos.listar()) {
            if (!productos.estaDisponible(p)) {
                notificaciones.agregar("El producto '" + p.getNombre() + "' quedo FUERA DE VENTA por falta de ingredientes.");
            }
        }
    }
}
