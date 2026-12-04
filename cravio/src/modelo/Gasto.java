package modelo;

import java.io.Serializable;

/**
 * Entidad que modela un gasto operativo registrado por el emprendedor en una fecha especifica.
 */
public class Gasto implements Serializable {

    private static final long serialVersionUID = 1L;

    private String desc;
    private double valor;
    private String fecha;

    public Gasto() {
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Gasto(String desc, double valor, String fecha) {
        this.desc = desc;
        this.valor = valor;
        this.fecha = fecha;
    }

    public String getDescripcion() {
        return desc;
    }

    public double getValor() {
        return this.valor;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public void setDescripcion(String descripcion) {
        this.desc = descripcion;
    }

    public String getFecha() {
        return fecha;
    }
}