package servicio;

import modelo.ItemReceta;
import modelo.Receta;
import modelo.RecetaAlmuerzo;
import modelo.RecetaComidaRapida;
import modelo.RecetaPostre;

import java.util.ArrayList;

/**
 * Servicio del libro de recetas que gestiona preparaciones, escalado de porciones y consultas del asistente.
 */
public class RecetarioService {
    private ArrayList<Receta> recetas = new ArrayList<>();

    private String[] sustitutos = {
            "leche condensada|Cocina 2 tazas de leche con 1/2 taza de azúcar a fuego bajo hasta que se reduzca a la mitad.",
            "leche de coco|Puedes usar leche entera con un poco de coco rallado, o crema de leche con un poco de agua.",
            "leche|Sirve leche de soya, de almendras o de avena en la misma cantidad.",
            "mantequilla|Puedes usar margarina en la misma cantidad, o aceite (usa un poco menos).",
            "huevo|En postres, 1 huevo se reemplaza por 1 cucharada de maicena con 3 de agua, o por medio banano maduro machacado.",
            "crema de leche|Puedes usar nata o leche evaporada bien fría (no monta igual si es para batir).",
            "queso crema|Puedes licuar queso campesino con un poco de crema de leche.",
            "queso|Puedes usar queso doble crema, campesino o cuajada, según lo que tengas.",
            "tocineta|Puedes usar jamón ahumado, chorizo picado o panceta.",
            "pechuga|Sirve muslo de pollo deshuesado o carne de cerdo en tiras.",
            "carne molida|Puedes usar carne de cerdo molida o una mezcla de res y cerdo.",
            "chorizo|Puedes usar salchicha ranchera o longaniza.",
            "harina de trigo|Puedes usar harina de arroz o de maíz, aunque la textura cambia un poco.",
            "polvo de hornear|Por cada cucharadita: 1/4 de cucharadita de bicarbonato más 1/2 cucharadita de jugo de limón.",
            "levadura|Si no tienes levadura seca, usa el doble de cantidad de levadura fresca.",
            "azucar glass|Muele azúcar normal en la licuadora hasta que quede como polvo.",
            "azucar|Puedes usar panela rallada o miel (usa un poco menos).",
            "mayonesa|Puedes usar yogur natural espeso con unas gotas de limón.",
            "salsa de soya|Puedes usar salsa inglesa con una pizca de sal.",
            "albahaca|Puedes usar orégano o perejil.",
            "limon|Sirve vinagre blanco o jugo de naranja agria, en menor cantidad.",
            "cilantro|Puedes usar perejil.",
            "comino|Puedes usar pimentón en polvo o un poco de curry suave.",
            "pimenton|Puedes usar ají dulce o pimiento rojo de frasco.",
            "papa|Puedes usar yuca o plátano verde frito.",
            "arroz|Puedes usar quinua o pasta pequeña.",
            "chocolate|Usa 3 cucharadas de cocoa con 1 cucharada de mantequilla por cada 30 g de chocolate.",
            "pan de hamburguesa|Puedes usar pan de molde tostado o pan árabe.",
            "pan de perro|Puedes usar un pan alargado pequeño o una baguette."
    };

    private String[] queSucede = {
            "carne;bistec;res ;lomo;churrasco;chorizo;tocineta|Si dejas la carne más tiempo del indicado (por ejemplo 10 minutos en vez de 5), queda más seca y dura porque pierde sus jugos, y por fuera se puede quemar. Si ya te pasaste, agrega un chorrito de agua o de salsa, tapa 2 o 3 minutos y se suaviza un poco. Para la próxima: fuego alto, poco tiempo y 3 minutos de reposo.",
            "pollo;pechuga;alitas;nuggets;milanesa|El pollo de más queda seco y fibroso, y si va apanado se puede quemar por fuera. Eso sí, nunca lo dejes crudo por dentro: no debe tener partes rosadas ni jugo rojo. Si se dora muy rápido, baja el fuego y tapa.",
            "papa;patacon;platano;yuca|La papa o el plátano fritos de más se oscurecen, amargan y quedan duros; de menos quedan blandos y aceitosos. Busca un dorado claro. Si el aceite está muy caliente se dora por fuera y queda crudo por dentro.",
            "destap|Si destapas el arroz o el guiso mientras se cocina, se escapa el vapor y se cocina desparejo: el arroz queda duro arriba y blando abajo. Tapa y espera el tiempo indicado.",
            "arroz|Si cocinas el arroz de más queda blando y pegajoso; de menos, duro. Cocínalo tapado y a fuego bajo sin destapar. Si quedó duro, agrega un chorrito de agua caliente, tapa y espera 5 minutos.",
            "pasta;espagueti;macarron|La pasta pasada de cocción queda blanda y pegajosa; poco cocida queda dura. Sigue el tiempo del paquete (1 minuto menos si va a terminar en la salsa) y no la enjuagues.",
            "pescado;mojarra;filete|El pescado se cocina muy rápido: si te pasas queda seco y se desbarata. Ya está cuando la carne se ve opaca y se separa fácil con el tenedor.",
            "huevo;tortilla;revuelto|El huevo de más queda gomoso y seco, y la tortilla se endurece. Usa fuego bajo y retírala cuando esté firme pero todavía húmeda.",
            "torta;ponque;brownie;galleta;horno;hornea|Si dejas más tiempo en el horno, la preparación queda seca y con bordes duros o quemados; con menos tiempo queda cruda por dentro y se baja. Revisa con un palillo. Los brownies y las galletas se sacan un poco antes porque siguen cocinándose en la bandeja.",
            "helado;congel;paleta;sorbete|Si el helado pasa mucho tiempo congelado se cristaliza y queda duro: sácalo 5 o 10 minutos antes de servir. Si lo congelas menos, queda blando y no se puede servir en bolas.",
            "sal ;salado;salada|Si te pasaste de sal, agrega más ingredientes sin sal (papa, arroz, agua o crema) para repartirla; ayuda un poco una papa cruda en trozos. Lo mejor es sazonar poco al inicio y ajustar al final.",
            "aceite;fritura;freir;frito|Si el aceite está muy caliente, quema por fuera y deja crudo por dentro; si está muy frío, la comida absorbe aceite y queda grasosa. Lo ideal son 170 a 180 °C: un palito de madera debe burbujear a su alrededor.",
            "masa;pizza;levadura|Si dejas reposar la masa más tiempo crece de más y puede saber agria; con menos tiempo queda densa. Una hora en un lugar tibio suele ser justa.",
            "queso;gratin|Si gratinas de más, el queso se pone gomoso y se quema. Con 4 o 5 minutos basta.",
            "sopa;sancocho;lenteja;crema|Si la sopa hierve de más, las verduras se deshacen y el caldo se reduce. Agrega agua caliente y rectifica la sal. Las cremas con leche o crema no deben hervir fuerte porque se cortan.",
            "salsa;guiso;boloñesa;bolonesa|Si la salsa hierve de más se espesa y se puede pegar. Agrega un poco de agua o caldo y baja el fuego.",
            "azucar;dulce|Más azúcar de la indicada hace el postre más dulce y se puede quemar en el horno; con menos queda menos dorado y menos dulce."
    };

    private String[] dudas = {
            "quien eres;que eres;eres una ia;eres ia;eres real;inteligencia artificial;eres un robot|Soy Cravios, el asistente del libro de recetas. Funciono con las recetas y los conocimientos de cocina que me programaron. No soy una IA que responda cualquier tema, pero intento entender tu pregunta y orientarte.",
            "cuanto dura;cuantos dias;conservar;guardar;guardo;nevera;congel;refriger|Casi todo se guarda 2 o 3 días en la nevera, en recipiente tapado. Los postres con crema o huevo, 2 días. Los guisos, sopas y masas se pueden congelar hasta 2 meses. Los fritos es mejor hacerlos en el momento.",
            "recalent;calentar de nuevo;volver a calentar|Recalienta a fuego bajo, tapado y con un chorrito de agua o caldo. Los fritos, mejor en el horno 5 minutos para que vuelvan a quedar crocantes.",
            "picante;aji ;cayena|Para hacerlo más picante agrega ají o salsa picante de a poco. Para bajar el picante agrega crema de leche, queso o una pizca de azúcar.",
            "celiac;gluten|Para una versión sin gluten cambia la harina de trigo por harina de arroz o de maíz y revisa que las salsas y los embutidos no tengan gluten.",
            "vegetariano;vegano|Para una versión vegetariana cambia la carne por lentejas, champiñones, soya texturizada o más verduras. Para vegana cambia también los lácteos y el huevo (pregúntame por los reemplazos).",
            "alergi|Si alguien tiene alergias, revisa las etiquetas de salsas, panes y embutidos, y usa utensilios limpios para evitar contaminación cruzada.",
            "esta lista;esta listo;cuando esta;como se que;como saber;punto de|Algunas señales: la carne sin partes rosadas (o al punto que prefieras), las papas doradas y tiernas al pincharlas, la torta con el palillo limpio, y el arroz con los granos sueltos y sin agua en la superficie.",
            "se pega;me pega;pegando;se adhiere|Se pega por poco aceite, fuego muy alto o mover la comida antes de tiempo. Usa sartén antiadherente, caliéntala antes de poner la comida y no la muevas hasta que se dore.",
            "duro;seca;seco|Suele pasar por cocinar de más o a fuego muy alto. Baja el fuego, acorta el tiempo y deja reposar. Para rescatarlo, agrega salsa o caldo y tapa 2 o 3 minutos.",
            "aguado;aguada;liquido|Faltó reducir o escurrir. Cocina destapado a fuego medio hasta que espese, o agrega un poco de maicena disuelta en agua fría.",
            "soso;sosa;sin sabor|Le falta sal, algo ácido o especias. Agrega sal de a poco, unas gotas de limón y más ajo o comino.",
            "quemo;quemado;quemada;quemé|Si se quemó el fondo, no raspes: pasa lo que quedó bueno a otra olla. Retira lo oscuro y corrige el sabor con un poco de salsa, azúcar o limón.",
            "salpica;salpique;salpicar;salta el aceite;evito que|Seca muy bien los alimentos antes de freír, usa una sartén honda sin llenarla más de la mitad y baja un poco el fuego si el aceite salta mucho. Pon la comida con cuidado, alejando el brazo, y tapa con una malla si tienes.",
            "sin horno;no tengo horno|Sin horno: tortas y brownies se pueden hacer en una olla tapada a fuego muy bajo (40 a 50 minutos); la pizza y las alitas, en sartén tapada a fuego medio-bajo; o prepáralos en su versión frita.",
            "microondas|El microondas sirve para derretir chocolate y mantequilla (en tandas de 20 segundos) y para recalentar. No dora ni fríe.",
            "airfryer;freidora de aire|En freidora de aire usa unos 180 °C: papas 15 a 20 minutos, alitas 20 a 25 y nuggets 10 a 12, moviéndolos a la mitad. Pinta con muy poco aceite.",
            "olla a presion;olla express|En olla a presión las carnes duras tardan unos 25 a 30 minutos y las lentejas o frijoles 15 a 20, contados desde que empieza a silbar.",
            "caloria;engorda;saludable;light|No calculo calorías exactas. Para una versión más ligera usa horno o freidora de aire en vez de freír, menos azúcar y más verduras.",
            "temperatura;grados;fuego;a que fuego|Fuego medio para guisar y dorar, alto para sellar carnes y saltear, y bajo para arroces y salsas. En el horno: tortas a 180 °C; pizza y alitas a 200 o 220 °C."
    };

    public RecetarioService() {
        cargarComidasRapidas();
        cargarPostres();
        cargarAlmuerzos();
    }

    public ArrayList<Receta> getRecetas() {
        return recetas;
    }

    public void setRecetas(ArrayList<Receta> recetas) {
        this.recetas = recetas;
    }

    public String getSaludo() {
        return "¡Hola! Mi nombre es Cravios, ¿en qué te puedo ayudar?";
    }

    public Receta buscar(int id) {
        if (id < 0 || id >= recetas.size()) return null;
        return recetas.get(id);
    }

    public int contar(String categoria) {
        int total = 0;
        for (Receta r : recetas) {
            if (r.getCategoria().equals(categoria)) total++;
        }
        return total;
    }

    public String cantidadTexto(double cantidad, String unidad) {
        if (unidad.equals("g") || unidad.equals("ml")) {
            if (cantidad >= 1000) {
                String grande = unidad.equals("g") ? "kg" : "l";
                return decimalTexto(cantidad / 1000) + " " + grande;
            }
            return Math.round(cantidad) + " " + unidad;
        }
        double cuartos = Math.round(cantidad * 4) / 4.0;
        if (cuartos < 0.25) cuartos = 0.25;
        int entero = (int) cuartos;
        double resto = cuartos - entero;
        String fraccion = "";
        if (resto == 0.25) fraccion = "1/4";
        if (resto == 0.5) fraccion = "1/2";
        if (resto == 0.75) fraccion = "3/4";
        String numero;
        if (entero == 0) numero = fraccion;
        else if (fraccion.equals("")) numero = String.valueOf(entero);
        else numero = entero + " " + fraccion;
        String nombreUnidad = unidad;
        if (cuartos > 1) {
            if (unidad.endsWith("d")) nombreUnidad = unidad + "es";
            else nombreUnidad = unidad + "s";
        }
        return numero + " " + nombreUnidad;
    }

    private String decimalTexto(double valor) {
        double redondeado = Math.round(valor * 100) / 100.0;
        if (redondeado == Math.floor(redondeado)) return String.valueOf((int) redondeado);
        return String.valueOf(redondeado).replace(".", ",");
    }

    public double escalar(double cantidad, int base, int porciones) {
        return cantidad * porciones / base;
    }

    public String textoIngrediente(Receta r, ItemReceta it, int porciones) {
        String nombre = it.getNombre();
        String minuscula = nombre.substring(0, 1).toLowerCase() + nombre.substring(1);
        if (it.getUnidad().equals("al gusto")) return minuscula + " al gusto";
        double cantidad = escalar(it.getCantidad(), r.getPorciones(), porciones);
        return cantidadTexto(cantidad, it.getUnidad()) + " de " + minuscula;
    }

