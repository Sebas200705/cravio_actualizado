package modelo;

/**
 * Subclase concreta de Receta especializada en preparaciones dulces y postres.
 */
public class RecetaPostre extends Receta {
    private static final long serialVersionUID = 1L;

    public RecetaPostre() {
    }

    public RecetaPostre(String familia, String nombre, String descripcion, int porciones, String tiempo, String consejo) {
        super(familia, nombre, descripcion, porciones, tiempo, consejo);
    }

    public String getCategoria() {
        return "POSTRE";
    }
}
