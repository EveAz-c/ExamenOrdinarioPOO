package personaje;

public class Orco extends Personaje {
    private int furia;

    public Orco(String nombre, int vidaMaxima, int nivel, int furia) {
        super(nombre, vidaMaxima, nivel);
        this.furia = furia;
    }

    public int getFuria() { return furia; }

    /** Ataque = furia + nivel */
    @Override
    public int calcularAtaque() {
        return furia + nivel;
    }
}