    public String listaIngredientes(Receta r, int porciones) {
        String texto = "";
        for (ItemReceta it : r.getIngredientes()) {
            texto = texto + "• " + textoIngrediente(r, it, porciones) + "\n";
        }
        return texto.trim();
    }

    public String listaPasos(Receta r) {
        String texto = "";
        int n = 1;
        for (String paso : r.getPasos()) {
            texto = texto + n + ". " + paso + "\n";
            n++;
        }
        return texto.trim();
    }

    private String limpiar(String texto) {
        String t = texto.toLowerCase();
        t = t.replace("á", "a").replace("é", "e").replace("í", "i").replace("ó", "o").replace("ú", "u");
        t = t.replace("ü", "u").replace("ñ", "n");
        t = t.replaceAll("[^a-z0-9 ]", " ");
        return " " + t.replaceAll("\\s+", " ").trim() + " ";
    }

    private boolean tiene(String texto, String palabras) {
        String[] lista = palabras.split(",");
        for (int i = 0; i < lista.length; i++) {
            if (texto.contains(lista[i])) return true;
        }
        return false;
    }

    private String numerosEnLetras(String m) {
        String[] letras = {" un ", " una ", " dos ", " tres ", " cuatro ", " cinco ", " seis ", " siete ", " ocho ", " nueve ", " diez ", " doce "};
        String[] numeros = {" 1 ", " 1 ", " 2 ", " 3 ", " 4 ", " 5 ", " 6 ", " 7 ", " 8 ", " 9 ", " 10 ", " 12 "};
        for (int i = 0; i < letras.length; i++) {
            m = m.replace(letras[i], numeros[i]);
        }
        return m;
    }

