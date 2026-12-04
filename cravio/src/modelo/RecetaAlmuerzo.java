package modelo;

/**
 * Subclase concreta de Receta especializada en platos de almuerzo.
 */
public class RecetaAlmuerzo extends Receta {
    private static final long serialVersionUID = 1L;

    public RecetaAlmuerzo() {
    }

    public RecetaAlmuerzo(String familia, String nombre, String descripcion, int porciones, String tiempo, String consejo) {
        super(familia, nombre, descripcion, porciones, tiempo, consejo);
    }

    public String getCategoria() {
        return "ALMUERZO";
    }
}
