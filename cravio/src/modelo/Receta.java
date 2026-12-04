package modelo;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Clase abstracta base que modela una receta culinaria con ingredientes, pasos y consejos.
 */
public abstract class Receta implements Serializable {
    private static final long serialVersionUID = 1L;

    private String familia;
    private String nombre;
    private String descripcion;
    private int porciones;
    private String tiempo;
    private String consejo;
    private ArrayList<ItemReceta> ingredientes = new ArrayList<>();
    private ArrayList<String> pasos = new ArrayList<>();

    public Receta() {
    }

    public Receta(String familia, String nombre, String descripcion, int porciones, String tiempo, String consejo) {
        this.familia = familia;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.porciones = porciones;
        this.tiempo = tiempo;
        this.consejo = consejo;
    }

    public String getFamilia() {
        return familia;
    }

    public void setFamilia(String familia) {
        this.familia = familia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getPorciones() {
        return porciones;
    }

    public void setPorciones(int porciones) {
        this.porciones = porciones;
    }

    public String getTiempo() {
        return tiempo;
    }

    public void setTiempo(String tiempo) {
        this.tiempo = tiempo;
    }

    public String getConsejo() {
        return consejo;
    }

    public void setConsejo(String consejo) {
        this.consejo = consejo;
    }

    public ArrayList<ItemReceta> getIngredientes() {
        return ingredientes;
    }

    public void setIngredientes(ArrayList<ItemReceta> ingredientes) {
        this.ingredientes = ingredientes;
    }

    public ArrayList<String> getPasos() {
        return pasos;
    }

    public void setPasos(ArrayList<String> pasos) {
        this.pasos = pasos;
    }

    public void agregarIngrediente(String nombre, double cantidad, String unidad) {
        ingredientes.add(new ItemReceta(nombre, cantidad, unidad));
    }

    public void agregarPaso(String paso) {
        pasos.add(paso);
    }

    public abstract String getCategoria();
}
