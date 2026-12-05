package objetos;

import personaje.Heroe;

public class Pocion extends Objeto {
    private int vidaRestaurada;

    public Pocion(String nombre, int peso, int vidaRestaurada) {
        super(nombre, peso);
        this.vidaRestaurada = vidaRestaurada;
    }

    public int getVidaRestaurada() { return vidaRestaurada; }

    /** Restaura vida (sin pasar de la maxima) y se consume: sale del inventario. */
    @Override
    public void usar(Heroe personaje) {
        int antes = personaje.getVidaActual();
        personaje.curar(vidaRestaurada);
        personaje.getInventario().quitar(this);
        System.out.println(personaje.getNombre() + " bebe " + nombre + ": vida " + antes
                + " -> " + personaje.getVidaActual() + "/" + personaje.getVidaMaxima());
    }

    @Override
    public String toString() {
        return "Pocion " + nombre + " (peso " + peso + ", restaura " + vidaRestaurada + ")";
    }
}
