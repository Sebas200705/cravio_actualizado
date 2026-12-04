package modelo;

/**
 * Excepcion personalizada del dominio para validar reglas de negocio
 * y transportar el codigo de estado HTTP correspondiente.
 */
public class ExValidaciones extends RuntimeException {
    private static final long serialVersionUID = 1L;
    private final int codigo;

    public ExValidaciones(int codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }
}
