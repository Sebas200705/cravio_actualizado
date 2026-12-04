package servicio;

import modelo.Comprador;
import modelo.Emprendedor;
import modelo.Usuario;
import persistencia.Datos;

/**
 * Servicio encargado de la autenticacion, validacion de credenciales y registro de usuarios.
 */
public class UsuarioService {
    private Datos datos;

    public UsuarioService(Datos datos) {
        this.datos = datos;
        if (!existe("admin")) {
            datos.getUsuarios().add(new Emprendedor("Administrador", "admin", "1234"));
        }
        if (!existe("comprador")) {
            datos.getUsuarios().add(new Comprador("Comprador", "comprador", "1234"));
        }
    }

    public Datos getDatos(){ return datos; }
    public void  setDatos(Datos datos) { this.datos = datos; }

    public Usuario login(String usuario, String clave) {
        for (Usuario u : datos.getUsuarios()) {
            if (u.getUsuario().equalsIgnoreCase(usuario) && u.claveCorrecta(clave)) return u;
        }
        return null;
    }

    public boolean existe(String usuario) {
        for (Usuario u : datos.getUsuarios()) {
            if (u.getUsuario().equalsIgnoreCase(usuario)) return true;
        }
        return false;
    }

    public void registrar(Usuario u) {
        datos.getUsuarios().add(u);
    }
}
