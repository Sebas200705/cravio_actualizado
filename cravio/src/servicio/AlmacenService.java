package servicio;

import persistencia.Almacen;
import persistencia.Datos;

/**
 * Servicio encargado de coordinar el guardado persistente de los datos en disco.
 */
public class AlmacenService {
    public Almacen almacen;
    public Datos datos;

    public AlmacenService(Almacen almacen, Datos datos) {
        this.almacen = almacen;
        this.datos   = datos;
    }

    public void guardar() {
        almacen.guardar(datos);
    }
}