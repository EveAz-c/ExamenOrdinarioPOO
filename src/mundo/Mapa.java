package mundo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import objetos.Objeto;

/** Mapa del juego. Guarda los objetos que estan tirados en el suelo. */
public class Mapa {
    private List<Objeto> suelo = new ArrayList<>();

    public void agregarAlSuelo(List<Objeto> objetos) {
        suelo.addAll(objetos);
    }

    public List<Objeto> getObjetosEnSuelo() {
        return Collections.unmodifiableList(suelo);
    }
}
