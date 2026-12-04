package modelo;

/**
 * Subclase concreta de Receta especializada en preparaciones de comida rapida.
 */
public class RecetaComidaRapida extends Receta {
    private static final long serialVersionUID = 1L;

    public RecetaComidaRapida() {
    }

    public RecetaComidaRapida(String familia, String nombre, String descripcion, int porciones, String tiempo, String consejo) {
        super(familia, nombre, descripcion, porciones, tiempo, consejo);
    }

    public String getCategoria() {
        return "COMIDA_RAPIDA";
    }
}
