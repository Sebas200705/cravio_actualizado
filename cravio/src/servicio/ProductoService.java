package servicio;

import modelo.Comida;
import modelo.Descuento;
import modelo.DescuentoFijo;
import modelo.DescuentoPorcentaje;
import modelo.Ingrediente;
import modelo.IngredienteReceta;
import modelo.Postre;
import modelo.Producto;
import modelo.SinDescuento;
import modelo.Vegetal;
import persistencia.Datos;

import java.util.ArrayList;

/**
 * Servicio encargado de gestionar el catalogo de productos, recetas, costos y descuentos.
 */
public class ProductoService {
    private Datos              datos;
    private IngredienteService ingredientes;

    public ProductoService(Datos datos, IngredienteService ingredientes) {
        this.datos = datos;
        this.ingredientes = ingredientes;
    }

    public Datos getDatos() { return datos; }
    public void  setDatos(Datos datos)  { this.datos = datos; }

    public IngredienteService getIngredientes(){ return ingredientes; }
    public void setIngredientes(IngredienteService ingredientes) { this.ingredientes = ingredientes; }

    public void agregar(Producto p) {
        datos.getProductos().add(p);
    }

    public boolean eliminar(int id) {
        if (id < 0 || id >= datos.getProductos().size()) return false;
        datos.getProductos().remove(id);
        return true;
    }

    public Producto crear(String categoria, String nombre, double precio, String foto) {
        Producto p;
        if (categoria.equals("POSTRE")) p = new Postre(nombre, precio, foto);
        else if (categoria.equals("VEGETAL")) p = new Vegetal(nombre, precio, foto);
        else p = new Comida(nombre, precio, foto);
        return p;
    }

    public Descuento crearDescuento(String tipo, double valor) {
        if (tipo.equals("PORCENTAJE")) return new DescuentoPorcentaje(valor);
        if (tipo.equals("FIJO")) return new DescuentoFijo(valor);
        return new SinDescuento();
    }

    public ArrayList<Producto> listar() {
        return datos.getProductos();
    }

    public Producto buscar(String nombre) {
        for (Producto p : datos.getProductos()) {
            if (p.getNombre().equalsIgnoreCase(nombre)) return p;
        }
        return null;
    }

    public double costo(Producto p) {
        double costo = 0;
        for (IngredienteReceta r : p.getReceta()) {
            Ingrediente ing = ingredientes.buscar(r.getNombreIngrediente());
            if (ing != null) costo += ing.getCostoUnitario() * r.getCantidadNecesaria();
        }
        return costo;
    }

    public boolean hayStock(Producto p, int cantidad) {
        if (p.getReceta().isEmpty()) return false;
        for (IngredienteReceta r : p.getReceta()) {
            Ingrediente ing = ingredientes.buscar(r.getNombreIngrediente());
            if (ing == null || ing.getCantidad() < r.getCantidadNecesaria() * cantidad) return false;
        }
        return true;
    }

    public boolean estaDisponible(Producto p) {
        return hayStock(p, 1);
    }
}
