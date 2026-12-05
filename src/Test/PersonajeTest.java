package Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import mundo.Mapa;
import org.junit.jupiter.api.Test;
import personaje.*;

class PersonajeTest {

    private final Mapa mapa = new Mapa();

    @Test
    void guerreroAtacaConFuerzaMasDosVecesNivel() {
        Guerrero g = new Guerrero("Conan", 100, 3, 20, mapa, 15);
        assertEquals(15 + 2 * 3, g.calcularAtaque());
    }

    @Test
    void magoGastaManaYSinManaSuAtaqueEsCero() {
        Mago m = new Mago("Merlin", 70, 4, 10, mapa, 12, 10);
        assertEquals(2 * 12 + 4, m.calcularAtaque()); // gasta los 10 de mana
        assertEquals(0, m.getMana());
        assertEquals(0, m.calcularAtaque());          // sin mana
    }

    @Test
    void arqueroGastaFlechaYSinFlechasSuAtaqueEsCero() {
        Arquero a = new Arquero("Legolas", 80, 3, 15, mapa, 10, 1);
        assertEquals(10 + 3, a.calcularAtaque());
        assertEquals(0, a.getFlechas());
        assertEquals(0, a.calcularAtaque());
    }

    @Test
    void recibirDanoNoDejaLaVidaDebajoDeCero() {
        Guerrero g = new Guerrero("Conan", 50, 1, 20, mapa, 10);
        g.recibirDano(999);
        assertEquals(0, g.getVidaActual());
        assertFalse(g.estaVivo());
    }

    @Test
    void dragonPegaMasQueOrcoYAmbosAtacanPorElTipoBase() {
        Personaje orco = new Orco("Grog", 70, 3, 12);
        Personaje dragon = new Dragon("Smaug", 160, 5, 18);
        Personaje guerrero = new Guerrero("Conan", 100, 3, 20, mapa, 15);
        int danoOrco = orco.atacar(guerrero);
        int danoDragon = dragon.atacar(guerrero);
        assertEquals(true, danoDragon > danoOrco);
        assertEquals(100 - danoOrco - danoDragon, guerrero.getVidaActual());
    }
}
