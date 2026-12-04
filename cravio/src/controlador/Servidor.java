package controlador;

import modelo.*;
import servicio.*;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.net.BindException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.*;

/**
 * Controlador web y servidor HTTP local que gestiona las rutas API, sesiones de usuario y permisos por rol.
 */
public class Servidor {

    UsuarioService us;
    IngredienteService ing;
    ProductoService prod;
    PedidoService ped;
    NotificacionService noti;
    FinanzasService fin;
    AlmacenService store;
    RecetarioService rec;
    HashMap<String, Usuario> sesiones = new HashMap<>();



    public Servidor(UsuarioService us, IngredienteService ing, ProductoService prod, PedidoService ped,
                    NotificacionService noti, FinanzasService fin, AlmacenService store,
                    RecetarioService rec) {
        this.us = us; this.ing = ing; this.prod = prod; this.ped = ped;
        this.noti = noti; this.fin = fin; this.store = store; this.rec = rec;
    }

    public void iniciar() throws IOException {
        int p = 8080;
        HttpServer server = null;
        while (server == null) {
            try {
                server = HttpServer.create(new InetSocketAddress(InetAddress.getLoopbackAddress(), p), 0);
            } catch (BindException e) {
                p++;
                if (p > 8100) throw e;
            }
        }
        server.createContext("/", this::handler);
        server.start();
        String url = "http://localhost:" + p;
        System.out.println("Listo, entra a " + url + " (para parar oprime Stop)");
        try {
            java.awt.Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            System.out.println("se abrio solo? si no, pega la direccion arriba");
        }
    }

    void handler(HttpExchange ex) throws IOException {
        String ruta = ex.getRequestURI().getPath();
        String rta;
        int code = 200;
        String tipo = "application/json; charset=utf-8";
        try {
            if (ruta.equals("/") || ruta.equals("/index.html") || ruta.equals("/app.html")) {
                tipo = "text/html; charset=utf-8";
                rta = html();
            } else if (!ruta.startsWith("/api/")) {
                code = 404;
                tipo = "text/plain; charset=utf-8";
                rta = "No encontrado";
            } else {
                rta = api(ruta, params(ex), ex);
            }
        } catch (ExValidaciones e) {
            code = e.getCodigo();
            rta = "{\"ok\":false,\"error\":" + q(e.getMessage()) + "}";
        } catch (Exception e) {
            code = 500;
            rta = "{\"ok\":false,\"error\":" + q("Error interno: " + e) + "}";
            e.printStackTrace();
        }
        byte[] bs = rta.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", tipo);
        ex.sendResponseHeaders(code, bs.length);
        ex.getResponseBody().write(bs);
        ex.close();
    }

    String html() throws Exception {
        if (Files.exists(Paths.get("src/vista/app.html"))) {
            return new String(Files.readAllBytes(Paths.get("src/vista/app.html")), "UTF-8");
        }
        if (Files.exists(Paths.get("vista/app.html"))) {
            return new String(Files.readAllBytes(Paths.get("vista/app.html")), "UTF-8");
        }
        InputStream in = Servidor.class.getResourceAsStream("/vista/app.html");
        if (in == null) throw new ExValidaciones(500, "No encuentro app.html, pongalo en src/vista");
        String s = new String(in.readAllBytes(), "UTF-8");
        in.close();
        return s;
    }

    Map<String, String> params(HttpExchange ex) throws IOException {
        Map<String, String> m = new HashMap<>();
        cut(ex.getRequestURI().getRawQuery(), m);
        if (ex.getRequestMethod().equals("POST")) {
            cut(new String(ex.getRequestBody().readAllBytes(), "UTF-8"), m);
        }
        return m;
    }

    void cut(String texto, Map<String, String> m) throws IOException {
        if (texto == null) return;
        String[] v = texto.split("&");
        for (int k = 0; k < v.length; k++) {
            int e = v[k].indexOf('=');
            if (e < 0) continue;
            m.put(URLDecoder.decode(v[k].substring(0, e), "UTF-8"),
                    URLDecoder.decode(v[k].substring(e + 1), "UTF-8"));
        }
    }

