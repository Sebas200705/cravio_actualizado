package principal;

import controlador.Servidor;
import persistencia.Almacen;
import persistencia.Datos;
import servicio.AlmacenService;
import servicio.FinanzasService;
import servicio.IngredienteService;
import servicio.NotificacionService;
import servicio.PedidoService;
import servicio.ProductoService;
import servicio.RecetarioService;
import servicio.UsuarioService;

/**
 * Clase principal que inicializa la persistencia, los servicios y arranca el servidor HTTP de Cravio.
 */
public class Main {

    public static void main(String[] args) throws Exception {

        Almacen almacenamiento = new Almacen("datos.dat");

        Datos datosPersistentes = cargarDatosPersistentes(almacenamiento);

        Servidor servidorAplicacion = prepararServidor(datosPersistentes, almacenamiento);

        servidorAplicacion.iniciar();
    }

    private static Datos cargarDatosPersistentes(Almacen almacenamiento) throws Exception {
        return almacenamiento.cargar();
    }

    private static Servidor prepararServidor(Datos datos, Almacen almacenamiento) {
        AlmacenService servicioAlmacen   = new AlmacenService(almacenamiento, datos);
        UsuarioService  servicioUsuarios = new UsuarioService(datos);
        IngredienteService servicioIngredientes = new IngredienteService(datos);
        ProductoService   servicioProductos   = new ProductoService(datos, servicioIngredientes);
        NotificacionService servicioNotificaciones = new NotificacionService(datos);
        PedidoService     servicioPedidos   = new PedidoService(datos, servicioProductos, servicioIngredientes, servicioNotificaciones);
        FinanzasService   servicioFinanzas  = new FinanzasService(datos);
        RecetarioService  servicioRecetario = new RecetarioService();

        return new Servidor(
                servicioUsuarios,
                servicioIngredientes,
                servicioProductos,
                servicioPedidos,
                servicioNotificaciones,
                servicioFinanzas,
                servicioAlmacen,
                servicioRecetario
        );
    }
}