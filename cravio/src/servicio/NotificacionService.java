package servicio;

import persistencia.Datos;

import java.util.ArrayList;

/**
 * Servicio que administra las alertas automaticas de productos agotados por falta de stock.
 */
public class NotificacionService {
    private static final String SEPARADOR = "\n";

    private Datos datos;

    public NotificacionService(Datos datos) {
        this.datos = datos;
    }

    public Datos getDatos() { return datos; }
    public void  setDatos(Datos datos) { this.datos = datos; }

    public ArrayList<String> listar() {
        ArrayList<String> lista = new ArrayList<>();
        String texto = datos.getNotificaciones();
        if (texto == null || texto.isEmpty()) return lista;
        for (String linea : texto.split(SEPARADOR)) {
            if (!linea.isEmpty()) lista.add(linea);
        }
        return lista;
    }

    public void agregar(String aviso) {
        if (listar().contains(aviso)) return;
        String actual = datos.getNotificaciones();
        datos.setNotificaciones(actual == null || actual.isEmpty() ? aviso : actual + SEPARADOR + aviso);
    }

    public void limpiar() {
        datos.setNotificaciones("");
    }
}