    String api(String ruta, Map<String, String> p, HttpExchange ex) {
        if (ruta.equals("/api/ping")) return "{\"ok\":true}";
        if (ruta.equals("/api/login")) return login(p);
        if (ruta.equals("/api/registro")) return registro(p);

        String token = ex.getRequestHeaders().getFirst("X-Token");
        Usuario u = token == null ? null : sesiones.get(token);
        if (u == null) throw new ExValidaciones(401, "Sesion vencida, entre de nuevo");

        switch (ruta) {
            case "/api/yo": return "{\"ok\":true," + userJson(u) + "}";
            case "/api/menu": return menu();
            case "/api/pedido": return crearPedido(u, p);
            case "/api/mis-pedidos": return misPedidos(u);
        }

        if (!u.puedeAdministrar()) throw new ExValidaciones(403, "Solo para emprendedores.");

        switch (ruta) {
            case "/api/ingredientes": return ingredientes();
            case "/api/ingrediente": return nuevoIngrediente(p);
            case "/api/reabastecer": return reabastecer(p);
            case "/api/ingrediente-eliminar": return eliminarIngrediente(p);
            case "/api/productos-admin": return productosAdmin();
            case "/api/producto": return nuevoProducto(p);
            case "/api/producto-eliminar": return eliminarProducto(p);
            case "/api/precio": return cambiarPrecio(p);
            case "/api/descuento": return cambiarDescuento(p);
            case "/api/foto": return cambiarFoto(p);
            case "/api/recetario": return recetario();
            case "/api/receta": return receta(p);
            case "/api/cravios": return cravios(p);
            case "/api/pedidos": return pedidosVendedor(p);
            case "/api/gasto": return registrarGasto(p);
            case "/api/gastos": return gastos(p);
            case "/api/cierre": return cierre(p);
            case "/api/notificaciones": return verNotificaciones();
            case "/api/notificaciones-limpiar":
                noti.limpiar();
                store.guardar();
                return "{\"ok\":true}";
        }
        throw new ExValidaciones(404, "Ruta no encontrada: " + ruta);
    }

    String login(Map<String, String> p) {
        Usuario u = us.login(nulo(p.get("usuario")).trim(), nulo(p.get("clave")));
        if (u == null) throw new ExValidaciones(400, "Usuario o clave incorrectos");
        String token = UUID.randomUUID().toString();
        sesiones.put(token, u);
        return "{\"ok\":true,\"token\":" + q(token) + "," + userJson(u) + "}";
    }

    String registro(Map<String, String> p) {
        String nombre = nulo(p.get("nombre")).trim();
        String usuario = nulo(p.get("usuario")).trim();
        String clave = nulo(p.get("clave"));
        String tipo = nulo(p.get("tipo"));
        if (nombre.equals("") || usuario.equals("")) throw new ExValidaciones(400, "Escribe tu nombre y un usuario");
        if (nombre.length() > 60 || usuario.length() > 30) throw new ExValidaciones(400, "Nombre o usuario demasiado largo");
        if (clave.length() < 3) throw new ExValidaciones(400, "La clave debe tener minimo 3 caracteres");
        if (!tipo.equals("COMPRADOR") && !tipo.equals("VENDEDOR")) throw new ExValidaciones(400, "Elige el tipo de cuenta");
        if (us.existe(usuario)) throw new ExValidaciones(400, "Ese usuario ya existe");
        Usuario nuevo = tipo.equals("VENDEDOR")
                ? new Emprendedor(nombre, usuario, clave)
                : new Comprador(nombre, usuario, clave);
        us.registrar(nuevo);
        store.guardar();
        return "{\"ok\":true}";
    }

    String userJson(Usuario u) {
        return "\"nombre\":" + q(u.getNombre()) + ",\"usuario\":" + q(u.getUsuario()) + ",\"tipo\":" + q(u.getTipo());
    }

    String menu() {
        String[] cosas = new String[prod.listar().size()];
        int i = 0;
        for (Producto pr : prod.listar()) {
            cosas[i] = "{\"id\":" + i + ",\"nombre\":" + q(pr.getNombre()) + ",\"foto\":" + q(pr.getFoto()) + ",\"etiqueta\":" + q(pr.getEtiqueta())
                    + ",\"categoria\":" + q(pr.getCategoria())
                    + ",\"precio\":" + dec(pr.getPrecio()) + ",\"precioFinal\":" + dec(pr.getPrecioFinal())
                    + ",\"descTipo\":" + q(pr.getDescuento().getTipo())
                    + ",\"descValor\":" + dec(pr.getDescuento().getValor())
                    + ",\"disponible\":" + prod.estaDisponible(pr) + "}";
            i++;
        }
        return "{\"ok\":true,\"productos\":[" + arrayJson(cosas) + "]}";
    }

