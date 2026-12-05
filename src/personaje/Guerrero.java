package personaje;

import mundo.Mapa;

public class Guerrero extends Heroe {
    private int fuerza;

    public Guerrero(String nombre, int vidaMaxima, int nivel, int capacidadInventario, Mapa mapa, int fuerza) {
        super(nombre, vidaMaxima, nivel, capacidadInventario, mapa);
        this.fuerza = fuerza;
    }

    public int getFuerza() { return fuerza; }

    /** Ataque = fuerza + 2 x nivel */
    @Override
    public int calcularAtaque() {
        return fuerza + 2 * nivel;
    }
}