    private int primerNumero(String texto) {
        int valor = -1;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c >= '0' && c <= '9') {
                if (valor == -1) valor = 0;
                valor = valor * 10 + (c - '0');
                if (valor > 1000) return valor;
            } else if (valor != -1) {
                return valor;
            }
        }
        return valor;
    }

    public int detectarPorciones(String mensaje, int actuales) {
        String m = numerosEnLetras(limpiar(mensaje));
        int n = primerNumero(m);
        if (n < 1 || n > 50) return actuales;
        boolean pideCambio = tiene(m, "persona,porcion,racion,comensal,gente,plato");
        if (m.contains(" para " + n + " ")) pideCambio = true;
        if (m.contains(" paso " + n + " ")) pideCambio = false;
        if (pideCambio) return n;
        return actuales;
    }

    private String buscarEn(String[] tabla, String m) {
        for (int i = 0; i < tabla.length; i++) {
            int corte = tabla[i].indexOf('|');
            String respuesta = tabla[i].substring(corte + 1);
            String[] originales = tabla[i].substring(0, corte).split(";");
            for (int k = 0; k < originales.length; k++) {
                String clave = originales[k].toLowerCase().replace("á", "a").replace("é", "e").replace("í", "i")
                        .replace("ó", "o").replace("ú", "u").replace("ñ", "n");
                if (m.contains(" " + clave)) return respuesta;
            }
        }
        return null;
    }

    private String pasoRelacionado(Receta r, String m) {
        String[] palabras = m.trim().split(" ");
        int mejor = -1;
        int puntos = 0;
        for (int i = 0; i < r.getPasos().size(); i++) {
            String paso = limpiar(r.getPasos().get(i));
            int cuenta = 0;
            for (int k = 0; k < palabras.length; k++) {
                if (palabras[k].length() >= 5 && paso.contains(" " + palabras[k])) cuenta++;
            }
            if (cuenta > puntos) {
                puntos = cuenta;
                mejor = i;
            }
        }
        if (mejor == -1) return null;
        return "No tengo una respuesta exacta para eso, pero mira el paso " + (mejor + 1) + " de la receta:\n"
                + r.getPasos().get(mejor);
    }

    private ArrayList<ItemReceta> ingredientesNombrados(Receta r, String m) {
        String ignorar = " para freir picada picado rallado rallada cocido cocida tierno maduro desgranado molida molido triturado derretida derretido dulce tibia fria frio en con ";
        ArrayList<ItemReceta> encontrados = new ArrayList<>();
        for (ItemReceta it : r.getIngredientes()) {
            String[] palabras = limpiar(it.getNombre()).trim().split(" ");
            boolean coincide = false;
            for (int i = 0; i < palabras.length; i++) {
                String palabra = palabras[i];
                if (palabra.length() < 4) continue;
                if (ignorar.contains(" " + palabra + " ")) continue;
                if (m.contains(" " + palabra)) coincide = true;
            }
            if (coincide) encontrados.add(it);
        }
        return encontrados;
    }

    public String responder(Receta r, String mensaje, int porciones, boolean cambioPorciones) {
        String t = limpiar(mensaje);
        String m = numerosEnLetras(t);
        String porcionesTexto = porciones + (porciones == 1 ? " porción" : " porciones");

        if (m.trim().equals("")) return ayuda();

        ArrayList<ItemReceta> nombrados = ingredientesNombrados(r, m);

        if (cambioPorciones) {
            if (nombrados.isEmpty()) {
                return "Listo, ajusté la receta de " + r.getNombre() + " para " + porcionesTexto + ". Ahora necesitas:\n"
                        + listaIngredientes(r, porciones);
            }
            String parcial = "Listo, para " + porcionesTexto + " necesitas:\n";
            for (ItemReceta it : nombrados) {
                parcial = parcial + "• " + textoIngrediente(r, it, porciones) + "\n";
            }
            return parcial.trim();
        }

        if (m.contains(" paso ") && primerNumero(m) >= 1) {
            int n = primerNumero(m);
            if (n <= r.getPasos().size()) return "Paso " + n + ": " + r.getPasos().get(n - 1);
            return "Esta receta tiene " + r.getPasos().size() + " pasos. Dime un número entre 1 y " + r.getPasos().size() + ".";
        }

        boolean preguntaQueSi = tiene(m, "que pasa,que sucede,que ocurre,mas tiempo,menos tiempo,demasiado,me pase,que hago si,y si ,si dejo,si lo dejo,si la dejo,si me quedo");
        if (preguntaQueSi) {
            if (tiene(m, "en vez de,en lugar de,reemplaz,sustit")) {
                String cambio = buscarEn(sustitutos, t);
                if (cambio != null) return cambio;
            }
            String queSi = buscarEn(queSucede, t);
            if (queSi != null) return queSi;
            String general = buscarEn(dudas, t);
            if (general != null) return general;
            return "Pasarte del tiempo suele dejar la comida más seca, dura o quemada; quedarte corto la deja cruda o sin sabor. "
                    + "Dime con qué ingrediente (carne, pollo, papa, arroz...) y qué cambio quieres hacer, y te cuento qué pasa.";
        }

        if (tiene(m, "tiempo,demora,tarda,tardo,duracion,cuantos minutos,cuantas horas")) {
            return r.getNombre() + " tarda aproximadamente " + r.getTiempo() + ".";
        }

        if (tiene(m, "consejo,truco,secreto,tip ,tips,recomend,sugerencia")) {
            return "Mi consejo para " + r.getNombre() + ": " + r.getConsejo();
        }

        String generalAntes = buscarEn(dudas, t);
        if (generalAntes != null) return generalAntes;

        if (tiene(m, "sustit,reemplaz,remplaz,en vez de,en lugar de,no tengo,no hay,alternativa,cambiar el,cambiar la")) {
            String cambio = buscarEn(sustitutos, t);
            if (cambio != null) return cambio;
            return "¿Qué ingrediente quieres reemplazar? Por ejemplo: ¿con qué reemplazo la mantequilla?";
        }

        if (tiene(m, "costo,cuesta,precio,vender,venta,ganancia,cobrar,negocio")) {
            return "Si quieres vender " + r.getNombre() + ", agrega primero los ingredientes con su costo en la pestaña Ingredientes. "
                    + "Luego crea el producto en Productos con esta misma receta y el sistema calcula el costo y tu ganancia por unidad.";
        }

        boolean pideCantidad = tiene(m, "cuanto,cuanta,cuantos,cuantas,cantidad,gramos,mililitros,pongo, echo,agrego,anado, uso ,medida,necesito de");
        boolean pidePasos = tiene(m, "paso,prepar,hacer,hago,cocin,elabor,procedimiento,instruccion,como se,como lo,como la,como hago");

        if (!nombrados.isEmpty() && (pideCantidad || !pidePasos)) {
            if (nombrados.size() == 1) {
                ItemReceta it = nombrados.get(0);
                return "Para " + porcionesTexto + " de " + r.getNombre() + " usa " + textoIngrediente(r, it, porciones) + ".";
            }
            String lista = "Para " + porcionesTexto + " necesitas:\n";
            for (ItemReceta it : nombrados) {
                lista = lista + "• " + textoIngrediente(r, it, porciones) + "\n";
            }
            return lista.trim();
        }

        if (pidePasos) {
            return "Así se prepara " + r.getNombre() + ":\n" + listaPasos(r);
        }

        if (tiene(m, "ingrediente,lleva,necesit,compr,materiales,que va,cuanto")) {
            return "Para " + porcionesTexto + " de " + r.getNombre() + " necesitas:\n" + listaIngredientes(r, porciones);
        }

        if (tiene(m, "receta,completa,todo")) {
            return "Receta de " + r.getNombre() + " para " + porcionesTexto + ":\n" + listaIngredientes(r, porciones)
                    + "\n\nPreparación:\n" + listaPasos(r);
        }

        if (tiene(m, "gracias,genial,perfecto,excelente,listo")) {
            return "¡Con gusto! Si quieres, pregúntame otra cosa sobre " + r.getNombre() + " o elige otra receta.";
        }

        if (tiene(m, " hola ,buenas,buenos dias,buenas tardes,buenas noches, hey ")) {
            return "¡Hola! Estoy lista para ayudarte con " + r.getNombre() + ". ¿Quieres saber los ingredientes, los pasos o cambiar las porciones?";
        }

        String relacionado = pasoRelacionado(r, m);
        if (relacionado != null) return relacionado;

        return "No estoy segura de haber entendido tu pregunta. Soy un asistente con las recetas del libro, así que puedo ayudarte mejor con esto:\n"
                + ayudaLista();
    }

    private String ayuda() {
        return "Puedo ayudarte con esta receta. Prueba preguntarme:\n" + ayudaLista();
    }

    private String ayudaLista() {
        return "• ¿Qué ingredientes lleva?\n"
                + "• ¿Cómo se prepara?\n"
                + "• ¿Cuánto necesito de papa?\n"
                + "• Hazla para 6 personas\n"
                + "• ¿Cuánto tiempo se demora?\n"
                + "• Dame un consejo\n"
                + "• ¿Qué pasa si la dejo más tiempo?\n"
                + "• ¿Con qué reemplazo la mantequilla?\n"
                + "• ¿Cuánto dura en la nevera?";
    }

    private void cargarComidasRapidas() {
        Receta r;
        r = new RecetaComidaRapida("Salchipapa", "Salchipapa sencilla", "La clásica: papas fritas crocantes con salchicha y salsas.", 2, "25 minutos", "Seca bien las papas antes de freír: así quedan crocantes y el aceite no salpica.");
        r.agregarIngrediente("Papa", 500, "g");
        r.agregarIngrediente("Salchicha", 4, "unidad");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Salsa de tomate", 4, "cucharada");
        r.agregarIngrediente("Mayonesa", 4, "cucharada");
        r.agregarPaso("Pela las papas, córtalas en bastones, lávalas con agua y sécalas muy bien con un paño.");
        r.agregarPaso("Calienta el aceite a fuego medio-alto (unos 170 °C) y fríe las papas de 6 a 8 minutos hasta que estén doradas. Escúrrelas y échales sal.");
        r.agregarPaso("Corta las salchichas en rodajas y fríelas 3 minutos hasta que se doren por los bordes.");
        r.agregarPaso("Mezcla las papas con las salchichas en un plato hondo.");
        r.agregarPaso("Sirve bañada con la salsa de tomate y la mayonesa.");
        recetas.add(r);

        r = new RecetaComidaRapida("Salchipapa", "Salchipapa con carne", "Papas y salchicha con carne de res salteada con cebolla.", 2, "40 minutos", "Corta la carne en tiras delgadas y saltéala a fuego muy alto para que quede jugosa y no se cueza en su líquido.");
        r.agregarIngrediente("Papa", 500, "g");
        r.agregarIngrediente("Salchicha", 2, "unidad");
        r.agregarIngrediente("Carne de res en tiras", 250, "g");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarIngrediente("Salsa de ajo", 3, "cucharada");
        r.agregarIngrediente("Salsa de tomate", 3, "cucharada");
        r.agregarPaso("Pela las papas, córtalas en bastones, lávalas con agua y sécalas muy bien con un paño.");
        r.agregarPaso("Calienta el aceite a fuego medio-alto (unos 170 °C) y fríe las papas de 6 a 8 minutos hasta que estén doradas. Escúrrelas y échales sal.");
        r.agregarPaso("Sazona la carne con sal, pimienta y el ajo picado. Déjala reposar 10 minutos.");
        r.agregarPaso("En una sartén bien caliente con un poco de aceite, saltea la carne 5 minutos y agrega la cebolla en tiras 2 minutos más.");
        r.agregarPaso("Fríe las salchichas en rodajas 3 minutos.");
        r.agregarPaso("Arma el plato: papas, salchicha y encima la carne con cebolla. Termina con las salsas.");
        recetas.add(r);

        r = new RecetaComidaRapida("Salchipapa", "Salchipapa con pollo", "Papas y salchicha con pollo en cubos sazonado con comino.", 2, "40 minutos", "Deja el pollo en limón y sal 15 minutos antes de cocinarlo: queda más tierno y con mejor sabor.");
        r.agregarIngrediente("Papa", 500, "g");
        r.agregarIngrediente("Salchicha", 2, "unidad");
        r.agregarIngrediente("Pechuga de pollo", 250, "g");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Comino", 0.5, "cucharadita");
        r.agregarIngrediente("Limón", 1, "unidad");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Salsa de ajo", 3, "cucharada");
        r.agregarIngrediente("Salsa de tomate", 3, "cucharada");
        r.agregarPaso("Pela las papas, córtalas en bastones, lávalas con agua y sécalas muy bien con un paño.");
        r.agregarPaso("Calienta el aceite a fuego medio-alto (unos 170 °C) y fríe las papas de 6 a 8 minutos hasta que estén doradas. Escúrrelas y échales sal.");
        r.agregarPaso("Corta el pollo en cubos y sazónalo con sal, ajo picado, comino y el jugo del limón. Reposa 15 minutos.");
        r.agregarPaso("Dora el pollo en una sartén con un poco de aceite durante 7 minutos, moviéndolo, hasta que esté bien cocido.");
        r.agregarPaso("Fríe las salchichas en rodajas 3 minutos.");
        r.agregarPaso("Sirve las papas con la salchicha y el pollo encima, y agrega las salsas.");
        recetas.add(r);

        r = new RecetaComidaRapida("Salchipapa", "Salchipapa gratinada", "Con queso derretido y tocineta crocante por encima.", 2, "35 minutos", "Gratina solo 4 o 5 minutos: si te pasas, las papas se ablandan.");
        r.agregarIngrediente("Papa", 500, "g");
        r.agregarIngrediente("Salchicha", 3, "unidad");
        r.agregarIngrediente("Queso mozzarella rallado", 150, "g");
        r.agregarIngrediente("Tocineta", 4, "lonja");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Salsa de tomate", 3, "cucharada");
        r.agregarPaso("Pela las papas, córtalas en bastones, lávalas con agua y sécalas muy bien con un paño.");
        r.agregarPaso("Calienta el aceite a fuego medio-alto (unos 170 °C) y fríe las papas de 6 a 8 minutos hasta que estén doradas. Escúrrelas y échales sal.");
        r.agregarPaso("Fríe la tocineta hasta que quede crocante, escúrrela y pícala.");
        r.agregarPaso("Fríe las salchichas en rodajas 3 minutos.");
        r.agregarPaso("Pon las papas y la salchicha en un recipiente apto para horno y cubre con el queso y la tocineta.");
        r.agregarPaso("Gratina en el horno a 200 °C durante 4 o 5 minutos hasta que el queso burbujee. Sirve con salsa de tomate.");
        recetas.add(r);

        r = new RecetaComidaRapida("Perro caliente", "Perro normal", "El perro caliente de siempre, con salsas y papitas.", 2, "15 minutos", "Calienta el pan unos segundos en la plancha: queda suave por dentro y no se rompe.");
        r.agregarIngrediente("Pan de perro", 2, "unidad");
        r.agregarIngrediente("Salchicha", 2, "unidad");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarIngrediente("Mostaza", 1, "cucharadita");
        r.agregarIngrediente("Papa ripio", 0.5, "taza");
        r.agregarPaso("Hierve las salchichas 5 minutos en agua o dóralas en una sartén con un poco de aceite.");
        r.agregarPaso("Abre los panes por la mitad sin separarlos y caliéntalos un momento en la plancha.");
        r.agregarPaso("Coloca la salchicha dentro del pan.");
        r.agregarPaso("Agrega la salsa de tomate, la mayonesa y la mostaza, y termina con el ripio de papa.");
        recetas.add(r);

        r = new RecetaComidaRapida("Perro caliente", "Perro suizo", "Salchicha suiza con queso derretido encima.", 2, "20 minutos", "Cubre el pan con el queso y tapa la sartén un momento: así se derrite sin necesidad de horno.");
        r.agregarIngrediente("Pan de perro", 2, "unidad");
        r.agregarIngrediente("Salchicha suiza", 2, "unidad");
        r.agregarIngrediente("Queso mozzarella rallado", 100, "g");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarIngrediente("Papa ripio", 0.5, "taza");
        r.agregarPaso("Dora las salchichas suizas en una sartén 5 minutos, dándoles vuelta.");
        r.agregarPaso("Abre los panes y colócalos en la sartén o en una bandeja con la salchicha adentro.");
        r.agregarPaso("Cubre con el queso rallado y tapa 3 minutos, o gratina en el horno a 200 °C, hasta que se derrita.");
        r.agregarPaso("Agrega las salsas y el ripio de papa.");
        recetas.add(r);

        r = new RecetaComidaRapida("Perro caliente", "Perro con todo", "Cargado con queso rallado, piña, cebolla, ripio y salsas.", 2, "20 minutos", "Pica la piña y la cebolla muy pequeñas para que se queden dentro del pan.");
        r.agregarIngrediente("Pan de perro", 2, "unidad");
        r.agregarIngrediente("Salchicha", 2, "unidad");
        r.agregarIngrediente("Queso rallado", 4, "cucharada");
        r.agregarIngrediente("Piña picada", 4, "cucharada");
        r.agregarIngrediente("Papa ripio", 1, "taza");
        r.agregarIngrediente("Cebolla picada", 2, "cucharada");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarIngrediente("Salsa rosada", 2, "cucharada");
        r.agregarPaso("Cocina las salchichas 5 minutos en agua caliente o en sartén.");
        r.agregarPaso("Abre el pan y pon la salchicha adentro.");
        r.agregarPaso("Agrega primero las salsas y luego la cebolla y la piña picadas.");
        r.agregarPaso("Cubre con el queso rallado y el ripio de papa.");
        recetas.add(r);

        r = new RecetaComidaRapida("Perro caliente", "Perro con tocineta", "Salchicha envuelta en tocineta dorada con queso.", 2, "25 minutos", "Cierra la tocineta con un palillo mientras se dora y retíralo antes de servir.");
        r.agregarIngrediente("Pan de perro", 2, "unidad");
        r.agregarIngrediente("Salchicha", 2, "unidad");
        r.agregarIngrediente("Tocineta", 4, "lonja");
        r.agregarIngrediente("Queso rallado", 4, "cucharada");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarPaso("Envuelve cada salchicha con 2 lonjas de tocineta, sujetándola con un palillo.");
        r.agregarPaso("Dóralas en una sartén a fuego medio 8 minutos, girándolas, hasta que la tocineta esté crocante.");
        r.agregarPaso("Calienta los panes y coloca adentro las salchichas.");
        r.agregarPaso("Agrega el queso rallado y las salsas.");
        recetas.add(r);

        r = new RecetaComidaRapida("Hamburguesa", "Hamburguesa sencilla", "Carne casera a la plancha con lechuga, tomate y salsas.", 2, "25 minutos", "No amases demasiado la carne y no la aplastes mientras se cocina: así queda jugosa.");
        r.agregarIngrediente("Carne molida de res", 300, "g");
        r.agregarIngrediente("Pan de hamburguesa", 2, "unidad");
        r.agregarIngrediente("Lechuga", 2, "hoja");
        r.agregarIngrediente("Tomate", 1, "unidad");
        r.agregarIngrediente("Cebolla", 0.5, "unidad");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.25, "cucharadita");
        r.agregarIngrediente("Aceite", 1, "cucharada");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarPaso("Mezcla la carne con la sal y la pimienta y forma 2 discos de unos 2 cm de grosor, un poco más anchos que el pan.");
        r.agregarPaso("Calienta una plancha o sartén con el aceite y cocina cada disco 4 minutos por lado.");
        r.agregarPaso("Tuesta los panes cortados por la mitad 1 minuto en la plancha.");
        r.agregarPaso("Corta el tomate y la cebolla en rodajas.");
        r.agregarPaso("Arma: mayonesa, lechuga, carne, tomate, cebolla y salsa de tomate.");
        recetas.add(r);

        r = new RecetaComidaRapida("Hamburguesa", "Hamburguesa con queso", "La sencilla, con queso cheddar derretido sobre la carne.", 2, "25 minutos", "Pon el queso sobre la carne en el último minuto y tapa la sartén para que se derrita.");
        r.agregarIngrediente("Carne molida de res", 300, "g");
        r.agregarIngrediente("Pan de hamburguesa", 2, "unidad");
        r.agregarIngrediente("Queso cheddar", 2, "lonja");
        r.agregarIngrediente("Lechuga", 2, "hoja");
        r.agregarIngrediente("Tomate", 1, "unidad");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.25, "cucharadita");
        r.agregarIngrediente("Aceite", 1, "cucharada");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarPaso("Mezcla la carne con sal y pimienta y forma 2 discos de unos 2 cm de grosor.");
        r.agregarPaso("Cocina los discos en la sartén caliente con aceite 4 minutos por lado.");
        r.agregarPaso("En el último minuto pon una lonja de queso sobre cada carne y tapa para que se derrita.");
        r.agregarPaso("Tuesta los panes y arma con mayonesa, lechuga, carne con queso, tomate y salsa de tomate.");
        recetas.add(r);

        r = new RecetaComidaRapida("Hamburguesa", "Hamburguesa de pollo", "Pechuga apanada y crocante dentro del pan.", 2, "35 minutos", "Aplana la pechuga con un mazo para que tenga el mismo grosor y se cocine pareja.");
        r.agregarIngrediente("Pechuga de pollo", 300, "g");
        r.agregarIngrediente("Huevo", 1, "unidad");
        r.agregarIngrediente("Pan rallado", 1, "taza");
        r.agregarIngrediente("Harina de trigo", 4, "cucharada");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Ajo en polvo", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite para freír", 300, "ml");
        r.agregarIngrediente("Pan de hamburguesa", 2, "unidad");
        r.agregarIngrediente("Lechuga", 2, "hoja");
        r.agregarIngrediente("Mayonesa", 3, "cucharada");
        r.agregarPaso("Corta la pechuga en 2 filetes, aplánalos y sazónalos con sal y ajo en polvo.");
        r.agregarPaso("Pásalos por harina, luego por huevo batido y por último por el pan rallado.");
        r.agregarPaso("Fríelos en aceite caliente 4 minutos por lado hasta que estén dorados y bien cocidos. Escúrrelos.");
        r.agregarPaso("Tuesta los panes y arma con mayonesa, lechuga y el pollo.");
        recetas.add(r);

        r = new RecetaComidaRapida("Hamburguesa", "Hamburguesa BBQ con tocineta", "Con salsa BBQ, tocineta, queso y aros de cebolla.", 2, "30 minutos", "Pincela la salsa BBQ sobre la carne al final: si se cocina mucho se quema por el azúcar.");
        r.agregarIngrediente("Carne molida de res", 300, "g");
        r.agregarIngrediente("Pan de hamburguesa", 2, "unidad");
        r.agregarIngrediente("Tocineta", 4, "lonja");
        r.agregarIngrediente("Queso cheddar", 2, "lonja");
        r.agregarIngrediente("Salsa BBQ", 4, "cucharada");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.25, "cucharadita");
        r.agregarIngrediente("Aceite", 1, "cucharada");
        r.agregarPaso("Fríe la tocineta hasta que esté crocante y resérvala.");
        r.agregarPaso("Forma 2 discos con la carne, sal y pimienta y cocínalos 4 minutos por lado.");
        r.agregarPaso("Pincela la salsa BBQ sobre las carnes y pon el queso encima para que se derrita.");
        r.agregarPaso("Corta la cebolla en aros y dóralos 2 minutos en la misma sartén.");
        r.agregarPaso("Tuesta los panes y arma: carne con queso, tocineta, aros de cebolla y más salsa BBQ.");
        recetas.add(r);

        r = new RecetaComidaRapida("Pizza", "Pizza margarita", "La pizza italiana más sencilla: tomate, mozzarella y albahaca.", 4, "1 hora y 30 minutos", "Hornea la pizza en la parte baja del horno y bien caliente: así el fondo queda crocante.");
        r.agregarIngrediente("Harina de trigo", 300, "g");
        r.agregarIngrediente("Levadura seca", 2, "cucharadita");
        r.agregarIngrediente("Agua tibia", 180, "ml");
        r.agregarIngrediente("Aceite de oliva", 2, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Azúcar", 1, "cucharadita");
        r.agregarIngrediente("Salsa de tomate", 6, "cucharada");
        r.agregarIngrediente("Queso mozzarella", 250, "g");
        r.agregarIngrediente("Tomate", 2, "unidad");
        r.agregarIngrediente("Albahaca", 6, "hoja");
        r.agregarPaso("Mezcla la harina, la sal, el azúcar y la levadura. Agrega el agua tibia y el aceite y amasa 10 minutos hasta que quede suave.");
        r.agregarPaso("Tapa la masa y déjala reposar 1 hora en un lugar tibio, hasta que casi duplique su tamaño.");
        r.agregarPaso("Precalienta el horno a 220 °C. Estira la masa sobre una bandeja con un poco de harina.");
        r.agregarPaso("Unta la salsa de tomate y reparte el queso rallado.");
        r.agregarPaso("Agrega el tomate en rodajas y hornea de 12 a 15 minutos, hasta que el queso se dore.");
        r.agregarPaso("Al salir del horno, decora con las hojas de albahaca.");
        recetas.add(r);

        r = new RecetaComidaRapida("Pizza", "Pizza hawaiana", "Jamón y piña sobre mozzarella.", 4, "1 hora y 30 minutos", "Escurre bien la piña: si queda con jugo, la masa se humedece.");
        r.agregarIngrediente("Harina de trigo", 300, "g");
        r.agregarIngrediente("Levadura seca", 2, "cucharadita");
        r.agregarIngrediente("Agua tibia", 180, "ml");
        r.agregarIngrediente("Aceite de oliva", 2, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Azúcar", 1, "cucharadita");
        r.agregarIngrediente("Salsa de tomate", 6, "cucharada");
        r.agregarIngrediente("Queso mozzarella", 250, "g");
        r.agregarIngrediente("Jamón", 150, "g");
        r.agregarIngrediente("Piña en trozos", 150, "g");
        r.agregarPaso("Mezcla la harina, la sal, el azúcar y la levadura. Agrega el agua tibia y el aceite y amasa 10 minutos hasta que quede suave.");
        r.agregarPaso("Tapa la masa y déjala reposar 1 hora en un lugar tibio, hasta que casi duplique su tamaño.");
        r.agregarPaso("Precalienta el horno a 220 °C. Estira la masa sobre una bandeja con un poco de harina.");
        r.agregarPaso("Unta la salsa de tomate y reparte el queso rallado.");
        r.agregarPaso("Reparte el jamón picado y la piña bien escurrida.");
        r.agregarPaso("Hornea de 12 a 15 minutos, hasta que el queso se dore.");
        recetas.add(r);

        r = new RecetaComidaRapida("Pizza", "Pizza de pepperoni", "Rodajas de pepperoni sobre una capa generosa de queso.", 4, "1 hora y 30 minutos", "Pon un poco de queso encima del pepperoni: así no se reseca en el horno.");
        r.agregarIngrediente("Harina de trigo", 300, "g");
        r.agregarIngrediente("Levadura seca", 2, "cucharadita");
        r.agregarIngrediente("Agua tibia", 180, "ml");
        r.agregarIngrediente("Aceite de oliva", 2, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Azúcar", 1, "cucharadita");
        r.agregarIngrediente("Salsa de tomate", 6, "cucharada");
        r.agregarIngrediente("Queso mozzarella", 250, "g");
        r.agregarIngrediente("Pepperoni", 100, "g");
        r.agregarPaso("Mezcla la harina, la sal, el azúcar y la levadura. Agrega el agua tibia y el aceite y amasa 10 minutos hasta que quede suave.");
        r.agregarPaso("Tapa la masa y déjala reposar 1 hora en un lugar tibio, hasta que casi duplique su tamaño.");
        r.agregarPaso("Precalienta el horno a 220 °C. Estira la masa sobre una bandeja con un poco de harina.");
        r.agregarPaso("Unta la salsa de tomate y reparte el queso rallado.");
        r.agregarPaso("Distribuye las rodajas de pepperoni por toda la pizza.");
        r.agregarPaso("Hornea de 12 a 15 minutos, hasta que el queso se dore y el pepperoni quede crocante en los bordes.");
        recetas.add(r);

        r = new RecetaComidaRapida("Empanadas", "Empanada de carne", "Masa de maíz rellena de carne molida con papa.", 4, "1 hora", "Deja enfriar el relleno antes de armar: si está caliente, la masa se rompe.");
        r.agregarIngrediente("Harina de maíz precocida", 250, "g");
        r.agregarIngrediente("Agua tibia", 320, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Carne molida de res", 250, "g");
        r.agregarIngrediente("Papa", 2, "unidad");
        r.agregarIngrediente("Cebolla larga", 2, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Comino", 0.5, "cucharadita");
        r.agregarPaso("Cocina las papas en agua con sal, pélalas y pícalas en cubos pequeños.");
        r.agregarPaso("Sofríe la cebolla larga y el ajo picados, agrega la carne, el comino y sal, y cocina 10 minutos. Mezcla con la papa y deja enfriar.");
        r.agregarPaso("Mezcla la harina con la sal y el agua tibia y amasa 3 minutos hasta tener una masa suave que no se pegue. Déjala reposar 10 minutos tapada.");
        r.agregarPaso("Forma 8 bolitas de masa. Aplánalas con las manos o entre dos plásticos hasta formar discos.");
        r.agregarPaso("Pon una cucharada de relleno en el centro, dobla el disco por la mitad y sella bien los bordes.");
        r.agregarPaso("Fríelas en aceite caliente (170 a 180 °C) 4 minutos por lado, hasta que estén doradas. Escúrrelas sobre papel absorbente.");
        recetas.add(r);

        r = new RecetaComidaRapida("Empanadas", "Empanada de pollo", "Relleno de pollo desmechado con papa y cebolla.", 4, "1 hora", "Cocina el pollo en agua con cebolla y sal: el caldo sirve para otra preparación.");
        r.agregarIngrediente("Harina de maíz precocida", 250, "g");
        r.agregarIngrediente("Agua tibia", 320, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Pechuga de pollo", 250, "g");
        r.agregarIngrediente("Papa", 2, "unidad");
        r.agregarIngrediente("Cebolla larga", 2, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Comino", 0.5, "cucharadita");
        r.agregarPaso("Cuece la pechuga en agua con sal 20 minutos, déjala enfriar y desmécala. Cuece también las papas y pícalas en cubos pequeños.");
        r.agregarPaso("Sofríe la cebolla larga y el ajo, agrega el pollo, la papa, el comino y sal, y cocina 5 minutos. Deja enfriar.");
        r.agregarPaso("Mezcla la harina con la sal y el agua tibia y amasa 3 minutos hasta tener una masa suave que no se pegue. Déjala reposar 10 minutos tapada.");
        r.agregarPaso("Forma 8 bolitas de masa. Aplánalas con las manos o entre dos plásticos hasta formar discos.");
        r.agregarPaso("Pon una cucharada de relleno en el centro, dobla el disco por la mitad y sella bien los bordes.");
        r.agregarPaso("Fríelas en aceite caliente (170 a 180 °C) 4 minutos por lado, hasta que estén doradas. Escúrrelas sobre papel absorbente.");
        recetas.add(r);

        r = new RecetaComidaRapida("Empanadas", "Empanada de queso", "Rellena de queso que se derrite al freír.", 4, "40 minutos", "Sella muy bien los bordes para que el queso no se salga al freír.");
        r.agregarIngrediente("Harina de maíz precocida", 250, "g");
        r.agregarIngrediente("Agua tibia", 320, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Queso mozzarella", 250, "g");
        r.agregarPaso("Corta el queso en cubos o rállalo.");
        r.agregarPaso("Mezcla la harina con la sal y el agua tibia y amasa 3 minutos hasta tener una masa suave que no se pegue. Déjala reposar 10 minutos tapada.");
        r.agregarPaso("Forma 8 bolitas de masa. Aplánalas con las manos o entre dos plásticos hasta formar discos.");
        r.agregarPaso("Pon una cucharada de relleno en el centro, dobla el disco por la mitad y sella bien los bordes.");
        r.agregarPaso("Fríelas en aceite caliente (170 a 180 °C) 4 minutos por lado, hasta que estén doradas. Escúrrelas sobre papel absorbente.");
        recetas.add(r);

        r = new RecetaComidaRapida("Tacos y burritos", "Tacos de carne", "Tortillas de maíz con carne sazonada, cebolla y cilantro.", 3, "30 minutos", "Calienta las tortillas en seco en una sartén 20 segundos por lado para que no se rompan al doblar.");
        r.agregarIngrediente("Tortilla de maíz", 6, "unidad");
        r.agregarIngrediente("Carne de res en tiras", 300, "g");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Cilantro", 0.25, "taza");
        r.agregarIngrediente("Limón", 1, "unidad");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Pimentón en polvo", 1, "cucharadita");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Salsa picante", 0, "al gusto");
        r.agregarPaso("Mezcla la carne con comino, pimentón, sal y el jugo de medio limón. Reposa 10 minutos.");
        r.agregarPaso("Saltea la carne en una sartén con aceite a fuego alto 5 minutos.");
        r.agregarPaso("Pica la cebolla y el cilantro muy pequeños.");
        r.agregarPaso("Calienta las tortillas y rellénalas con carne, cebolla y cilantro.");
        r.agregarPaso("Sirve con limón y salsa picante al gusto.");
        recetas.add(r);

        r = new RecetaComidaRapida("Tacos y burritos", "Tacos de pollo", "Pollo desmenuzado con especias, en tortilla de maíz.", 3, "35 minutos", "Desmecha el pollo cuando aún esté tibio: es mucho más fácil.");
        r.agregarIngrediente("Tortilla de maíz", 6, "unidad");
        r.agregarIngrediente("Pechuga de pollo", 300, "g");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Pimentón en polvo", 1, "cucharadita");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Limón", 1, "unidad");
        r.agregarIngrediente("Lechuga", 3, "hoja");
        r.agregarPaso("Cuece la pechuga en agua con sal 20 minutos y desmécala.");
        r.agregarPaso("Sofríe la cebolla y el ajo picados con el aceite 3 minutos. Agrega el pollo, el comino y el pimentón y cocina 5 minutos más.");
        r.agregarPaso("Calienta las tortillas y rellénalas con el pollo y la lechuga en tiras.");
        r.agregarPaso("Sirve con limón.");
        recetas.add(r);

        r = new RecetaComidaRapida("Tacos y burritos", "Burrito de pollo", "Tortilla de harina rellena de pollo, arroz, frijoles y queso.", 2, "40 minutos", "No llenes demasiado: deja unos 3 cm libres en los lados para poder doblar sin que se rompa.");
        r.agregarIngrediente("Tortilla de harina", 4, "unidad");
        r.agregarIngrediente("Pechuga de pollo", 300, "g");
        r.agregarIngrediente("Arroz cocido", 1, "taza");
        r.agregarIngrediente("Frijoles cocidos", 1, "taza");
        r.agregarIngrediente("Queso rallado", 100, "g");
        r.agregarIngrediente("Pimentón", 1, "unidad");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarPaso("Corta la pechuga en tiras y sazónala con comino y sal. Saltéala con el pimentón en tiras 8 minutos en una sartén con aceite.");
        r.agregarPaso("Calienta las tortillas 20 segundos por lado.");
        r.agregarPaso("Rellena cada una con arroz, frijoles, pollo con pimentón y queso.");
        r.agregarPaso("Dobla los lados hacia adentro y enrolla bien apretado.");
        r.agregarPaso("Dóralo 2 minutos por lado en una sartén seca para sellarlo.");
        recetas.add(r);

        r = new RecetaComidaRapida("Tacos y burritos", "Quesadilla de queso", "Tortilla de harina doblada con queso derretido.", 2, "15 minutos", "Cocina a fuego medio-bajo: así el queso se derrite antes de que la tortilla se queme.");
        r.agregarIngrediente("Tortilla de harina", 4, "unidad");
        r.agregarIngrediente("Queso mozzarella rallado", 250, "g");
        r.agregarIngrediente("Mantequilla", 1, "cucharada");
        r.agregarIngrediente("Pico de gallo", 4, "cucharada");
        r.agregarPaso("Reparte el queso sobre la mitad de cada tortilla y dóblala.");
        r.agregarPaso("Derrite un poco de mantequilla en una sartén a fuego medio-bajo.");
        r.agregarPaso("Dora la quesadilla 2 minutos por lado hasta que el queso esté derretido.");
        r.agregarPaso("Córtala en triángulos y sirve con el pico de gallo.");
        recetas.add(r);

        r = new RecetaComidaRapida("Sándwich", "Sándwich de jamón y queso", "Tostado y calientito, el más práctico.", 2, "10 minutos", "Unta mantequilla por fuera del pan: queda dorado y crujiente.");
        r.agregarIngrediente("Pan de molde", 4, "rebanada");
        r.agregarIngrediente("Jamón", 4, "lonja");
        r.agregarIngrediente("Queso", 4, "lonja");
        r.agregarIngrediente("Mantequilla", 2, "cucharada");
        r.agregarIngrediente("Mayonesa", 2, "cucharada");
        r.agregarPaso("Unta mayonesa por dentro de las rebanadas.");
        r.agregarPaso("Arma 2 sándwiches con 2 lonjas de jamón y 2 de queso cada uno.");
        r.agregarPaso("Unta mantequilla por fuera.");
        r.agregarPaso("Dóralos en una sartén a fuego medio 2 minutos por lado, hasta que el queso se derrita.");
        recetas.add(r);

        r = new RecetaComidaRapida("Sándwich", "Sándwich de pollo", "Pollo desmechado con mayonesa, lechuga y tomate.", 2, "20 minutos", "Mezcla el pollo con la mayonesa cuando esté frío para que no se vuelva aguado.");
        r.agregarIngrediente("Pan de molde", 4, "rebanada");
        r.agregarIngrediente("Pechuga de pollo cocida", 200, "g");
        r.agregarIngrediente("Mayonesa", 4, "cucharada");
        r.agregarIngrediente("Lechuga", 2, "hoja");
        r.agregarIngrediente("Tomate", 1, "unidad");
        r.agregarIngrediente("Sal", 0.25, "cucharadita");
        r.agregarPaso("Desmecha la pechuga cocida y mézclala con la mayonesa y la sal.");
        r.agregarPaso("Corta el tomate en rodajas finas.");
        r.agregarPaso("Pon el pollo sobre una rebanada, agrega lechuga y tomate y tapa con la otra rebanada.");
        r.agregarPaso("Córtalo por la mitad y sirve.");
        recetas.add(r);

        r = new RecetaComidaRapida("Sándwich", "Club sándwich", "Tres pisos de pan con pollo, jamón, tocineta y huevo.", 2, "30 minutos", "Tuesta el pan antes de armar: así soporta tantos ingredientes sin ablandarse.");
        r.agregarIngrediente("Pan de molde", 6, "rebanada");
        r.agregarIngrediente("Pechuga de pollo", 150, "g");
        r.agregarIngrediente("Jamón", 2, "lonja");
        r.agregarIngrediente("Tocineta", 4, "lonja");
        r.agregarIngrediente("Huevo", 2, "unidad");
        r.agregarIngrediente("Tomate", 1, "unidad");
        r.agregarIngrediente("Lechuga", 2, "hoja");
        r.agregarIngrediente("Mayonesa", 3, "cucharada");
        r.agregarIngrediente("Sal", 0.25, "cucharadita");
        r.agregarPaso("Cocina la pechuga a la plancha con sal 4 minutos por lado y córtala en tiras.");
        r.agregarPaso("Fríe la tocineta y los huevos.");
        r.agregarPaso("Tuesta las rebanadas de pan.");
        r.agregarPaso("Arma: pan, mayonesa, pollo y lechuga; otro pan, jamón, tocineta y tomate; tapa con el tercer pan y el huevo.");
        r.agregarPaso("Sujeta con palillos y corta en triángulos.");
        recetas.add(r);

        r = new RecetaComidaRapida("Alitas y pollo", "Alitas BBQ", "Alitas al horno bañadas en salsa BBQ.", 3, "1 hora", "Seca las alitas con papel antes de sazonar: así la piel queda crocante.");
        r.agregarIngrediente("Alitas de pollo", 800, "g");
        r.agregarIngrediente("Salsa BBQ", 6, "cucharada");
        r.agregarIngrediente("Ajo en polvo", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite", 1, "cucharada");
        r.agregarPaso("Seca las alitas y mézclalas con sal, pimienta, ajo en polvo y el aceite.");
        r.agregarPaso("Hornéalas a 220 °C durante 35 minutos, dándoles vuelta a la mitad del tiempo.");
        r.agregarPaso("Báñalas con la salsa BBQ y hornea 10 minutos más.");
        r.agregarPaso("Sirve calientes con más salsa.");
        recetas.add(r);

        r = new RecetaComidaRapida("Alitas y pollo", "Alitas picantes", "Alitas con salsa picante y mantequilla.", 3, "1 hora", "Baña las alitas con la salsa justo al sacarlas del horno, para que se peguen bien.");
        r.agregarIngrediente("Alitas de pollo", 800, "g");
        r.agregarIngrediente("Salsa picante", 4, "cucharada");
        r.agregarIngrediente("Mantequilla", 3, "cucharada");
        r.agregarIngrediente("Vinagre", 1, "cucharada");
        r.agregarIngrediente("Ajo en polvo", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarPaso("Seca las alitas y sazónalas con sal y ajo en polvo.");
        r.agregarPaso("Hornéalas a 220 °C durante 40 minutos, dándoles vuelta a la mitad.");
        r.agregarPaso("Derrite la mantequilla y mézclala con la salsa picante y el vinagre.");
        r.agregarPaso("Pon las alitas en un recipiente, báñalas con la salsa y mezcla bien.");
        recetas.add(r);

        r = new RecetaComidaRapida("Alitas y pollo", "Nuggets de pollo", "Bocados de pechuga apanados y fritos.", 3, "35 minutos", "Pasa los nuggets por el pan rallado presionando para que se pegue y no se despegue al freír.");
        r.agregarIngrediente("Pechuga de pollo", 400, "g");
        r.agregarIngrediente("Huevo", 2, "unidad");
        r.agregarIngrediente("Pan rallado", 1, "taza");
        r.agregarIngrediente("Harina de trigo", 0.5, "taza");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Ajo en polvo", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarPaso("Corta la pechuga en cubos y sazónala con sal y ajo en polvo.");
        r.agregarPaso("Pasa cada trozo por harina, luego por huevo batido y por el pan rallado.");
        r.agregarPaso("Fríelos en aceite caliente 4 minutos, hasta que estén dorados.");
        r.agregarPaso("Escúrrelos sobre papel absorbente y sírvelos con tus salsas.");
        recetas.add(r);

        r = new RecetaComidaRapida("Patacón y mazorcada", "Patacón con pollo y queso", "Plátano verde frito y aplastado, relleno de pollo y queso.", 2, "35 minutos", "Fríe el plátano dos veces: la primera para cocinarlo y la segunda para dejarlo crocante.");
        r.agregarIngrediente("Plátano verde", 2, "unidad");
        r.agregarIngrediente("Pechuga de pollo", 200, "g");
        r.agregarIngrediente("Queso mozzarella rallado", 100, "g");
        r.agregarIngrediente("Aceite para freír", 400, "ml");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Salsa de ajo", 3, "cucharada");
        r.agregarPaso("Pela los plátanos y córtalos en rodajas gruesas.");
        r.agregarPaso("Fríe las rodajas 3 minutos a fuego medio, sácalas y aplástalas con un plato o una tabla.");
        r.agregarPaso("Vuelve a freírlas hasta que estén doradas y crocantes. Échales sal.");
        r.agregarPaso("Cuece y desmecha la pechuga, saltéala con un poco de sal.");
        r.agregarPaso("Arma sobre el patacón el pollo, el queso y la salsa de ajo.");
        recetas.add(r);

        r = new RecetaComidaRapida("Patacón y mazorcada", "Mazorcada", "Maíz tierno gratinado con pollo, chorizo, tocineta y queso.", 2, "40 minutos", "Cocina el maíz con mantequilla a fuego medio para que se dore sin quemarse.");
        r.agregarIngrediente("Maíz tierno desgranado", 3, "taza");
        r.agregarIngrediente("Pechuga de pollo", 150, "g");
        r.agregarIngrediente("Chorizo", 1, "unidad");
        r.agregarIngrediente("Tocineta", 2, "lonja");
        r.agregarIngrediente("Queso mozzarella", 100, "g");
        r.agregarIngrediente("Mantequilla", 1, "cucharada");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Salsa de tomate", 2, "cucharada");
        r.agregarPaso("Corta el pollo, el chorizo y la tocineta en trozos pequeños y dóralos en una sartén 8 minutos.");
        r.agregarPaso("Aparte, saltea el maíz con la mantequilla y sal 5 minutos.");
        r.agregarPaso("Pon el maíz en un recipiente, agrega el pollo, el chorizo y la tocineta y cubre con el queso.");
        r.agregarPaso("Gratina en el horno a 200 °C durante 5 minutos y sirve con salsa de tomate.");
        recetas.add(r);
    }

    private void cargarPostres() {
        Receta r;
        r = new RecetaPostre("Helados", "Helado de vainilla", "Helado cremoso sin máquina, solo con 3 ingredientes.", 6, "20 minutos + 6 horas de congelación", "La crema debe estar muy fría para que monte bien; mete también el recipiente 15 minutos al congelador.");
        r.agregarIngrediente("Crema de leche para batir", 400, "ml");
        r.agregarIngrediente("Leche condensada", 300, "g");
        r.agregarIngrediente("Esencia de vainilla", 2, "cucharadita");
        r.agregarPaso("Pon la crema de leche muy fría en un recipiente frío y bátela hasta que forme picos suaves.");
        r.agregarPaso("Incorpora la esencia de vainilla.");
        r.agregarPaso("Agrega la leche condensada y mezcla con movimientos envolventes, sin batir fuerte, para que no se baje.");
        r.agregarPaso("Pasa la mezcla a un recipiente con tapa, tapa y congela mínimo 6 horas.");
        r.agregarPaso("Saca el helado 5 minutos antes de servir para que sea más fácil de servir.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Helado de chocolate", "Helado cremoso con cocoa y trocitos de chocolate.", 6, "20 minutos + 6 horas de congelación", "Tamiza la cocoa para que no queden grumos en el helado.");
        r.agregarIngrediente("Crema de leche para batir", 400, "ml");
        r.agregarIngrediente("Leche condensada", 300, "g");
        r.agregarIngrediente("Cocoa en polvo", 4, "cucharada");
        r.agregarIngrediente("Chips de chocolate", 50, "g");
        r.agregarPaso("Mezcla la leche condensada con la cocoa tamizada hasta que no queden grumos.");
        r.agregarPaso("Pon la crema de leche muy fría en un recipiente frío y bátela hasta que forme picos suaves.");
        r.agregarPaso("Incorpora la mezcla de chocolate a la crema batida con movimientos envolventes y agrega los chips.");
        r.agregarPaso("Pasa la mezcla a un recipiente con tapa, tapa y congela mínimo 6 horas.");
        r.agregarPaso("Saca el helado 5 minutos antes de servir para que sea más fácil de servir.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Helado de fresa", "Helado con pulpa de fresa natural.", 6, "25 minutos + 6 horas de congelación", "Usa fresas bien maduras: tienen más sabor y color.");
        r.agregarIngrediente("Crema de leche para batir", 400, "ml");
        r.agregarIngrediente("Leche condensada", 300, "g");
        r.agregarIngrediente("Fresas", 300, "g");
        r.agregarPaso("Licúa las fresas hasta tener un puré y mézclalo con la leche condensada.");
        r.agregarPaso("Pon la crema de leche muy fría en un recipiente frío y bátela hasta que forme picos suaves.");
        r.agregarPaso("Incorpora el puré de fresa a la crema batida con movimientos envolventes.");
        r.agregarPaso("Pasa la mezcla a un recipiente con tapa, tapa y congela mínimo 6 horas.");
        r.agregarPaso("Saca el helado 5 minutos antes de servir para que sea más fácil de servir.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Helado de mango", "Helado tropical con pulpa de mango maduro.", 6, "25 minutos + 6 horas de congelación", "Un mango bien maduro y dulce hace que no tengas que agregar más azúcar.");
        r.agregarIngrediente("Crema de leche para batir", 400, "ml");
        r.agregarIngrediente("Leche condensada", 300, "g");
        r.agregarIngrediente("Mango maduro", 2, "unidad");
        r.agregarPaso("Pela los mangos y licúa la pulpa hasta tener un puré. Mézclalo con la leche condensada.");
        r.agregarPaso("Pon la crema de leche muy fría en un recipiente frío y bátela hasta que forme picos suaves.");
        r.agregarPaso("Incorpora el puré de mango a la crema batida con movimientos envolventes.");
        r.agregarPaso("Pasa la mezcla a un recipiente con tapa, tapa y congela mínimo 6 horas.");
        r.agregarPaso("Saca el helado 5 minutos antes de servir para que sea más fácil de servir.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Helado de galleta", "Helado de vainilla con trozos de galleta de chocolate.", 6, "25 minutos + 6 horas de congelación", "Tritura las galletas en trozos medianos: si son polvo, el helado queda gris.");
        r.agregarIngrediente("Crema de leche para batir", 400, "ml");
        r.agregarIngrediente("Leche condensada", 300, "g");
        r.agregarIngrediente("Esencia de vainilla", 2, "cucharadita");
        r.agregarIngrediente("Galleta de chocolate con crema", 10, "unidad");
        r.agregarPaso("Rompe las galletas en trozos medianos.");
        r.agregarPaso("Pon la crema de leche muy fría en un recipiente frío y bátela hasta que forme picos suaves.");
        r.agregarPaso("Incorpora la esencia de vainilla.");
        r.agregarPaso("Agrega la leche condensada y mezcla con movimientos envolventes, sin batir fuerte, para que no se baje.");
        r.agregarPaso("Agrega la mitad de las galletas y mezcla suavemente.");
        r.agregarPaso("Pasa a un recipiente, esparce el resto de galletas encima y congela mínimo 6 horas.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Paletas de fruta", "Paletas naturales de fruta, refrescantes y económicas.", 6, "10 minutos + 5 horas de congelación", "Para que el palito no se mueva, pon la paleta 1 hora en el congelador antes de clavarlo.");
        r.agregarIngrediente("Fruta (fresa, mango o maracuyá)", 400, "g");
        r.agregarIngrediente("Agua", 200, "ml");
        r.agregarIngrediente("Azúcar", 4, "cucharada");
        r.agregarIngrediente("Jugo de limón", 1, "cucharada");
        r.agregarPaso("Licúa la fruta con el agua, el azúcar y el limón.");
        r.agregarPaso("Cuela si la fruta tiene semillas.");
        r.agregarPaso("Reparte en los moldes, déjalos 1 hora en el congelador y clava los palitos.");
        r.agregarPaso("Congela 4 horas más. Para sacarlas, pasa el molde unos segundos por agua tibia.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Sorbete de limón", "Granizado de limón fresco y ligero, sin lácteos.", 6, "15 minutos + 4 horas de congelación", "Raspa con un tenedor cada 40 minutos durante las primeras 3 horas para lograr la textura de sorbete.");
        r.agregarIngrediente("Jugo de limón", 200, "ml");
        r.agregarIngrediente("Azúcar", 150, "g");
        r.agregarIngrediente("Agua", 400, "ml");
        r.agregarPaso("Calienta el agua con el azúcar hasta que se disuelva y deja enfriar.");
        r.agregarPaso("Mezcla con el jugo de limón.");
        r.agregarPaso("Pasa a un recipiente y congela.");
        r.agregarPaso("Cada 40 minutos, raspa con un tenedor para romper los cristales. Repite 3 o 4 veces y sirve.");
        recetas.add(r);

        r = new RecetaPostre("Helados", "Copa de helado con banano", "Banana split con tres sabores, chantilly y maní.", 2, "10 minutos", "Arma la copa justo antes de servir: el helado se derrite rápido.");
        r.agregarIngrediente("Helado de vainilla", 4, "bola");
        r.agregarIngrediente("Helado de chocolate", 2, "bola");
        r.agregarIngrediente("Banano", 2, "unidad");
        r.agregarIngrediente("Salsa de chocolate", 4, "cucharada");
        r.agregarIngrediente("Crema chantilly", 4, "cucharada");
        r.agregarIngrediente("Maní triturado", 2, "cucharada");
        r.agregarIngrediente("Cereza", 2, "unidad");
        r.agregarPaso("Pela los bananos y córtalos por la mitad a lo largo.");
        r.agregarPaso("Colócalos a los lados de cada copa.");
        r.agregarPaso("Pon en el centro las bolas de helado.");
        r.agregarPaso("Cubre con la salsa de chocolate, la crema chantilly y el maní, y termina con una cereza.");
        recetas.add(r);

        r = new RecetaPostre("Tortas y cheesecake", "Torta de chocolate", "Torta húmeda de chocolate, fácil y con ingredientes básicos.", 8, "1 hora", "No abras el horno durante los primeros 25 minutos: la torta se puede bajar.");
        r.agregarIngrediente("Harina de trigo", 250, "g");
        r.agregarIngrediente("Azúcar", 200, "g");
        r.agregarIngrediente("Cocoa en polvo", 60, "g");
        r.agregarIngrediente("Polvo de hornear", 2, "cucharadita");
        r.agregarIngrediente("Huevo", 3, "unidad");
        r.agregarIngrediente("Leche", 240, "ml");
        r.agregarIngrediente("Aceite", 120, "ml");
        r.agregarIngrediente("Esencia de vainilla", 2, "cucharadita");
        r.agregarIngrediente("Sal", 1, "pizca");
        r.agregarPaso("Precalienta el horno a 180 °C y engrasa un molde de 22 cm.");
        r.agregarPaso("Mezcla en un recipiente la harina, el azúcar, la cocoa, el polvo de hornear y la sal.");
        r.agregarPaso("En otro recipiente bate los huevos con la leche, el aceite y la vainilla.");
        r.agregarPaso("Une las dos mezclas y bate hasta que no queden grumos.");
        r.agregarPaso("Vierte en el molde y hornea 35 minutos. Para saber si está lista, clava un palillo: debe salir limpio.");
        r.agregarPaso("Deja enfriar 10 minutos antes de desmoldar.");
        recetas.add(r);

        r = new RecetaPostre("Tortas y cheesecake", "Ponqué de vainilla", "Ponqué suave y esponjoso, ideal para cumpleaños.", 8, "1 hora", "Usa mantequilla y huevos a temperatura ambiente: la mezcla queda más lisa.");
        r.agregarIngrediente("Harina de trigo", 250, "g");
        r.agregarIngrediente("Azúcar", 200, "g");
        r.agregarIngrediente("Mantequilla", 150, "g");
        r.agregarIngrediente("Huevo", 3, "unidad");
        r.agregarIngrediente("Leche", 120, "ml");
        r.agregarIngrediente("Polvo de hornear", 2, "cucharadita");
        r.agregarIngrediente("Esencia de vainilla", 2, "cucharadita");
        r.agregarIngrediente("Sal", 1, "pizca");
        r.agregarPaso("Precalienta el horno a 180 °C y engrasa un molde.");
        r.agregarPaso("Bate la mantequilla con el azúcar hasta que quede cremosa y clara.");
        r.agregarPaso("Agrega los huevos de a uno y la vainilla.");
        r.agregarPaso("Mezcla aparte la harina, el polvo de hornear y la sal. Agrégalos a la mezcla alternando con la leche.");
        r.agregarPaso("Vierte en el molde y hornea 35 a 40 minutos, hasta que un palillo salga limpio.");
        recetas.add(r);

        r = new RecetaPostre("Tortas y cheesecake", "Torta de zanahoria", "Torta con zanahoria rallada, canela y nueces.", 8, "1 hora y 10 minutos", "Ralla la zanahoria fina: si queda en trozos gruesos la torta no queda uniforme.");
        r.agregarIngrediente("Harina de trigo", 250, "g");
        r.agregarIngrediente("Azúcar morena", 200, "g");
        r.agregarIngrediente("Zanahoria rallada", 250, "g");
        r.agregarIngrediente("Huevo", 3, "unidad");
        r.agregarIngrediente("Aceite", 150, "ml");
        r.agregarIngrediente("Canela en polvo", 2, "cucharadita");
        r.agregarIngrediente("Polvo de hornear", 2, "cucharadita");
        r.agregarIngrediente("Nueces", 50, "g");
        r.agregarPaso("Precalienta el horno a 180 °C y engrasa un molde de 22 cm.");
        r.agregarPaso("Bate los huevos con el azúcar y el aceite.");
        r.agregarPaso("Agrega la harina, la canela y el polvo de hornear.");
        r.agregarPaso("Incorpora la zanahoria rallada y las nueces picadas.");
        r.agregarPaso("Hornea 40 minutos o hasta que un palillo salga limpio.");
        recetas.add(r);

        r = new RecetaPostre("Tortas y cheesecake", "Cheesecake de fresa sin horno", "Base de galleta, crema de queso y fresas, solo se refrigera.", 8, "30 minutos + 6 horas de nevera", "Cuando la gelatina esté disuelta, déjala entibiar antes de mezclar con la crema para que no se corte.");
        r.agregarIngrediente("Galleta dulce", 200, "g");
        r.agregarIngrediente("Mantequilla derretida", 100, "g");
        r.agregarIngrediente("Queso crema", 400, "g");
        r.agregarIngrediente("Crema de leche", 250, "ml");
        r.agregarIngrediente("Azúcar", 100, "g");
        r.agregarIngrediente("Gelatina sin sabor", 10, "g");
        r.agregarIngrediente("Agua", 4, "cucharada");
        r.agregarIngrediente("Fresas", 250, "g");
        r.agregarPaso("Tritura las galletas y mézclalas con la mantequilla derretida. Presiona en el fondo de un molde y refrigera.");
        r.agregarPaso("Hidrata la gelatina en el agua 5 minutos y derrítela unos segundos en el microondas. Deja entibiar.");
        r.agregarPaso("Bate el queso crema con el azúcar. Agrega la crema de leche y la gelatina.");
        r.agregarPaso("Vierte sobre la base y refrigera mínimo 6 horas.");
        r.agregarPaso("Decora con las fresas en rodajas antes de servir.");
        recetas.add(r);

        r = new RecetaPostre("Postres cremosos", "Flan de caramelo", "Flan suave con una capa de caramelo.", 6, "1 hora y 20 minutos", "Cocina el flan al baño maría: el agua caliente evita que se corte y queda liso.");
        r.agregarIngrediente("Huevo", 4, "unidad");
        r.agregarIngrediente("Leche", 500, "ml");
        r.agregarIngrediente("Leche condensada", 200, "g");
        r.agregarIngrediente("Azúcar", 100, "g");
        r.agregarIngrediente("Agua", 2, "cucharada");
        r.agregarIngrediente("Esencia de vainilla", 1, "cucharadita");
        r.agregarPaso("Derrite el azúcar con el agua en una olla a fuego medio hasta que tome color dorado. Vierte en el molde.");
        r.agregarPaso("Licúa los huevos con la leche, la leche condensada y la vainilla.");
        r.agregarPaso("Vierte sobre el caramelo.");
        r.agregarPaso("Pon el molde dentro de otro con agua caliente y hornea a 180 °C durante 50 minutos.");
        r.agregarPaso("Deja enfriar, refrigera 4 horas y desmolda.");
        recetas.add(r);

        r = new RecetaPostre("Postres cremosos", "Arroz con leche", "Cremoso, con canela y pasas.", 4, "50 minutos", "Revuelve seguido para que no se pegue al fondo de la olla.");
        r.agregarIngrediente("Arroz", 100, "g");
        r.agregarIngrediente("Leche", 1000, "ml");
        r.agregarIngrediente("Agua", 250, "ml");
        r.agregarIngrediente("Azúcar", 100, "g");
        r.agregarIngrediente("Canela en rama", 1, "unidad");
        r.agregarIngrediente("Pasas", 40, "g");
        r.agregarPaso("Cocina el arroz con el agua y la canela 10 minutos.");
        r.agregarPaso("Agrega la leche y cocina a fuego bajo 30 minutos, revolviendo.");
        r.agregarPaso("Añade el azúcar y las pasas y cocina 5 minutos más.");
        r.agregarPaso("Retira la canela. Sirve tibio o frío.");
        recetas.add(r);

        r = new RecetaPostre("Postres cremosos", "Natilla", "Natilla colombiana con panela, canela y coco.", 8, "40 minutos + 3 horas de nevera", "Revuelve siempre en el mismo sentido y sin parar cuando espese, para evitar grumos.");
        r.agregarIngrediente("Leche", 1000, "ml");
        r.agregarIngrediente("Panela rallada", 150, "g");
        r.agregarIngrediente("Maicena", 100, "g");
        r.agregarIngrediente("Canela en rama", 1, "unidad");
        r.agregarIngrediente("Coco rallado", 30, "g");
        r.agregarPaso("Disuelve la maicena en 1 taza de la leche fría.");
        r.agregarPaso("Calienta el resto de la leche con la panela y la canela hasta que la panela se disuelva.");
        r.agregarPaso("Agrega la maicena disuelta y cocina a fuego bajo, revolviendo, hasta que espese (unos 15 minutos).");
        r.agregarPaso("Agrega el coco, vierte en un molde y refrigera 3 horas.");
        recetas.add(r);

        r = new RecetaPostre("Postres cremosos", "Mousse de chocolate", "Mousse suave y ligero con solo dos ingredientes principales.", 4, "20 minutos + 3 horas de nevera", "Deja entibiar el chocolate antes de mezclarlo con la crema batida, o se derrite.");
        r.agregarIngrediente("Chocolate oscuro", 200, "g");
        r.agregarIngrediente("Crema de leche para batir", 300, "ml");
        r.agregarIngrediente("Azúcar glass", 2, "cucharada");
        r.agregarPaso("Calienta 100 ml de crema de leche sin que hierva y viértela sobre el chocolate picado. Mezcla hasta que quede liso y deja entibiar.");
        r.agregarPaso("Bate los 200 ml restantes de crema bien fría con el azúcar glass hasta que forme picos suaves.");
        r.agregarPaso("Incorpora la crema batida al chocolate con movimientos envolventes.");
        r.agregarPaso("Reparte en vasos y refrigera 3 horas.");
        recetas.add(r);

        r = new RecetaPostre("Postres cremosos", "Gelatina de leche", "Gelatina blanca suave, perfecta para decorar con fruta.", 6, "20 minutos + 4 horas de nevera", "No dejes hervir la leche con la gelatina: pierde fuerza y no cuaja bien.");
        r.agregarIngrediente("Leche", 500, "ml");
        r.agregarIngrediente("Gelatina sin sabor", 10, "g");
        r.agregarIngrediente("Leche condensada", 150, "g");
        r.agregarIngrediente("Esencia de vainilla", 1, "cucharadita");
        r.agregarIngrediente("Agua", 4, "cucharada");
        r.agregarPaso("Hidrata la gelatina en el agua 5 minutos.");
        r.agregarPaso("Calienta la leche sin que hierva, apaga y disuelve la gelatina hidratada.");
        r.agregarPaso("Agrega la leche condensada y la vainilla y mezcla.");
        r.agregarPaso("Vierte en moldes y refrigera 4 horas.");
        recetas.add(r);

        r = new RecetaPostre("Galletas y brownies", "Brownie", "Brownie de chocolate con nueces, húmedo por dentro.", 9, "45 minutos", "Saca el brownie cuando el palillo salga con un poco de masa húmeda: así queda jugoso.");
        r.agregarIngrediente("Chocolate oscuro", 200, "g");
        r.agregarIngrediente("Mantequilla", 150, "g");
        r.agregarIngrediente("Azúcar", 200, "g");
        r.agregarIngrediente("Huevo", 3, "unidad");
        r.agregarIngrediente("Harina de trigo", 100, "g");
        r.agregarIngrediente("Nueces", 60, "g");
        r.agregarIngrediente("Sal", 1, "pizca");
        r.agregarPaso("Precalienta el horno a 180 °C y forra un molde cuadrado con papel.");
        r.agregarPaso("Derrite el chocolate con la mantequilla a baño maría y deja entibiar.");
        r.agregarPaso("Bate los huevos con el azúcar y mézclalos con el chocolate.");
        r.agregarPaso("Agrega la harina, la sal y las nueces picadas.");
        r.agregarPaso("Vierte en el molde y hornea 25 minutos. Deja enfriar antes de cortar en cuadros.");
        recetas.add(r);

        r = new RecetaPostre("Galletas y brownies", "Galletas con chips de chocolate", "Galletas crocantes por fuera y suaves por dentro.", 12, "30 minutos", "Refrigera la masa 30 minutos antes de hornear para que las galletas no se esparzan demasiado.");
        r.agregarIngrediente("Harina de trigo", 250, "g");
        r.agregarIngrediente("Mantequilla", 125, "g");
        r.agregarIngrediente("Azúcar morena", 100, "g");
        r.agregarIngrediente("Azúcar", 50, "g");
        r.agregarIngrediente("Huevo", 1, "unidad");
        r.agregarIngrediente("Esencia de vainilla", 1, "cucharadita");
        r.agregarIngrediente("Bicarbonato de sodio", 0.5, "cucharadita");
        r.agregarIngrediente("Chips de chocolate", 150, "g");
        r.agregarIngrediente("Sal", 1, "pizca");
        r.agregarPaso("Precalienta el horno a 180 °C.");
        r.agregarPaso("Bate la mantequilla con los dos azúcares hasta que esté cremosa. Agrega el huevo y la vainilla.");
        r.agregarPaso("Agrega la harina, el bicarbonato y la sal y mezcla. Incorpora los chips.");
        r.agregarPaso("Forma bolitas, ponlas separadas en una bandeja y aplástalas un poco.");
        r.agregarPaso("Hornea de 10 a 12 minutos hasta que los bordes estén dorados.");
        recetas.add(r);

        r = new RecetaPostre("Galletas y brownies", "Galletas de avena", "Galletas con avena, canela y pasas.", 12, "30 minutos", "Si las quieres más suaves, sácalas apenas se doren los bordes: terminan de cocinarse en la bandeja.");
        r.agregarIngrediente("Avena en hojuelas", 150, "g");
        r.agregarIngrediente("Harina de trigo", 100, "g");
        r.agregarIngrediente("Mantequilla", 100, "g");
        r.agregarIngrediente("Azúcar morena", 100, "g");
        r.agregarIngrediente("Huevo", 1, "unidad");
        r.agregarIngrediente("Canela en polvo", 1, "cucharadita");
        r.agregarIngrediente("Polvo de hornear", 0.5, "cucharadita");
        r.agregarIngrediente("Pasas", 50, "g");
        r.agregarPaso("Precalienta el horno a 180 °C.");
        r.agregarPaso("Bate la mantequilla con el azúcar y agrega el huevo.");
        r.agregarPaso("Mezcla aparte la avena, la harina, la canela y el polvo de hornear. Únelo todo y agrega las pasas.");
        r.agregarPaso("Forma bolitas, aplástalas sobre una bandeja y hornea 12 minutos.");
        recetas.add(r);

        r = new RecetaPostre("Crepes, waffles y churros", "Crepes dulces", "Crepes finos rellenos de crema de chocolate y fruta.", 4, "30 minutos", "Deja reposar la mezcla 15 minutos: los crepes quedan más suaves y no se rompen.");
        r.agregarIngrediente("Harina de trigo", 150, "g");
        r.agregarIngrediente("Leche", 300, "ml");
        r.agregarIngrediente("Huevo", 2, "unidad");
        r.agregarIngrediente("Mantequilla derretida", 2, "cucharada");
        r.agregarIngrediente("Azúcar", 1, "cucharada");
        r.agregarIngrediente("Sal", 1, "pizca");
        r.agregarIngrediente("Crema de chocolate", 8, "cucharada");
        r.agregarIngrediente("Fresas", 150, "g");
        r.agregarPaso("Licúa la harina, la leche, los huevos, la mantequilla, el azúcar y la sal. Deja reposar 15 minutos.");
        r.agregarPaso("Calienta una sartén antiadherente con un poco de mantequilla y vierte media cucharón de mezcla, extendiéndola en círculo.");
        r.agregarPaso("Cocina 1 minuto por lado, hasta que esté dorado.");
        r.agregarPaso("Unta cada crepe con crema de chocolate, agrega fresas en trozos y dóblalo.");
        recetas.add(r);

        r = new RecetaPostre("Crepes, waffles y churros", "Waffles", "Waffles esponjosos para servir con fruta, miel o helado.", 4, "30 minutos", "No abras la waflera antes de 3 minutos: si lo haces, el waffle se rompe.");
        r.agregarIngrediente("Harina de trigo", 250, "g");
        r.agregarIngrediente("Polvo de hornear", 2, "cucharadita");
        r.agregarIngrediente("Azúcar", 2, "cucharada");
        r.agregarIngrediente("Huevo", 2, "unidad");
        r.agregarIngrediente("Leche", 300, "ml");
        r.agregarIngrediente("Mantequilla derretida", 60, "g");
        r.agregarIngrediente("Esencia de vainilla", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1, "pizca");
        r.agregarPaso("Mezcla la harina, el polvo de hornear, el azúcar y la sal.");
        r.agregarPaso("En otro recipiente bate los huevos con la leche, la mantequilla y la vainilla.");
        r.agregarPaso("Une las dos mezclas sin batir de más.");
        r.agregarPaso("Calienta la waflera, engrásala y cocina cada waffle de 3 a 4 minutos.");
        r.agregarPaso("Sirve con fruta, miel o helado.");
        recetas.add(r);

        r = new RecetaPostre("Crepes, waffles y churros", "Churros", "Churros fritos con azúcar y canela, con salsa de chocolate.", 4, "40 minutos", "Fríe pocos a la vez para que el aceite no baje de temperatura y queden crocantes.");
        r.agregarIngrediente("Agua", 250, "ml");
        r.agregarIngrediente("Mantequilla", 50, "g");
        r.agregarIngrediente("Harina de trigo", 150, "g");
        r.agregarIngrediente("Sal", 0.5, "cucharadita");
        r.agregarIngrediente("Huevo", 1, "unidad");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarIngrediente("Azúcar", 4, "cucharada");
        r.agregarIngrediente("Canela en polvo", 1, "cucharadita");
        r.agregarIngrediente("Salsa de chocolate", 6, "cucharada");
        r.agregarPaso("Hierve el agua con la mantequilla y la sal. Agrega la harina de una vez y mezcla fuerte hasta que se forme una masa que se despegue de la olla.");
        r.agregarPaso("Deja entibiar 5 minutos y mezcla con el huevo.");
        r.agregarPaso("Pasa la masa a una manga con boquilla de estrella.");
        r.agregarPaso("Fríe tiras de unos 12 cm en aceite caliente 3 minutos por lado hasta que estén doradas.");
        r.agregarPaso("Escúrrelos, pásalos por el azúcar con canela y sirve con la salsa de chocolate.");
        recetas.add(r);

        r = new RecetaPostre("Postres de fruta", "Ensalada de frutas con crema", "Frutas frescas con crema de leche y leche condensada.", 4, "15 minutos", "Agrega el banano al final y mézclalo con el jugo de naranja para que no se ponga oscuro.");
        r.agregarIngrediente("Fresas", 150, "g");
        r.agregarIngrediente("Banano", 2, "unidad");
        r.agregarIngrediente("Mango", 1, "unidad");
        r.agregarIngrediente("Manzana", 1, "unidad");
        r.agregarIngrediente("Uvas", 100, "g");
        r.agregarIngrediente("Jugo de naranja", 100, "ml");
        r.agregarIngrediente("Crema de leche", 4, "cucharada");
        r.agregarIngrediente("Leche condensada", 3, "cucharada");
        r.agregarPaso("Lava y pica todas las frutas en cubos pequeños.");
        r.agregarPaso("Mézclalas con el jugo de naranja.");
        r.agregarPaso("Mezcla la crema de leche con la leche condensada.");
        r.agregarPaso("Reparte la fruta en copas y cubre con la crema.");
        recetas.add(r);

        r = new RecetaPostre("Postres de fruta", "Fresas con crema", "Fresas frescas con crema chantilly casera.", 4, "15 minutos", "Bate la crema con el recipiente y el batidor bien fríos: monta más rápido.");
        r.agregarIngrediente("Fresas", 300, "g");
        r.agregarIngrediente("Crema de leche para batir", 200, "ml");
        r.agregarIngrediente("Azúcar glass", 2, "cucharada");
        r.agregarIngrediente("Esencia de vainilla", 1, "cucharadita");
        r.agregarPaso("Lava las fresas, quítales el cabito y córtalas por la mitad.");
        r.agregarPaso("Bate la crema fría con el azúcar glass y la vainilla hasta que forme picos suaves.");
        r.agregarPaso("Reparte las fresas en copas y cubre con la crema batida.");
        recetas.add(r);
    }

    private void cargarAlmuerzos() {
        Receta r;
        r = new RecetaAlmuerzo("Sopas y cremas", "Sopa de pollo con verduras", "Sopa casera con pollo, papa, zanahoria y mazorca.", 4, "1 hora", "Retira la espuma que sube al inicio de la cocción: el caldo queda más claro.");
        r.agregarIngrediente("Pollo en presas", 600, "g");
        r.agregarIngrediente("Papa", 3, "unidad");
        r.agregarIngrediente("Zanahoria", 2, "unidad");
        r.agregarIngrediente("Mazorca", 1, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Cilantro", 4, "rama");
        r.agregarIngrediente("Agua", 1500, "ml");
        r.agregarIngrediente("Sal", 2, "cucharadita");
        r.agregarPaso("Pon el pollo en la olla con el agua, la cebolla, el ajo y la sal. Cocina 30 minutos retirando la espuma.");
        r.agregarPaso("Agrega las papas, las zanahorias y la mazorca en trozos.");
        r.agregarPaso("Cocina 20 minutos más, hasta que las verduras estén blandas.");
        r.agregarPaso("Agrega el cilantro picado y sirve caliente.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Sopas y cremas", "Sopa de lentejas", "Sopa espesa y sustanciosa con verduras.", 4, "1 hora", "Agrega la sal al final: si la pones antes, las lentejas se endurecen.");
        r.agregarIngrediente("Lentejas", 300, "g");
        r.agregarIngrediente("Zanahoria", 2, "unidad");
        r.agregarIngrediente("Papa", 2, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Tomate", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Agua", 1500, "ml");
        r.agregarIngrediente("Sal", 2, "cucharadita");
        r.agregarPaso("Lava las lentejas. No necesitan remojo largo.");
        r.agregarPaso("Sofríe la cebolla, el tomate y el ajo picados con el aceite y el comino 5 minutos.");
        r.agregarPaso("Agrega las lentejas y el agua y cocina 30 minutos a fuego medio.");
        r.agregarPaso("Añade la zanahoria y la papa en cubos y cocina 20 minutos más.");
        r.agregarPaso("Pon la sal, prueba y sirve.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Sopas y cremas", "Crema de tomate", "Crema suave de tomate con un toque de albahaca.", 4, "40 minutos", "Una pizca de azúcar quita la acidez del tomate y la deja más suave.");
        r.agregarIngrediente("Tomate maduro", 800, "g");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Mantequilla", 2, "cucharada");
        r.agregarIngrediente("Caldo de pollo", 500, "ml");
        r.agregarIngrediente("Crema de leche", 100, "ml");
        r.agregarIngrediente("Azúcar", 1, "pizca");
        r.agregarIngrediente("Albahaca", 4, "hoja");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarPaso("Derrite la mantequilla y sofríe la cebolla y el ajo picados 3 minutos.");
        r.agregarPaso("Agrega los tomates en trozos y cocina 10 minutos.");
        r.agregarPaso("Añade el caldo y cocina 15 minutos.");
        r.agregarPaso("Licúa todo hasta que quede liso y devuélvelo a la olla.");
        r.agregarPaso("Agrega la crema de leche, la sal, el azúcar y la albahaca y calienta 3 minutos.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Sopas y cremas", "Sancocho de pollo", "Sopa colombiana con yuca, plátano, papa y mazorca.", 4, "1 hora y 15 minutos", "Corta las verduras en trozos grandes para que no se deshagan en la sopa.");
        r.agregarIngrediente("Pollo en presas", 800, "g");
        r.agregarIngrediente("Yuca", 300, "g");
        r.agregarIngrediente("Plátano verde", 2, "unidad");
        r.agregarIngrediente("Papa", 3, "unidad");
        r.agregarIngrediente("Mazorca", 2, "unidad");
        r.agregarIngrediente("Cebolla larga", 2, "unidad");
        r.agregarIngrediente("Cilantro", 4, "rama");
        r.agregarIngrediente("Agua", 2000, "ml");
        r.agregarIngrediente("Sal", 2, "cucharadita");
        r.agregarPaso("Pon el pollo con el agua, la cebolla larga y la sal. Cocina 30 minutos.");
        r.agregarPaso("Agrega la yuca y el plátano en trozos y cocina 15 minutos.");
        r.agregarPaso("Agrega la papa y la mazorca y cocina 20 minutos más.");
        r.agregarPaso("Añade el cilantro picado y sirve con arroz y aguacate.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Arroces", "Arroz con pollo", "Arroz amarillo con pollo, zanahoria y arveja.", 4, "50 minutos", "Cocina el arroz tapado y a fuego bajo: no lo destapes para que se cocine parejo.");
        r.agregarIngrediente("Arroz", 400, "g");
        r.agregarIngrediente("Pechuga de pollo", 500, "g");
        r.agregarIngrediente("Zanahoria", 1, "unidad");
        r.agregarIngrediente("Arveja", 100, "g");
        r.agregarIngrediente("Pimentón", 1, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Caldo de pollo", 800, "ml");
        r.agregarIngrediente("Aceite", 3, "cucharada");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarPaso("Corta el pollo en cubos y sazónalo con sal y comino.");
        r.agregarPaso("En una olla con el aceite, dora el pollo 5 minutos y retíralo.");
        r.agregarPaso("En la misma olla sofríe la cebolla, el ajo, el pimentón y la zanahoria picados 5 minutos.");
        r.agregarPaso("Agrega el arroz, mezcla 1 minuto, añade el caldo caliente, el pollo y la arveja.");
        r.agregarPaso("Cuando hierva, baja el fuego, tapa y cocina 20 minutos. Deja reposar 5 minutos y suelta con un tenedor.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Arroces", "Arroz frito estilo chino", "Arroz salteado con huevo, pollo y verduras.", 4, "30 minutos", "Usa arroz cocinado de un día antes y frío: si está recién hecho, se vuelve pegajoso.");
        r.agregarIngrediente("Arroz cocido", 4, "taza");
        r.agregarIngrediente("Huevo", 3, "unidad");
        r.agregarIngrediente("Pechuga de pollo", 250, "g");
        r.agregarIngrediente("Zanahoria", 1, "unidad");
        r.agregarIngrediente("Arveja", 100, "g");
        r.agregarIngrediente("Cebollín", 3, "unidad");
        r.agregarIngrediente("Salsa de soya", 4, "cucharada");
        r.agregarIngrediente("Aceite", 3, "cucharada");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarPaso("Corta el pollo en cubos pequeños y saltéalo en una sartén grande con 1 cucharada de aceite 5 minutos. Retíralo.");
        r.agregarPaso("Bate los huevos, hazlos revueltos en la misma sartén y retíralos.");
        r.agregarPaso("Saltea el ajo, la zanahoria en cubos pequeños y la arveja 3 minutos con el aceite restante.");
        r.agregarPaso("Agrega el arroz frío y la salsa de soya y saltea a fuego alto 5 minutos.");
        r.agregarPaso("Devuelve el pollo y el huevo, agrega el cebollín picado y mezcla.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Arroces", "Arroz con coco", "Arroz dulce y suave, típico de la costa.", 4, "40 minutos", "Cocina a fuego bajo y no lo revuelvas más de lo necesario.");
        r.agregarIngrediente("Arroz", 400, "g");
        r.agregarIngrediente("Leche de coco", 400, "ml");
        r.agregarIngrediente("Agua", 400, "ml");
        r.agregarIngrediente("Azúcar", 1, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pasas", 50, "g");
        r.agregarPaso("Lava el arroz.");
        r.agregarPaso("Pon en una olla el arroz con la leche de coco, el agua, el azúcar y la sal.");
        r.agregarPaso("Cocina a fuego medio hasta que hierva y luego tapa a fuego bajo 20 minutos.");
        r.agregarPaso("Agrega las pasas, mezcla suavemente y deja reposar 5 minutos.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Carnes", "Carne asada con papas", "Carne a la plancha con papas doradas.", 4, "40 minutos", "Deja reposar la carne 5 minutos después de cocinarla para que conserve sus jugos.");
        r.agregarIngrediente("Carne de res (lomo o punta)", 600, "g");
        r.agregarIngrediente("Papa", 600, "g");
        r.agregarIngrediente("Ajo", 3, "diente");
        r.agregarIngrediente("Limón", 1, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Aceite", 3, "cucharada");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarPaso("Sazona la carne con sal, pimienta, el ajo picado y el limón. Reposa 20 minutos.");
        r.agregarPaso("Cuece las papas peladas en trozos en agua con sal 15 minutos y escúrrelas.");
        r.agregarPaso("Dora las papas en una sartén con 1 cucharada de aceite hasta que se doren.");
        r.agregarPaso("Cocina la carne en una sartén bien caliente con el aceite restante, 4 a 5 minutos por lado según lo hecha que la quieras.");
        r.agregarPaso("Sirve la carne con las papas y la cebolla en rodajas.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Carnes", "Bistec encebollado", "Bistec de res con cebolla y tomate en salsa.", 4, "40 minutos", "Cocina la carne en poca cantidad a la vez: si hay mucha, se cuece en su jugo y no se dora.");
        r.agregarIngrediente("Carne para bistec", 600, "g");
        r.agregarIngrediente("Cebolla", 2, "unidad");
        r.agregarIngrediente("Tomate", 2, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Comino", 0.5, "cucharadita");
        r.agregarIngrediente("Aceite", 3, "cucharada");
        r.agregarIngrediente("Cilantro", 3, "rama");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarPaso("Sazona la carne con sal, ajo picado y comino.");
        r.agregarPaso("Dora los bistecs en una sartén con aceite, 3 minutos por lado, y retíralos.");
        r.agregarPaso("En la misma sartén, sofríe la cebolla y el tomate en tiras 8 minutos.");
        r.agregarPaso("Devuelve la carne, agrega un poco de agua, tapa y cocina 10 minutos.");
        r.agregarPaso("Agrega el cilantro picado y sirve.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Carnes", "Carne guisada", "Carne de res tierna en cubos con papa y zanahoria.", 4, "1 hora y 30 minutos", "Cocina la carne a fuego bajo: cuanto más lento, más tierna queda.");
        r.agregarIngrediente("Carne de res en cubos", 700, "g");
        r.agregarIngrediente("Papa", 3, "unidad");
        r.agregarIngrediente("Zanahoria", 2, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Tomate", 2, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Caldo de res", 500, "ml");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarPaso("Sazona la carne con sal y comino y dórala en una olla con el aceite.");
        r.agregarPaso("Agrega la cebolla, el tomate y el ajo picados y sofríe 5 minutos.");
        r.agregarPaso("Añade el caldo, tapa y cocina a fuego bajo 50 minutos.");
        r.agregarPaso("Agrega la papa y la zanahoria en trozos y cocina 25 minutos más, hasta que todo esté blando.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pollo", "Pollo al horno", "Presas doradas con papas, ajo y limón.", 4, "1 hora y 15 minutos", "Baña el pollo con sus jugos a mitad del horneado: queda más jugoso.");
        r.agregarIngrediente("Pollo en presas", 1200, "g");
        r.agregarIngrediente("Papa", 600, "g");
        r.agregarIngrediente("Ajo", 4, "diente");
        r.agregarIngrediente("Limón", 2, "unidad");
        r.agregarIngrediente("Mostaza", 2, "cucharada");
        r.agregarIngrediente("Salsa de soya", 2, "cucharada");
        r.agregarIngrediente("Aceite", 3, "cucharada");
        r.agregarIngrediente("Orégano", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarPaso("Mezcla el ajo picado, el jugo de los limones, la mostaza, la soya, el aceite, el orégano, la sal y la pimienta.");
        r.agregarPaso("Cubre el pollo con la mezcla y déjalo reposar mínimo 30 minutos.");
        r.agregarPaso("Pon las presas y las papas en trozos en una bandeja.");
        r.agregarPaso("Hornea a 200 °C durante 60 minutos, dándoles vuelta a la mitad del tiempo.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pollo", "Pechuga a la plancha", "Rápida, ligera y jugosa.", 4, "25 minutos", "Aplana la pechuga con un mazo: se cocina más rápido y no queda seca.");
        r.agregarIngrediente("Pechuga de pollo", 600, "g");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Limón", 1, "unidad");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Orégano", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarPaso("Corta la pechuga en 4 filetes y aplánalos.");
        r.agregarPaso("Mezcla el ajo picado con el jugo del limón, el orégano, la sal y la pimienta y báñalos. Reposa 15 minutos.");
        r.agregarPaso("Calienta una plancha con el aceite y cocina los filetes 5 minutos por lado.");
        r.agregarPaso("Deja reposar 3 minutos y sirve.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pollo", "Milanesa de pollo", "Pechuga apanada y frita, crocante.", 4, "40 minutos", "Presiona bien el pan rallado sobre el pollo antes de freír para que no se despegue.");
        r.agregarIngrediente("Pechuga de pollo", 600, "g");
        r.agregarIngrediente("Huevo", 2, "unidad");
        r.agregarIngrediente("Pan rallado", 1.5, "taza");
        r.agregarIngrediente("Harina de trigo", 0.5, "taza");
        r.agregarIngrediente("Ajo en polvo", 0.5, "cucharadita");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Aceite para freír", 500, "ml");
        r.agregarPaso("Corta la pechuga en 4 filetes finos y sazónalos con sal y ajo en polvo.");
        r.agregarPaso("Pásalos por harina, luego por huevo batido y por el pan rallado, presionando.");
        r.agregarPaso("Fríelos en aceite caliente 3 minutos por lado hasta que estén dorados.");
        r.agregarPaso("Escúrrelos en papel absorbente y sirve con arroz y ensalada.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pollo", "Pollo guisado", "Pollo en salsa criolla con papa.", 4, "1 hora", "Sofríe bien la cebolla y el tomate antes de agregar el pollo: ahí está el sabor de la salsa.");
        r.agregarIngrediente("Pollo en presas", 1000, "g");
        r.agregarIngrediente("Papa", 3, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Tomate", 3, "unidad");
        r.agregarIngrediente("Pimentón", 1, "unidad");
        r.agregarIngrediente("Ajo", 3, "diente");
        r.agregarIngrediente("Caldo de pollo", 400, "ml");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Comino", 1, "cucharadita");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarPaso("Sazona el pollo con sal, ajo picado y comino.");
        r.agregarPaso("Dora las presas en una olla con aceite 8 minutos y retíralas.");
        r.agregarPaso("En la misma olla sofríe la cebolla, el tomate y el pimentón picados 8 minutos.");
        r.agregarPaso("Devuelve el pollo, agrega el caldo y la papa en trozos, tapa y cocina 30 minutos a fuego medio-bajo.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pescado", "Mojarra frita con patacón", "Mojarra crocante con patacones.", 2, "45 minutos", "Seca bien el pescado y fríelo en aceite muy caliente: así no se pega ni se rompe.");
        r.agregarIngrediente("Mojarra", 2, "unidad");
        r.agregarIngrediente("Limón", 2, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Plátano verde", 2, "unidad");
        r.agregarIngrediente("Aceite para freír", 800, "ml");
        r.agregarIngrediente("Sal", 2, "cucharadita");
        r.agregarPaso("Limpia las mojarras y haz cortes en los costados. Sazónalas con sal, ajo machacado y limón. Reposa 15 minutos.");
        r.agregarPaso("Pela los plátanos, córtalos en rodajas gruesas y fríelas 3 minutos. Aplástalas y fríelas otra vez hasta que estén doradas.");
        r.agregarPaso("Seca las mojarras y fríelas en el aceite bien caliente de 6 a 8 minutos por lado.");
        r.agregarPaso("Sirve con los patacones, limón y ensalada.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pescado", "Filete de pescado al ajillo", "Pescado blanco con mantequilla, ajo y limón.", 4, "25 minutos", "No lo muevas mucho en la sartén: déjalo dorarse para que no se desbarate.");
        r.agregarIngrediente("Filete de pescado blanco", 600, "g");
        r.agregarIngrediente("Ajo", 6, "diente");
        r.agregarIngrediente("Mantequilla", 3, "cucharada");
        r.agregarIngrediente("Limón", 1, "unidad");
        r.agregarIngrediente("Perejil", 2, "cucharada");
        r.agregarIngrediente("Aceite", 1, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarPaso("Seca los filetes y sazónalos con sal, pimienta y unas gotas de limón.");
        r.agregarPaso("Dóralos en una sartén con el aceite 3 minutos por lado y retíralos.");
        r.agregarPaso("En la misma sartén derrite la mantequilla y dora el ajo en láminas 1 minuto.");
        r.agregarPaso("Agrega el jugo del limón y el perejil, devuelve el pescado y báñalo con la salsa.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pastas", "Espagueti a la boloñesa", "Espagueti con salsa de carne y tomate.", 4, "50 minutos", "Guarda un poco del agua de cocción de la pasta: si la salsa queda espesa, la aclara.");
        r.agregarIngrediente("Espagueti", 400, "g");
        r.agregarIngrediente("Carne molida de res", 400, "g");
        r.agregarIngrediente("Tomate triturado", 400, "g");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Zanahoria", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Aceite", 2, "cucharada");
        r.agregarIngrediente("Orégano", 1, "cucharadita");
        r.agregarIngrediente("Queso parmesano rallado", 4, "cucharada");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarPaso("Sofríe la cebolla, el ajo y la zanahoria picados finamente con el aceite 5 minutos.");
        r.agregarPaso("Agrega la carne y cocina 8 minutos desmenuzándola.");
        r.agregarPaso("Añade el tomate triturado, el orégano y la sal y cocina a fuego bajo 25 minutos.");
        r.agregarPaso("Cocina el espagueti en abundante agua con sal el tiempo del paquete y escúrrelo.");
        r.agregarPaso("Sirve la pasta con la salsa y el queso parmesano.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pastas", "Pasta carbonara", "Pasta con tocineta, huevo y queso parmesano, sin crema.", 4, "25 minutos", "Mezcla el huevo con la pasta fuera del fuego: con el calor justo queda cremoso y no se cuaja.");
        r.agregarIngrediente("Espagueti", 400, "g");
        r.agregarIngrediente("Tocineta", 200, "g");
        r.agregarIngrediente("Huevo", 3, "unidad");
        r.agregarIngrediente("Queso parmesano rallado", 80, "g");
        r.agregarIngrediente("Pimienta", 1, "cucharadita");
        r.agregarIngrediente("Ajo", 1, "diente");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarPaso("Cocina el espagueti en agua con sal. Guarda 1 taza del agua y escúrrelo.");
        r.agregarPaso("Corta la tocineta en trozos y dórala en una sartén con el ajo hasta que esté crocante.");
        r.agregarPaso("Bate los huevos con el queso y la pimienta.");
        r.agregarPaso("Apaga el fuego, mezcla la pasta con la tocineta y agrega la mezcla de huevo, revolviendo rápido. Si hace falta, agrega un poco del agua de cocción.");
        r.agregarPaso("Sirve de inmediato con más queso.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pastas", "Pasta con pollo y champiñones", "Pasta en salsa cremosa de pollo y champiñones.", 4, "35 minutos", "Dora los champiñones sin moverlos mucho para que se caramelicen y no suelten tanto agua.");
        r.agregarIngrediente("Pasta", 400, "g");
        r.agregarIngrediente("Pechuga de pollo", 400, "g");
        r.agregarIngrediente("Champiñones", 250, "g");
        r.agregarIngrediente("Crema de leche", 250, "ml");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Ajo", 2, "diente");
        r.agregarIngrediente("Mantequilla", 2, "cucharada");
        r.agregarIngrediente("Sal", 1.5, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.5, "cucharadita");
        r.agregarPaso("Cocina la pasta en agua con sal y escúrrela.");
        r.agregarPaso("Corta el pollo en cubos, sazónalo y dóralo en la mantequilla 6 minutos. Retíralo.");
        r.agregarPaso("Sofríe la cebolla, el ajo y los champiñones en láminas 6 minutos.");
        r.agregarPaso("Devuelve el pollo, agrega la crema de leche y cocina 5 minutos a fuego bajo.");
        r.agregarPaso("Mezcla con la pasta y sirve.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Pastas", "Macarrones con queso", "Macarrones en salsa cremosa de queso.", 4, "30 minutos", "Agrega el queso con el fuego bajo y de a poco: si hierve, se pone granulado.");
        r.agregarIngrediente("Macarrones", 300, "g");
        r.agregarIngrediente("Queso cheddar rallado", 250, "g");
        r.agregarIngrediente("Leche", 400, "ml");
        r.agregarIngrediente("Mantequilla", 2, "cucharada");
        r.agregarIngrediente("Harina de trigo", 2, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.25, "cucharadita");
        r.agregarIngrediente("Nuez moscada", 1, "pizca");
        r.agregarPaso("Cocina los macarrones en agua con sal y escúrrelos.");
        r.agregarPaso("Derrite la mantequilla, agrega la harina y revuelve 1 minuto.");
        r.agregarPaso("Añade la leche poco a poco, revolviendo, hasta que espese.");
        r.agregarPaso("Baja el fuego, agrega el queso, la sal, la pimienta y la nuez moscada y mezcla hasta que se derrita.");
        r.agregarPaso("Mezcla la salsa con los macarrones y sirve.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Vegetarianos", "Tortilla de vegetales", "Tortilla gruesa con papa, zanahoria y espinaca.", 4, "35 minutos", "Cuando le des vuelta, ayúdate con un plato plano para que no se desbarate.");
        r.agregarIngrediente("Huevo", 6, "unidad");
        r.agregarIngrediente("Papa", 1, "unidad");
        r.agregarIngrediente("Cebolla", 1, "unidad");
        r.agregarIngrediente("Zanahoria", 1, "unidad");
        r.agregarIngrediente("Espinaca", 100, "g");
        r.agregarIngrediente("Aceite", 3, "cucharada");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarIngrediente("Pimienta", 0.25, "cucharadita");
        r.agregarPaso("Corta la papa, la zanahoria y la cebolla en cubos pequeños y sofríelos en el aceite 10 minutos, hasta que estén tiernos.");
        r.agregarPaso("Agrega la espinaca picada y cocina 2 minutos.");
        r.agregarPaso("Bate los huevos con la sal y la pimienta y mézclalos con las verduras.");
        r.agregarPaso("Vierte en la sartén y cocina a fuego bajo 5 minutos, dale vuelta y cocina 4 minutos más.");
        recetas.add(r);

        r = new RecetaAlmuerzo("Vegetarianos", "Ensalada de quinua con vegetales", "Ensalada fresca y completa, con limón y aceite de oliva.", 4, "30 minutos", "Lava bien la quinua antes de cocinarla: quita el amargor natural.");
        r.agregarIngrediente("Quinua", 200, "g");
        r.agregarIngrediente("Agua", 400, "ml");
        r.agregarIngrediente("Pepino", 1, "unidad");
        r.agregarIngrediente("Tomate", 2, "unidad");
        r.agregarIngrediente("Pimentón", 1, "unidad");
        r.agregarIngrediente("Cebolla morada", 1, "unidad");
        r.agregarIngrediente("Limón", 2, "unidad");
        r.agregarIngrediente("Aceite de oliva", 3, "cucharada");
        r.agregarIngrediente("Cilantro", 3, "rama");
        r.agregarIngrediente("Sal", 1, "cucharadita");
        r.agregarPaso("Lava la quinua, cocínala con el agua 15 minutos y deja enfriar.");
        r.agregarPaso("Pica el pepino, el tomate, el pimentón y la cebolla en cubos pequeños.");
        r.agregarPaso("Mezcla todo con la quinua.");
        r.agregarPaso("Aliña con el jugo de los limones, el aceite de oliva, la sal y el cilantro picado.");
        recetas.add(r);
    }
}