    String crearPedido(Usuario u, Map<String, String> p) {
        String items = nulo(p.get("items")).trim();
        if (items.equals("")) throw new ExValidaciones(400, "El carrito esta vacio");
        String metodo = nulo(p.get("metodo")).trim();
        if (!metodo.equals("TARJETA") && !metodo.equals("EFECTIVO"))
            throw new ExValidaciones(400, "Elige el metodo de pago: tarjeta o efectivo");
        Pedido pe = new Pedido(ped.siguienteNumero(), u.getNombre(), u.getUsuario(), LocalDate.now().toString());
        pe.setMetodoPago(metodo);
        for (String s : items.split(",")) {
            String[] ab = s.split(":");
            if (ab.length != 2) throw new ExValidaciones(400, "Pedido invalido");
            int id = aInt(ab[0], "producto");
            int cant = aInt(ab[1], "cantidad");
            if (cant <= 0 || cant > 1000) throw new ExValidaciones(400, "Cantidad invalida");
            Producto pr = getProducto(id);
            if (!prod.estaDisponible(pr)) throw new ExValidaciones(400, "'" + pr.getNombre() + "' esta agotado");
            pe.agregarItem(new ItemPedido(pr.getNombre(), cant, pr.getPrecioFinal(), prod.costo(pr),
                    pr.getPrecio() - pr.getPrecioFinal()));
        }
        if (!ped.sePuedeCumplir(pe)) throw new ExValidaciones(400, "No alcanzan los ingredientes para todo el pedido");
        ped.confirmar(pe);
        store.guardar();
        return "{\"ok\":true,\"pedido\":" + pedJson(pe, false) + "}";
    }

    String misPedidos(Usuario u) {
        ArrayList<Pedido> todos = ped.listar();
        String[] cosas = new String[todos.size()];
        int n = 0;
        for (int i = todos.size() - 1; i >= 0; i--) {
            Pedido pd = todos.get(i);
            String user = pd.getUsuario();
            boolean mio = user != null ? user.equals(u.getUsuario()) : pd.getNombreCliente().equals(u.getNombre());
            if (mio) {
                cosas[n] = pedJson(pd, false);
                n++;
            }
        }
        return "{\"ok\":true,\"pedidos\":[" + arrayJson(Arrays.copyOf(cosas, n)) + "]}";
    }

    String ingredientes() {
        String[] cosas = new String[ing.listar().size()];
        int i = 0;
        for (Ingrediente x : ing.listar()) {
            cosas[i] = "{\"id\":" + i + ",\"nombre\":" + q(x.getNombre()) + ",\"unidad\":" + q(x.getUnidad())
                    + ",\"cantidad\":" + dec(x.getCantidad()) + ",\"costo\":" + dec(x.getCostoUnitario()) + "}";
            i++;
        }
        return "{\"ok\":true,\"ingredientes\":[" + arrayJson(cosas) + "]}";
    }

    String nuevoIngrediente(Map<String, String> p) {
        String nombre = nulo(p.get("nombre")).trim();
        String unidad = nulo(p.get("unidad")).trim();
        if (nombre.equals("")) throw new ExValidaciones(400, "Escribe el nombre del ingrediente");
        if (nombre.length() > 60) throw new ExValidaciones(400, "Nombre demasiado largo");
        if (unidad.equals("")) unidad = "unidad";
        if (ing.buscar(nombre) != null) throw new ExValidaciones(400, "Ese ingrediente ya existe. Usa Reabastecer.");
        ing.agregar(new Ingrediente(nombre, unidad, aDouble(p, "cantidad", "Cantidad"), aDouble(p, "costo", "Costo")));
        store.guardar();
        return "{\"ok\":true}";
    }

    String reabastecer(Map<String, String> p) {
        Ingrediente x = getIngrediente(aInt(nulo(p.get("id")), "ingrediente"));
        x.agregarStock(aDouble(p, "cantidad", "Cantidad"));
        if (!nulo(p.get("costo")).trim().equals("")) x.setCostoUnitario(aDouble(p, "costo", "Costo"));
        store.guardar();
        return "{\"ok\":true}";
    }

