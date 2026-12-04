package servicio;

import modelo.Gasto;
import modelo.Pedido;
import persistencia.Datos;

import java.util.ArrayList;

/**
 * Servicio que registra gastos operativos y calcula ventas, costos de insumos y ganancia real diaria.
 */
public class FinanzasService {
    private Datos datos;

    public FinanzasService(Datos datos) {
        this.datos = datos;
    }

    public Datos getDatos() { return datos; }
    public void  setDatos(Datos datos) { this.datos = datos; }

    public void registrarGasto(Gasto g) {
        datos.getGastos().add(g);
    }

    public ArrayList<Gasto> listarGastos() {
        return datos.getGastos();
    }

    public double ventasDelDia(String fecha) {
        double total = 0;
        for (Pedido p : datos.getPedidos()) if (p.getFecha().equals(fecha)) total += p.getTotal();
        return total;
    }

    public double costoVentasDelDia(String fecha) {
        double total = 0;
        for (Pedido p : datos.getPedidos()) if (p.getFecha().equals(fecha)) total += p.getCostoTotal();
        return total;
    }

    public double gastosDelDia(String fecha) {
        double total = 0;
        for (Gasto g : datos.getGastos()) if (g.getFecha().equals(fecha)) total += g.getValor();
        return total;
    }
}
