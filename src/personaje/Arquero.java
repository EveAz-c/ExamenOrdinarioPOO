package personaje;

import mundo.Mapa;

public class Arquero extends Heroe {
    private int punteria;
    private int flechas;

    public Arquero(String nombre, int vidaMaxima, int nivel, int capacidadInventario, Mapa mapa,
                   int punteria, int flechas) {
        super(nombre, vidaMaxima, nivel, capacidadInventario, mapa);
        this.punteria = punteria;
        this.flechas = flechas;
    }

    public int getPunteria() { return punteria; }
    public int getFlechas() { return flechas; }

    /** Ataque = punteria + nivel. Gasta 1 flecha; sin flechas el ataque es 0. */
    @Override
    public int calcularAtaque() {
        if (flechas <= 0) {
            return 0;
        }
        flechas--;
        return punteria + nivel;
    }
}