    String eliminarIngrediente(Map<String, String> p) {
        int id = aInt(nulo(p.get("id")), "ingrediente");
        Ingrediente objetivo = getIngrediente(id);
        for (Producto pr : prod.listar()) {
            for (IngredienteReceta r : pr.getReceta()) {
                if (r.getNombreIngrediente().equalsIgnoreCase(objetivo.getNombre())) {
                    throw new ExValidaciones(400, "No se puede eliminar: se usa en '" + pr.getNombre() + "'");
                }
            }
        }
        ing.eliminar(id);
        store.guardar();
        return "{\"ok\":true}";
    }

    String eliminarProducto(Map<String, String> p) {
        int id = aInt(nulo(p.get("id")), "producto");
        getProducto(id);
        prod.eliminar(id);
        store.guardar();
        return "{\"ok\":true}";
    }

    String productosAdmin() {
        StringBuilder sb = new StringBuilder("{\"ok\":true,\"productos\":[");
        int i = 0;
        for (Producto pr : prod.listar()) {
            if (i > 0) sb.append(",");
            double costo = prod.costo(pr);
            sb.append("{\"id\":").append(i)
                    .append(",\"nombre\":").append(q(pr.getNombre()))
                    .append(",\"foto\":").append(q(pr.getFoto()))
                    .append(",\"etiqueta\":").append(q(pr.getEtiqueta()))
                    .append(",\"categoria\":").append(q(pr.getCategoria()))
                    .append(",\"precio\":").append(dec(pr.getPrecio()))
                    .append(",\"precioFinal\":").append(dec(pr.getPrecioFinal()))
                    .append(",\"descTipo\":").append(q(pr.getDescuento().getTipo()))
                    .append(",\"descValor\":").append(dec(pr.getDescuento().getValor()))
                    .append(",\"costo\":").append(dec(costo))
                    .append(",\"ganancia\":").append(dec(pr.getPrecioFinal() - costo))
                    .append(",\"disponible\":").append(prod.estaDisponible(pr))
                    .append(",\"receta\":[");
            boolean primera = true;
            for (IngredienteReceta r : pr.getReceta()) {
                if (!primera) sb.append(",");
                Ingrediente x = ing.buscar(r.getNombreIngrediente());
                sb.append("{\"ingrediente\":").append(q(r.getNombreIngrediente()))
                        .append(",\"unidad\":").append(q(x == null ? "" : x.getUnidad()))
                        .append(",\"cantidad\":").append(dec(r.getCantidadNecesaria()))
                        .append("}");
                primera = false;
            }
            sb.append("]}");
            i++;
        }
        return sb.append("]}").toString();
    }

    String nuevoProducto(Map<String, String> p) {
        String nombre = nulo(p.get("nombre")).trim();
        if (nombre.equals("")) throw new ExValidaciones(400, "Escribe el nombre del producto");
        if (nombre.length() > 60) throw new ExValidaciones(400, "Nombre demasiado largo");
        if (prod.buscar(nombre) != null) throw new ExValidaciones(400, "Ese producto ya existe");
        String receta = nulo(p.get("receta")).trim();
        if (receta.equals("")) throw new ExValidaciones(400, "Agrega al menos un ingrediente a la receta");
        String foto = leerFoto(p);
        String categoria = nulo(p.get("categoria")).trim();
        if (categoria.equals("")) categoria = "COMIDA";
        if (!categoria.equals("COMIDA") && !categoria.equals("POSTRE") && !categoria.equals("VEGETAL"))
            throw new ExValidaciones(400, "Categoria invalida");
        double precio = aDouble(p, "precio", "Precio");

        Producto nuevo = prod.crear(categoria, nombre, precio, foto);
        nuevo.setDescuento(leerDescuento(p, precio));
        ArrayList<Integer> ids = new ArrayList<>();
        for (String s : receta.split(",")) {
            String[] ab = s.split(":");
            if (ab.length != 2) throw new ExValidaciones(400, "Receta invalida");
            int id = aInt(ab[0], "ingrediente");
            if (ids.contains(id)) throw new ExValidaciones(400, "Ingrediente repetido en la receta");
            ids.add(id);
            double cant;
            try {
                cant = Double.parseDouble(ab[1]);
            } catch (NumberFormatException e) {
                throw new ExValidaciones(400, "Cantidad invalida en la receta");
            }
            if (cant <= 0) throw new ExValidaciones(400, "La cantidad de cada ingrediente debe ser mayor a 0");
            nuevo.agregarIngrediente(getIngrediente(id).getNombre(), cant);
        }
        prod.agregar(nuevo);
        store.guardar();
        return "{\"ok\":true}";
    }

