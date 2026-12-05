package app;

import java.util.List;
import mundo.Equipo;
import mundo.EquipoLlenoException;
import mundo.Mapa;
import mundo.Mazmorra;
import mundo.RegistroCombate;
import objetos.Arma;
import objetos.CapacidadExcedidaException;
import objetos.Pocion;
import personaje.Arquero;
import personaje.Dragon;
import personaje.Personaje;
import personaje.Guerrero;
import personaje.Mago;
import personaje.Orco;
import personaje.Heroe;

public class Main {
    public static void main(String[] args) {
        Mapa mapa = new Mapa();

        System.out.println("===== 1. Creacion de personajes e inventarios =====");
        Guerrero guerrero = new Guerrero("Conan", 100, 3, 20, mapa, 15);
        Mago mago = new Mago("Merlin", 70, 4, 10, mapa, 12, 30);
        Arquero arquero = new Arquero("Legolas", 80, 3, 15, mapa, 10, 6);

        Arma espada = new Arma("Espada", 8, 6);
        Pocion pocionGuerrero = new Pocion("Pocion grande", 2, 40);
        Pocion pocionArquero = new Pocion("Pocion chica", 1, 20);

        guerrero.getInventario().agregar(espada);
        guerrero.getInventario().agregar(pocionGuerrero);
        arquero.getInventario().agregar(pocionArquero);
        guerrero.usarObjeto(espada); // equipar el arma

        mostrar(guerrero);
        mostrar(mago);
        mostrar(arquero);

        System.out.println("\nIntentando meter un Martillo de peso 15 al inventario de " + mago.getNombre() + "...");
        try {
            mago.getInventario().agregar(new Arma("Martillo", 15, 10));
        } catch (CapacidadExcedidaException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }

        System.out.println("\n===== 2. Formacion del equipo =====");
        Equipo equipo = new Equipo("Los Valientes");
        equipo.agregar(guerrero);
        equipo.agregar(mago);
        equipo.agregar(arquero);
        System.out.println("Miembros de " + equipo.getNombre() + ": " + nombres(equipo.getMiembros()));

        Guerrero cuarto = new Guerrero("Boromir", 90, 2, 20, mapa, 12);
        try {
            equipo.agregar(cuarto);
        } catch (EquipoLlenoException e) {
            System.out.println("Excepcion capturada: " + e.getMessage());
        }

        Orco orco = new Orco("Grog", 70, 3, 12);
        Dragon dragon = new Dragon("Smaug", 160, 5, 18);
        System.out.println("Enemigos: " + orco + " ataque " + orco.calcularAtaque()
                + " | " + dragon + " ataque " + dragon.calcularAtaque());
        Mazmorra mazmorra = new Mazmorra("Cueva de Ebano", equipo, List.<Personaje>of(orco, dragon));

        System.out.println("\n===== 3. Combate en la mazmorra " + mazmorra.getNombre() + " =====");
        boolean pocionUsada = false;
        while (!mazmorra.haTerminado()) {
            mazmorra.jugarRonda();
            // Usar una pocion durante el combate cuando el guerrero tenga poca vida
            if (!pocionUsada && guerrero.estaVivo() && guerrero.getVidaActual() < 50) {
                System.out.println(">> " + guerrero.getNombre() + " usa una pocion en pleno combate");
                guerrero.usarObjeto(pocionGuerrero);
                pocionUsada = true;
            }
        }
        mazmorra.finalizar();

        System.out.println("\n===== 4. Personajes eliminados y objetos en el suelo =====");
        for (Heroe p : List.<Heroe>of(guerrero, mago, arquero)) {
            if (!p.estaVivo()) {
                System.out.println(p.getNombre() + " fue eliminado. Tiene inventario? " + p.tieneInventario());
            }
        }
        System.out.println("Objetos en el suelo del mapa: " + mapa.getObjetosEnSuelo());

        System.out.println("\n===== 5. Despues de la mazmorra =====");
        System.out.println("Miembros del equipo " + equipo.getNombre() + " tras disolverse: " + equipo.getMiembros());
        Equipo nuevoEquipo = new Equipo("Sobrevivientes");
        for (Heroe p : List.<Heroe>of(guerrero, mago, arquero)) {
            System.out.println(p.getNombre() + " -> equipo: " + (p.getEquipo() == null ? "ninguno" : p.getEquipo().getNombre()));
            if (p.estaVivo()) {
                nuevoEquipo.agregar(p);
            }
        }
        System.out.println("Nuevo equipo " + nuevoEquipo.getNombre() + ": " + nombres(nuevoEquipo.getMiembros()));

        System.out.println("\n===== 6. Historial de combates =====");
        for (RegistroCombate r : mazmorra.getHistorial()) {
            System.out.println(r);
        }
    }

    private static void mostrar(Heroe p) {
        System.out.println(p + " | inventario: " + p.getInventario());
    }

    private static String nombres(List<Heroe> lista) {
        StringBuilder sb = new StringBuilder();
        for (Heroe p : lista) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(p.getNombre());
        }
        return sb.toString();
    }
}
