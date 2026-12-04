package servicio;

import modelo.Ingrediente;
import persistencia.Datos;

import java.util.ArrayList;

/**
 * Servicio encargado de la gestion CRUD de ingredientes en el inventario.
 */
public class IngredienteService {
    private Datos datos;

    public IngredienteService(Datos datos) {
        this.datos = datos;
    }

    public Datos getDatos()            { return datos; }
    public void  setDatos(Datos datos) { this.datos = datos; }

    public Ingrediente buscar(String nombre) {
        for (Ingrediente i : datos.getIngredientes()) {
            if (i.getNombre().equalsIgnoreCase(nombre)) return i;
        }
        return null;
    }

    public void agregar(Ingrediente i) {
        datos.getIngredientes().add(i);
    }

    public boolean eliminar(int id) {
        if (id < 0 || id >= datos.getIngredientes().size()) return false;
        datos.getIngredientes().remove(id);
        return true;
    }

    public ArrayList<Ingrediente> listar() {
        return datos.getIngredientes();
    }
}
