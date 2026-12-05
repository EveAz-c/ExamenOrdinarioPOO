package personaje;

import mundo.Mapa;

public class Mago extends Heroe {
    public static final int COSTO_HECHIZO = 10;
    private int poderMagico;
    private int mana;

    public Mago(String nombre, int vidaMaxima, int nivel, int capacidadInventario, Mapa mapa,
                int poderMagico, int mana) {
        super(nombre, vidaMaxima, nivel, capacidadInventario, mapa);
        this.poderMagico = poderMagico;
        this.mana = mana;
    }

    public int getPoderMagico() { return poderMagico; }
    public int getMana() { return mana; }

    /** Ataque = 2 x poderMagico + nivel. Gasta 10 de mana; sin mana suficiente el ataque es 0. */
    @Override
    public int calcularAtaque() {
        if (mana < COSTO_HECHIZO) {
            return 0;
        }
        mana = mana - COSTO_HECHIZO;
        return 2 * poderMagico + nivel;
    }
}
