package mundo;

/** Registro inmutable de un ataque: todos sus atributos son final y no hay setters. */
public final class RegistroCombate {
    private final int ronda;
    private final String atacante;
    private final String objetivo;
    private final int dano;

    public RegistroCombate(int ronda, String atacante, String objetivo, int dano) {
        this.ronda = ronda;
        this.atacante = atacante;
        this.objetivo = objetivo;
        this.dano = dano;
    }

    public int getRonda() { return ronda; }
    public String getAtacante() { return atacante; }
    public String getObjetivo() { return objetivo; }
    public int getDano() { return dano; }

    @Override
    public String toString() {
        return "Ronda " + ronda + ": " + atacante + " ataco a " + objetivo + " (" + dano + " de dano)";
    }
}
