# Reglas del juego
Las partidas se juegan por **turnos simultáneos**: ambos jugadores eligen su acción en secreto y el servidor resuelve el enfrentamiento cuando recibe ambas decisiones.

* **Condición de victoria:** Gana el primero en anotar **3 goles** o quien tenga más goles al finalizar el **turno 20**.
* **Empate al turno 20:** La partida termina en empate si ambos jugadores tienen los mismos goles.
* **Saque inicial:** Se sortea quién empieza con la posesión en la **Zona Media**.

## Equipo, porteros y mano
En cada turno, el jugador debe elegir **con qué jugador** actúa y **qué acción** realiza:
- **Acciones básicas (fijas)**: `Pasar`, `Regatear`, `Tirar`, `Vaselina`, `Defender`, `Interceptar` y `Parar` están siempre disponibles y no requieren ninguna carta en la mano.
- **Jugadores de campo y supertécnicas (en mano)**:
  - Para cualquier acción de campo, se debe elegir uno de los jugadores disponibles en la mano.
  - Para ejecutar una acción con **supertécnica**, es obligatorio tener la carta de esa supertécnica en la mano.
  - *Simplificación v1*: Las cartas **no se descartan** al usarse ni existe robo de mazo. La mano inicial permanece fija durante toda la partida.
  - **Porteros (fijos)**: Para las acciones de `Parada` y `Parada con supertécnica`, solo se puede elegir entre los **2 porteros fijos** asignados al equipo.
  Estos están siempre disponibles en la Zona Defensiva y no forman parte de la mano de jugadores de campo.

## Campo y transacciones
El campo se divide en 3 zonas físicas. Cada zona se nombra desde la perspectiva del jugador:

```mermaid
flowchart LR
    A[Zona Defensiva J1 / Ataque J2] <--> B[Zona media] <--> C[Zona Ataque J1 / Defensiva J2]
```

> [!NOTE]
> La zona es relativa a cada jugador: la Zona de Ataque del Jugador 1 es la Zona Defensiva del Jugador 2.

### Acciones disponibles
Con posesión (Atacante)
- **Zona defensiva y Media**: `Pasar`, `Regatear`, `Regate con supertécnica`
- **Zona de ataque**: `Tirar`, `Vaselina`, `Tiro con supertécnica`

Sin posesión (Defensor)
- **Zona de ataque y media**: `Interceptar`, `Defender`, `Defender con supertécnica`.
- **Zona defensiva**: `Parada`, `Parada con supertécnica`.

### Movimiento del balón
- **Atacante gana en Zona Defensiva**: Mantiene posesión y avanza a `Zona Media`
- **Atacante gana en Zona Media**: Avanza a `Zona de ataque`
- **Atacante gana en Zona de Ataque**: `GOL`, el balón vuelve a `Zona Media` con posesión para el jugador que encajó.
- **Defensor gana en cualquier Zona**: Cambia la posesión. El nuevo atacante empieza en esa misma zona física
- **Empate de poder en un duelo**: Gana el `defensor`.

## Afinidades
Cada jugador y supertécnica tiene una afinidad. Tener ventaja de afinidad otorga x1.2 a la potencia total.

```mermaid
flowchart LR
    Viento --> Montaña
    Montaña --> Fuego
    Fuego --> Bosque
    Bosque --> Viento
```

## Cálculo de poder
```
Poder total = (Base + Potencia técnica + Bonos fijos) * Multiplicadores
```

### 1. Base (por acción)
Se calcula ponderando las estadísticas del jugador

| Tipo acción | Estadística principal | Estadística secundaria | Valor |
| --- | --- | --- | --- |
| Tiro normal | 80% Tiro | 10% Control | 10% |
| Vaselina | 70% Control | 20% Tiro | 10% |
| Tiro con supertécnica | 80% Tiro | 10% Aguante | 10% |
| Regate normal | 80% Físico | 10% Control | 10% |
| Regate con supertécnica | 70% Físico | 10% Control + 10% Aguante| 10% |
| Defender | 80% Defensa | 10% Control | 10% |
| Defender con supertécnica | 70% Defensa | 10% Control + 10% Aguante | 10% |
| Parada | 80% Defensa | 10% Aguante | 10% |
| Parada con supertécnica | 80% Defensa | 10% Físico | 10% |

### 2. Bonos fijos
- **+20 puntos** si la afinidad de la supertécnica coincide con la afinidad del jugador (STAB)

### 3. Multiplicadores
- **x1.2** por ventaja de afinidad frente al rival.
- **1.1** por lectura táctica.
  - `Interceptar` contra `Pasar`.
  - `Defender` contra `Regatear`.
- **x1.5** por golpe crítico (5% de probabilidad).

## Ejemplos de turno
### 1: Duelo en Zona Media
1. Estado: Turno 1, Zona Media, posesión de J1
2. **Acciones**:
   - J1 elige `Regate normal` con un jugador de Fuego (Base = 80).
   - J2 elige `Defender` con un jugador de Bosque (Base = 85).
3. **Cálculo**:
  - J1 tiene ventaja de afinidad (Fuego > Bosque):  `80 * 1.2 = 96`.
  - J2 tiene ventaja por lectura táctica (Defender -> Regatear): `85 * 1.1 = 93.5`.
4. **Resolución**: `96 > 85`. Gana J1, el balón avanza a la `Zona de Ataque` de J1 (Zona defensiva J2).

### 2: Disparo en Zona de Ataque
1. Estado: Turno 2, Zona Ataque de J1.
2. **Acciones**:
   - J1 elige `Tiro con supertécnica` de Fuego con un jugador de Fuego (Base = 80, Técnica = 50).
   - J2 elige `Parada con supertécnica` de Montaña con un portero de montaña (Base = 85, Técnica = 40).
3. **Cálculo**:
  - J1 (misma afinidad técnica +20)  `(80 + 50 + 20) * 1.0 = 150`.
  - J2 (misma afinidad técnica +20, ventaja Montaña > Fuego x1.2): `(85 + 40 + 20)* 1.2 = 174`.
4. **Resolución**: `96 > 85`. Gana J1, el balón avanza a la `Zona de Ataque` de J1 (Zona defensiva J2)

## Fuera del alcance
- Energía PT y PE de los jugadores.
- Talentos pasivos y multiplicadores especiales, ejemplos:
  - *Ultratécnica*: x1.2 de potencia de supertécnicas a cambio de mayor consumo de PT.
  - *Mejor garantía*: x1.2 de potencia a todas las acciones a cambio de más consumo de energia PE.
- **Ciclo de mazo (descarte y robo)**: Descartar cartas tras usarlas y robar nuevas cartas del mazo en cada turno.
- **Fatiga de porteros**: Desgaste progresvio que reduce la potencia tras realizar varias acciones.
