package personaje;

/**
 * Clase padre de TODOS los personajes del juego: los heroes (Guerrero, Mago, Arquero)
 * y los enemigos (Orco, Dragon). Contiene lo que todos comparten:
 * nombre, vida actual, vida maxima y nivel.
 */
public abstract class Personaje {
    protected String nombre;
    protected int vidaActual;
    protected int vidaMaxima;
    protected int nivel;

    public Personaje(String nombre, int vidaMaxima, int nivel) {
        this.nombre = nombre;
        this.vidaMaxima = vidaMaxima;
        this.vidaActual = vidaMaxima;
        this.nivel = nivel;
    }

    public String getNombre() { return nombre; }
    public int getVidaActual() { return vidaActual; }
    public int getVidaMaxima() { return vidaMaxima; }
    public int getNivel() { return nivel; }

    /** Resta vida. La vida nunca baja de 0. */
    public void recibirDano(int dano) {
        if (dano < 0 || !estaVivo()) {
            return;
        }
        vidaActual = vidaActual - dano;
        if (vidaActual < 0) {
            vidaActual = 0;
        }
        if (!estaVivo()) {
            alMorir();
        }
    }

    /** Suma vida. La vida nunca supera la vida maxima. */
    public void curar(int cantidad) {
        if (cantidad < 0 || !estaVivo()) {
            return;
        }
        vidaActual = vidaActual + cantidad;
        if (vidaActual > vidaMaxima) {
            vidaActual = vidaMaxima;
        }
    }

    public boolean estaVivo() {
        return vidaActual > 0;
    }

    /** Cada subtipo calcula su ataque de forma distinta (polimorfismo). */
    public abstract int calcularAtaque();

    /**
     * Ataca a otro combatiente con su ataque normal.
     * METODO SOBRECARGADO (1 de 2): atacar(Personaje).
     * @return el dano causado
     */
    public int atacar(Personaje objetivo) {
        return atacar(objetivo, 0);
    }

    /**
     * Ataca a otro combatiente sumando un bono de dano.
     * METODO SOBRECARGADO (2 de 2): atacar(Personaje, int).
     * @return el dano causado
     */
    public int atacar(Personaje objetivo, int bonus) {
        int dano = calcularAtaque() + bonus;
        objetivo.recibirDano(dano);
        return dano;
    }

    /** Se ejecuta cuando la vida llega a 0. Por defecto no hace nada. */
    protected void alMorir() {
    }

    @Override
    public String toString() {
        return nombre + " (vida " + vidaActual + "/" + vidaMaxima + ", nivel " + nivel + ")";
    }
}
