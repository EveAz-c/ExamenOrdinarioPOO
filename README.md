# Crónicas de Ébano

Examen Ordinario de Diseño y Programación Orientada a Objetos (UV, campus Coatzacoalcos, Ingeniería de Software).

- **Alumna:** Evelyn Pérez Uscanga
- **Matrícula:** S24016727

Programa de consola en Java 17 con Maven y JUnit 5 que modela el videojuego de rol *Crónicas de Ébano*.

---

## Cómo ejecutar

Requisitos: Java 17 o superior y Maven.

```bash
mvn test                      # corre las pruebas unitarias 
mvn compile exec:java         # corre la demostración
```

Sin Maven, también se puede compilar a mano:

```bash
javac -d out $(find src/main -name "*.java")
java -cp out app.Main
```

## Estructura (paquetes)

| Paquete | Clases |
|---|---|
| `personaje` | `Personaje` (abstracta, padre de todos), `Heroe` (abstracta), `Guerrero`, `Mago`, `Arquero`, `Orco`, `Dragon` |
| `objetos` | `Objeto` (abstracta), `Arma`, `Pocion`, `Inventario`, `CapacidadExcedidaException` |
| `mundo` | `Equipo`, `Mazmorra`, `RegistroCombate`, `Mapa`, `EquipoLlenoException` |
| `app` | `Main` |

El diagrama de clases está en `docs/diagrama_clases.png`. Su fuente es `docs/diagrama_clases.dot`, que se puede regenerar con Graphviz.

## Fórmulas de ataque

| Clase | Fórmula |
|---|---|
| Guerrero | `fuerza + 2 × nivel` |
| Mago | `2 × poderMagico + nivel`. Gasta 10 de maná; sin maná suficiente el ataque es 0 |
| Arquero | `punteria + nivel`. Gasta 1 flecha; sin flechas el ataque es 0 |
| Orco *(diseño propio)* | `furia + nivel` |
| Dragon *(diseño propio)* | `2 × fuego + nivel`. Por la fórmula y por sus valores, pega más que el Orco (41 contra 15 en el Main) |

Si un personaje tiene un **arma equipada**, `atacar()` le suma el `danoBase` del arma como bono. La fórmula de `calcularAtaque()` no cambia.

## Método sobrecargado (R6)

- `Personaje.atacar(Personaje)` y `Personaje.atacar(Personaje, int bonus)`.
- `Inventario.agregar(Objeto)` e `Inventario.agregar(List<Objeto>)`.

Los dos están señalados en el Javadoc y con una nota en el diagrama UML.

---

# Sección I. Análisis de la problemática

## a) Clasificación de términos

| Término | Clase / Atributo / Método | Justificación (si es ambiguo) |
|---|---|---|
| Jugador | Clase (no se implementa) | Es ambiguo. Es la persona real que controla un Personaje, un actor externo. El sistema no guarda datos ni comportamiento del jugador, así que no se implementa. |
| Nombre | Atributo | |
| Daño | Atributo **y** método | Es ambiguo. Es atributo en `Arma.danoBase` y en `RegistroCombate.dano`, y es comportamiento en `recibirDano(int)`. |
| Equipo | Clase | |
| Poción | Clase | |
| Mazmorra | Clase | |
| Fuerza | Atributo | |
| Historial | Atributo | Es ambiguo. Es un atributo de `Mazmorra` (una lista), pero cada elemento es un objeto de la clase `RegistroCombate`, porque guarda varios datos: atacante, objetivo y daño. |
| Enemigo | Clase (no se implementa) | Es ambiguo. En el análisis es una clase, pero Orco y Dragon no comparten nada que no tenga ya `Personaje`, así que en el diseño heredan directo de `Personaje` (ver inciso b). |
| Capacidad | Atributo | Es ambiguo. El enunciado no dice de qué es la capacidad: puede ser la capacidad de peso del Inventario o la capacidad del Equipo (hasta 3 personajes). La interpreté como la del Inventario (`capacidadMaxima`). Lo del equipo quedó como una constante (`MAX_MIEMBROS = 3`). |