    String cambiarPrecio(Map<String, String> p) {
        Producto pr = getProducto(aInt(nulo(p.get("id")), "producto"));
        double precio = aDouble(p, "precio", "Precio");
        Descuento d = pr.getDescuento();
        if (d.getTipo().equals("FIJO") && d.getValor() >= precio)
            throw new ExValidaciones(400, "El precio no puede ser menor o igual al descuento fijo. Cambia el descuento primero.");
        pr.setPrecio(precio);
        store.guardar();
        return "{\"ok\":true}";
    }

    String recetario() {
        String[] cosas = new String[rec.getRecetas().size()];
        int i = 0;
        for (Receta r : rec.getRecetas()) {
            cosas[i] = "{\"id\":" + i + ",\"categoria\":" + q(r.getCategoria())
                    + ",\"familia\":" + q(r.getFamilia()) + ",\"nombre\":" + q(r.getNombre())
                    + ",\"descripcion\":" + q(r.getDescripcion()) + "}";
            i++;
        }
        return "{\"ok\":true,\"saludo\":" + q(rec.getSaludo()) + ",\"categorias\":["
                + "{\"codigo\":\"COMIDA_RAPIDA\",\"nombre\":\"Comidas rápidas\",\"cantidad\":" + rec.contar("COMIDA_RAPIDA") + "},"
                + "{\"codigo\":\"POSTRE\",\"nombre\":\"Postres\",\"cantidad\":" + rec.contar("POSTRE") + "},"
                + "{\"codigo\":\"ALMUERZO\",\"nombre\":\"Almuerzos\",\"cantidad\":" + rec.contar("ALMUERZO") + "}"
                + "],\"recetas\":[" + arrayJson(cosas) + "]}";
    }

    Receta getReceta(Map<String, String> p) {
        Receta r = rec.buscar(aInt(nulo(p.get("id")), "receta"));
        if (r == null) throw new ExValidaciones(400, "Esa receta no existe");
        return r;
    }

    int leerPorciones(Map<String, String> p, Receta r) {
        String texto = nulo(p.get("porciones")).trim();
        if (texto.equals("")) return r.getPorciones();
        int n = aInt(texto, "porciones");
        if (n < 1 || n > 50) throw new ExValidaciones(400, "Las porciones deben ser entre 1 y 50");
        return n;
    }

    String receta(Map<String, String> p) {
        Receta r = getReceta(p);
        int porciones = leerPorciones(p, r);
        ArrayList<ItemReceta> lista = r.getIngredientes();
        String[] ings = new String[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            ings[i] = q(rec.textoIngrediente(r, lista.get(i), porciones));
        }
        String[] pasos = new String[r.getPasos().size()];
        for (int i = 0; i < pasos.length; i++) {
            pasos[i] = q(r.getPasos().get(i));
        }
        return "{\"ok\":true,\"categoria\":" + q(r.getCategoria()) + ",\"familia\":" + q(r.getFamilia())
                + ",\"nombre\":" + q(r.getNombre()) + ",\"descripcion\":" + q(r.getDescripcion())
                + ",\"tiempo\":" + q(r.getTiempo()) + ",\"consejo\":" + q(r.getConsejo())
                + ",\"porcionesBase\":" + r.getPorciones() + ",\"porciones\":" + porciones
                + ",\"ingredientes\":[" + arrayJson(ings) + "],\"pasos\":[" + arrayJson(pasos) + "]}";
    }

    String cravios(Map<String, String> p) {
        Receta r = getReceta(p);
        String mensaje = nulo(p.get("mensaje")).trim();
        if (mensaje.equals("")) throw new ExValidaciones(400, "Escribe tu pregunta");
        if (mensaje.length() > 300) throw new ExValidaciones(400, "La pregunta es demasiado larga");
        int actuales = leerPorciones(p, r);
        int nuevas = rec.detectarPorciones(mensaje, actuales);
        String respuesta = rec.responder(r, mensaje, nuevas, nuevas != actuales);
        return "{\"ok\":true,\"respuesta\":" + q(respuesta) + ",\"porciones\":" + nuevas + "}";
    }

