package objetos;

import personaje.Heroe;

public class Arma extends Objeto {
    private int danoBase;

    public Arma(String nombre, int peso, int danoBase) {
        super(nombre, peso);
        this.danoBase = danoBase;
    }

    public int getDanoBase() { return danoBase; }

    /** Usar un arma = equiparla. No se consume. */
    @Override
    public void usar(Heroe personaje) {
        personaje.equiparArma(this);
        System.out.println(personaje.getNombre() + " equipa " + nombre + " (+" + danoBase + " de dano)");
    }

    @Override
    public String toString() {
        return "Arma " + nombre + " (peso " + peso + ", dano base " + danoBase + ")";
    }
}
