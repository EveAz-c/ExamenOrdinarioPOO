package personaje;

import mundo.Equipo;
import mundo.Mapa;
import objetos.Arma;
import objetos.Inventario;
import objetos.Objeto;

/**
 * Heroe: personaje controlado por un jugador (Guerrero, Mago, Arquero).
 * Hereda de Personaje y agrega lo que los enemigos NO tienen:
 * un inventario (composicion), un arma equipada y un equipo (agregacion).
 */
public abstract class Heroe extends Personaje {
    private Inventario inventario;
    private Arma armaEquipada;
    private Equipo equipo;
    private Mapa mapa;

    public Heroe(String nombre, int vidaMaxima, int nivel, int capacidadInventario, Mapa mapa) {
        super(nombre, vidaMaxima, nivel);
        // Composicion: el personaje CREA su propio inventario, no lo recibe de fuera
        this.inventario = new Inventario(capacidadInventario);
        this.mapa = mapa;
    }

    public Inventario getInventario() { return inventario; }
    public boolean tieneInventario() { return inventario != null; }
    public Arma getArmaEquipada() { return armaEquipada; }
    public Equipo getEquipo() { return equipo; }

    /** Lo usa la clase Equipo para registrar a que equipo pertenece. */
    public void setEquipo(Equipo equipo) { this.equipo = equipo; }

    public void equiparArma(Arma arma) {
        this.armaEquipada = arma;
    }

    /** Usa un objeto que este en su inventario. */
    public void usarObjeto(Objeto objeto) {
        if (inventario == null || !inventario.contiene(objeto)) {
            System.out.println(nombre + " no tiene " + objeto.getNombre() + " en su inventario");
            return;
        }
        objeto.usar(this);
    }

    /** El ataque de un personaje suma el dano base de su arma equipada. */
    @Override
    public int atacar(Personaje objetivo) {
        int bonoArma = 0;
        if (armaEquipada != null) {
            bonoArma = armaEquipada.getDanoBase();
        }
        return atacar(objetivo, bonoArma);
    }

    /** Al morir: los objetos caen al suelo del mapa y el inventario deja de existir. */
    @Override
    protected void alMorir() {
        if (inventario != null) {
            mapa.agregarAlSuelo(inventario.vaciar());
            inventario = null;
            armaEquipada = null;
        }
    }
}
