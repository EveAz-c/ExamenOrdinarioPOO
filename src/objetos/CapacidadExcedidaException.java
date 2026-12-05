package objetos;

/** Se lanza cuando un objeto no cabe en el inventario. */
public class CapacidadExcedidaException extends RuntimeException {
    public CapacidadExcedidaException(String mensaje) {
        super(mensaje);
    }
}