### Correcciones respecto a mi respuesta original del examen

| Término | Lo que respondí | Corrección y por qué |
|---|---|---|
| Daño | Solo atributo. Al principio también lo había considerado método, pero lo borré. | Es **atributo y método**. Aparece como dato (`danoBase`, el daño de cada registro) y como acción (`recibirDano`). Mi primera idea era la correcta. |
| Jugador | Clase, sin marcarlo como ambiguo. No lo pensaba implementar. | Lo marco como **ambiguo**: es una clase en el análisis, pero no se implementa porque es el usuario externo. |
| Enemigo | Clase, aunque no la pensaba implementar. | Lo marco como **ambiguo** y explico por qué no se implementa: no agrega nada a `Personaje`. |
| Historial | No lo había marcado como ambiguo. | Lo marco como **ambiguo**: es un atributo de Mazmorra, pero sus elementos son objetos de la clase `RegistroCombate`. |
| Capacidad | Ambiguo. | Lo mantengo: no se sabe si es la capacidad del inventario o la del equipo. |

## b) Jerarquía entre Personaje y Enemigo

**Sí propongo una jerarquía, con `Personaje` como superclase abstracta de todos**, héroes y enemigos:

```
Personaje (abstracta)
├── Heroe (abstracta): inventario, arma, equipo
│   ├── Guerrero
│   ├── Mago
│   └── Arquero
├── Orco
└── Dragon
```

- **Criterio de herencia ("es-un"):** el Guerrero *es un* personaje del juego y el Orco también *es un* personaje (no jugable). Todos tienen nombre, vida actual, vida máxima y nivel, y todos pueden atacar y recibir daño. Ese código va una sola vez en `Personaje`.
- **Por qué no hay una clase `Enemigo`:** el Orco y el Dragón no comparten nada que no tenga ya `Personaje`, así que una clase `Enemigo` quedaría vacía y no aportaría nada.
- **Por qué sí existe `Heroe`:** el enunciado dice que los enemigos **no tienen inventario ni equipo**. Si el inventario estuviera en `Personaje`, el Orco y el Dragón lo heredarían, lo cual contradice el enunciado y rompe el principio de Liskov. Por eso lo que solo tienen los jugables (inventario, arma y equipo) va en `Heroe`.
- **Ventajas:**
  - `Equipo` solo acepta `Heroe`, así que **el compilador** impide que un enemigo entre a un equipo.
  - La mazmorra trabaja con el tipo base `Personaje` (`atacante.atacar(objetivo)`), así que un héroe ataca a un enemigo y viceversa **sin `instanceof` ni casting**. Eso es polimorfismo.

**Elementos abstractos:**

- La clase `Personaje` y su método abstracto `calcularAtaque()`.
- La clase `Heroe`. No se instancia, porque no existe un "héroe genérico".
- La clase `Objeto` y su método abstracto `usar(Heroe)`.

`usar` recibe un `Heroe` y no un `Personaje` porque solo los héroes tienen inventario.

> **Corrección respecto a mi análisis original:** en el examen propuse `Personaje` como superclase de héroes y enemigos, sin clase `Enemigo`, y esa decisión se mantiene. Lo que no había considerado era la clase `Heroe`. En el análisis todavía no había bajado el diseño a detalle (inventario, equipo, historial). Al implementarlo noté que, sin `Heroe`, los enemigos heredarían el inventario y el equipo, así que la agregué.

## c) Ambigüedad del enunciado

**Ambigüedad principal (la que identifiqué en el examen):** el enunciado dice que, cuando un personaje es eliminado, *"los objetos que contenía caen al suelo del mapa"*. Hay varias cosas que no explica:

- qué es el mapa (en ninguna otra parte se menciona);
- si los objetos se pueden volver a recoger;
- qué pasa con el inventario.

**Interpretación:**

- El mapa es una clase `Mapa` con una lista de objetos en el suelo.
- Los objetos **siguen existiendo** al caer.
- El inventario **deja de existir**.
- Recoger objetos del suelo quedó fuera del alcance, porque el enunciado no lo pide.

