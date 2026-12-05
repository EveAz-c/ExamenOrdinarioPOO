package personaje;

public class Dragon extends Personaje {
    private int fuego;

    public Dragon(String nombre, int vidaMaxima, int nivel, int fuego) {
        super(nombre, vidaMaxima, nivel);
        this.fuego = fuego;
    }

    public int getFuego() { return fuego; }

    /** Ataque = 2 x fuego + nivel (con los mismos valores pega mas que el Orco). */
    @Override
    public int calcularAtaque() {
        return 2 * fuego + nivel;
    }
}
