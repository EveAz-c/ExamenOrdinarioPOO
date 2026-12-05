package mundo;

/** Se lanza al intentar agregar un cuarto personaje a un equipo. */
public class EquipoLlenoException extends RuntimeException {
    public EquipoLlenoException(String mensaje) {
        super(mensaje);
    }
}
