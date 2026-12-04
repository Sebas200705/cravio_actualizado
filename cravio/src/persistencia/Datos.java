package persistencia;

import modelo.Gasto;
import modelo.Ingrediente;
import modelo.Pedido;
import modelo.Producto;
import modelo.Usuario;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Contenedor central serializable que almacena las listas maestras de entidades y el contador de pedidos.
 */
public class Datos implements Serializable {
    private static final long serialVersionUID = 1L;

    private ArrayList<Usuario> usuarios = new ArrayList<>();
    private ArrayList<Ingrediente> ingredientes = new ArrayList<>();
    private ArrayList<Producto>productos = new ArrayList<>();
    private ArrayList<Pedido> pedidos = new ArrayList<>();
    private ArrayList<Gasto> gastos  = new ArrayList<>();
    private String notificaciones  = "";
    private int  contadorPedidos = 0;

    public ArrayList<Usuario> getUsuarios()                          { return usuarios; }
    public void setUsuarios(ArrayList<Usuario> usuarios)             { this.usuarios = usuarios; }

    public ArrayList<Ingrediente> getIngredientes()                  { return ingredientes; }
    public void setIngredientes(ArrayList<Ingrediente> ingredientes) { this.ingredientes = ingredientes; }

    public ArrayList<Producto> getProductos()                        { return productos; }
    public void setProductos(ArrayList<Producto> productos)          { this.productos = productos; }

    public ArrayList<Pedido> getPedidos()                            { return pedidos; }
    public void setPedidos(ArrayList<Pedido> pedidos)                { this.pedidos = pedidos; }

    public ArrayList<Gasto> getGastos()                              { return gastos; }
    public void setGastos(ArrayList<Gasto> gastos)                   { this.gastos = gastos; }

    public String getNotificaciones()                                { return notificaciones; }
    public void setNotificaciones(String notificaciones)             { this.notificaciones = notificaciones; }

    public int getContadorPedidos()                                  { return contadorPedidos; }
    public void setContadorPedidos(int contadorPedidos)              { this.contadorPedidos = contadorPedidos; }

    public void sumarPedido()                                        { contadorPedidos++; }
}