**Cómo afecta el diseño:**

- Aparece la clase `Mapa`, que no estaba en la lista de términos.
- **Inventario–Objeto es agregación**, porque los objetos sobreviven al inventario.
- **Heroe–Inventario es composición**, porque el inventario muere con el héroe.
- Cada héroe necesita una referencia al `Mapa` para saber dónde tirar sus objetos.
- Cuando la vida llega a 0, `recibirDano()` llama a `alMorir()`. `Heroe` sobrescribe ese método para pasar los objetos al `Mapa` y dejar el inventario en `null`.

**Otras ambigüedades que identifiqué al revisar el examen** (no las había considerado al principio):

- **"Eliminado definitivamente" no dice cuándo pasa.** Lo interpreté como vida = 0, sin resurrección. Por eso `curar()` no tiene efecto en un personaje muerto.
- **No se dice qué significa "usar" un arma.** La interpreté como *equiparla*: no se consume y suma su `danoBase` al ataque.
- **No se dice el orden de los turnos en la mazmorra.** En cada ronda atacan primero los héroes vivos y después los enemigos vivos. Cada uno ataca al primer rival vivo.
- **"Cambiar de equipo" no dice qué pasa con el equipo anterior.** Al agregarlo a otro equipo, el personaje sale automáticamente del anterior.

---

# Sección II. Diseño (diagrama de clases UML)

![Diagrama de clases](docs/ExamenPOO.drawio.svg)

**Relaciones del diagrama:**

| Tipo | Dónde | Multiplicidad |
|---|---|---|
| Herencia | `Heroe`, `Orco`, `Dragon` → `Personaje`; `Guerrero`, `Mago`, `Arquero` → `Heroe`; `Arma`, `Pocion` → `Objeto` | — |
| Composición | `Heroe` ◆— `Inventario` | 1 — 1 |
| Composición | `Mazmorra` ◆— `RegistroCombate` | 1 — 0..* |
| Agregación | `Inventario` ◇— `Objeto` | 1 — 0..* |
| Agregación | `Equipo` ◇— `Heroe` | 0..1 — 0..3 |
| Agregación | `Mapa` ◇— `Objeto` (suelo) | 1 — 0..* |
| Asociación | `Mazmorra` → `Equipo` | 0..1 — 1 |
| Asociación | `Mazmorra` → `Personaje` (enemigos) | 0..1 — 1..* |

**¿Por qué es agregación entre Inventario y Objeto, y no composición?** Porque los objetos **siguen existiendo** cuando el inventario desaparece: caen al suelo del mapa y otro personaje podría recogerlos. En una composición, las partes mueren con el todo. Aquí no pasa eso, así que es agregación.

En cambio, **Heroe–Inventario sí es composición:** el héroe crea su propio inventario con `new Inventario(...)` en su constructor, no lo recibe de fuera, y el inventario deja de existir cuando el héroe muere.

**Equipo–Heroe es agregación** porque, al disolverse el equipo, los héroes siguen existiendo.

## Capturas de ejecución

### 1. Creación de personajes e inventarios
![Creación de personajes e inventarios](docs/capturas/image-6.png)

### 2. Formación del equipo
![Formación del equipo](docs/capturas/image-7.png)

### 3. Combate en la mazmorra
![Combate en la mazmorra](docs/capturas/image-2.png)

### 4. Personajes eliminados y objetos en el suelo
![Personajes eliminados y objetos en el suelo](docs/capturas/image-3.png)

### 5. Después de la mazmorra
![Después de la mazmorra](docs/capturas/image-4.png)

### 6. Historial de combates
![Historial de combates](docs/capturas/image-5.png)

## Capturas de Test

### 1. Test de equipos
![EquipoMazmorra](docs/capturas/EquipoMazmorra.png)

### 2. Test de inventario
![InventarioTest](docs/capturas/InventarioTest.png)

### 3. Test de personaje
![PersonajeTest](docs/capturas/PersonajeTest.png)