    String leerFoto(Map<String, String> p) {
        String foto = nulo(p.get("foto")).trim();
        if (foto.equals("")) return "";
        if (foto.length() > 600000) throw new ExValidaciones(400, "La foto es demasiado grande");
        if (!foto.matches("data:image/(jpeg|png|webp);base64,[A-Za-z0-9+/=]+"))
            throw new ExValidaciones(400, "La foto debe ser una imagen JPG, PNG o WEBP");
        return foto;
    }

    String cambiarFoto(Map<String, String> p) {
        Producto pr = getProducto(aInt(nulo(p.get("id")), "producto"));
        pr.setFoto(leerFoto(p));
        store.guardar();
        return "{\"ok\":true}";
    }

    String cambiarDescuento(Map<String, String> p) {
        Producto pr = getProducto(aInt(nulo(p.get("id")), "producto"));
        pr.setDescuento(leerDescuento(p, pr.getPrecio()));
        store.guardar();
        return "{\"ok\":true}";
    }

    Descuento leerDescuento(Map<String, String> p, double precio) {
        String tipo = nulo(p.get("descTipo")).trim();
        if (tipo.equals("") || tipo.equals("NINGUNO")) return prod.crearDescuento("NINGUNO", 0);
        if (!tipo.equals("PORCENTAJE") && !tipo.equals("FIJO")) throw new ExValidaciones(400, "Tipo de descuento invalido");
        double valor = aDouble(p, "descValor", "Descuento");
        if (tipo.equals("PORCENTAJE") && (valor < 1 || valor > 90))
            throw new ExValidaciones(400, "El porcentaje debe estar entre 1 y 90");
        if (tipo.equals("FIJO") && (valor <= 0 || valor >= precio))
            throw new ExValidaciones(400, "El descuento fijo debe ser mayor a 0 y menor que el precio");
        return prod.crearDescuento(tipo, valor);
    }

    String pedidosVendedor(Map<String, String> p) {
        String fecha = nulo(p.get("fecha")).trim();
        ArrayList<Pedido> todos = ped.listar();
        String[] cosas = new String[todos.size()];
        int n = 0;
        for (int i = todos.size() - 1; i >= 0; i--) {
            Pedido pd = todos.get(i);
            if (fecha.equals("") || pd.getFecha().equals(fecha)) {
                cosas[n] = pedJson(pd, true);
                n++;
            }
        }
        return "{\"ok\":true,\"pedidos\":[" + arrayJson(Arrays.copyOf(cosas, n)) + "]}";
    }

    String registrarGasto(Map<String, String> p) {
        String desc = nulo(p.get("descripcion")).trim();
        if (desc.equals("")) throw new ExValidaciones(400, "Escribe en que gastaste");
        if (desc.length() > 100) throw new ExValidaciones(400, "Descripcion demasiado larga");
        fin.registrarGasto(new Gasto(desc, aDouble(p, "valor", "Valor"), LocalDate.now().toString()));
        store.guardar();
        return "{\"ok\":true}";
    }

    String gastos(Map<String, String> p) {
        String fecha = leerFecha(p);
        ArrayList<Gasto> gs = (ArrayList<Gasto>) fin.listarGastos();
        String[] cosas = new String[gs.size()];
        int n = 0;
        for (Gasto g : gs) {
            if (g.getFecha().equals(fecha)) {
                cosas[n] = "{\"descripcion\":" + q(g.getDescripcion()) + ",\"valor\":" + dec(g.getValor()) + "}";
                n++;
            }
        }
        return "{\"ok\":true,\"gastos\":[" + arrayJson(Arrays.copyOf(cosas, n)) + "],\"total\":"
                + dec(fin.gastosDelDia(fecha)) + "}";
    }

    String cierre(Map<String, String> p) {
        String fecha = leerFecha(p);
        double ventas = fin.ventasDelDia(fecha);
        double costoVentas = fin.costoVentasDelDia(fecha);
        double gastos = fin.gastosDelDia(fecha);
        int cuantos = 0;
        for (Pedido pd : ped.listar()) {
            if (pd.getFecha().equals(fecha)) cuantos++;
        }
        return "{\"ok\":true,\"fecha\":" + q(fecha) + ",\"pedidos\":" + cuantos
                + ",\"ventas\":" + dec(ventas) + ",\"costoVentas\":" + dec(costoVentas)
                + ",\"gastos\":" + dec(gastos) + ",\"reinvertir\":" + dec(costoVentas)
                + ",\"ganancia\":" + dec(ventas - costoVentas - gastos) + "}";
    }

    String verNotificaciones() {
        String[] cosas = new String[noti.listar().size()];
        int i = 0;
        for (String s : noti.listar()) {
            cosas[i] = q(s);
            i++;
        }
        return "{\"ok\":true,\"notificaciones\":[" + arrayJson(cosas) + "]}";
    }

    String pedJson(Pedido pd, boolean admin) {
        ArrayList<ItemPedido> susItems = pd.getItems();
        String[] cosas = new String[susItems.size()];
        for (int i = 0; i < susItems.size(); i++) {
            ItemPedido it = susItems.get(i);
            cosas[i] = "{\"nombre\":" + q(it.getNombreProducto()) + ",\"cantidad\":" + it.getCantidad()
                    + ",\"precio\":" + dec(it.getPrecioUnitario()) + ",\"subtotal\":" + dec(it.getSubtotal()) + "}";
        }
        String extra = "";
        if (admin) extra = ",\"costo\":" + dec(pd.getCostoTotal()) + ",\"ganancia\":"
                + dec(pd.getTotal() - pd.getCostoTotal());
        return "{\"numero\":" + pd.getNumero() + ",\"cliente\":" + q(pd.getNombreCliente())
                + ",\"fecha\":" + q(pd.getFecha()) + ",\"total\":" + dec(pd.getTotal())
                + ",\"ahorro\":" + dec(pd.getAhorro())
                + ",\"metodo\":" + q(pd.getMetodoPago()) + extra
                + ",\"items\":[" + arrayJson(cosas) + "]}";
    }

    Producto getProducto(int id) {
        if (id < 0 || id >= prod.listar().size()) throw new ExValidaciones(400, "Producto no existe");
        return prod.listar().get(id);
    }

    Ingrediente getIngrediente(int id) {
        if (id < 0 || id >= ing.listar().size()) throw new ExValidaciones(400, "Ingrediente no existe");
        return ing.listar().get(id);
    }

    String leerFecha(Map<String, String> p) {
        String f = nulo(p.get("fecha")).trim();
        if (f.equals("")) return LocalDate.now().toString();
        try {
            return LocalDate.parse(f).toString();
        } catch (Exception e) {
            throw new ExValidaciones(400, "Fecha invalida");
        }
    }

    String arrayJson(String[] cosas) {
        String r = "";
        for (int i = 0; i < cosas.length; i++) {
            if (i > 0) r += ",";
            r += cosas[i];
        }
        return r;
    }

    static String nulo(String s) {
        return s == null ? "" : s;
    }

    static int aInt(String s, String etiqueta) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            throw new ExValidaciones(400, "Valor invalido: " + etiqueta);
        }
    }

    static double aDouble(Map<String, String> p, String clave, String etiqueta) {
        String s = nulo(p.get(clave)).trim().replace(",", ".");
        double d;
        try {
            d = Double.parseDouble(s);
        } catch (NumberFormatException e) {
            throw new ExValidaciones(400, etiqueta + " no es un numero valido");
        }
        if (d < 0 || Double.isNaN(d) || Double.isInfinite(d))
            throw new ExValidaciones(400, etiqueta + " debe ser un numero igual o mayor a 0");
        return d;
    }

    static String dec(double d) {
        BigDecimal bd = new BigDecimal(d).setScale(2, RoundingMode.HALF_UP);
        return bd.stripTrailingZeros().toPlainString();
    }

    static String q(String s) {
        if (s == null) return "\"\"";
        StringBuilder sb = new StringBuilder("\"");
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '"' || c == '\\') sb.append("\\").append(c);
            else if (c == '\n') sb.append("\\n");
            else if (c == '\r') sb.append("\\r");
            else if (c == '\t') sb.append("\\t");
            else if (c < 0x20) sb.append(String.format("\\u%04x", (int) c));
            else sb.append(c);
        }
        return sb.append("\"").toString();
    }
}
