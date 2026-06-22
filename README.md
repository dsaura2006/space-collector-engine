# Space Invaders - Motor de Juego (Simulación por consola)

Proyecto educativo: motor simplificado tipo Space Invaders implementado en Java. El objetivo es demostrar diseño orientado a objetos, uso de IA asistida para desarrollo y documentación UML.
**Estructura entregada**
- Clases Java: `Main`, `MotorJuego`, `EntidadJuego`, `NaveJugador`, `NaveEnemiga`, `Proyectil` ([src](src/)).

**Cómo compilar y ejecutar**
Usando Maven (recomendado, incluye tests):
```bash
mvn -B clean package
java -cp target/classes Main
```

**Diagrama de Clases (Mermaid)**
```mermaid
classDiagram
		EntidadJuego <|-- NaveJugador
		EntidadJuego <|-- NaveEnemiga
		EntidadJuego <|-- Proyectil

		class EntidadJuego {
			- int id
			- double x,y,width,height
			- double vx,vy
			- boolean alive
			+ update(MotorJuego)
			+ intersects(EntidadJuego)
		}
		class NaveJugador {
			- int lives
			- int score
			+ shoot(int): Proyectil
		}
		class NaveEnemiga {
			- double leftBound
			- double rightBound
			+ update(MotorJuego)
		}
		class Proyectil {
			- boolean fromPlayer
			+ update(MotorJuego)
		}
		class MotorJuego {
			- Estado estado
			- List~EntidadJuego~ entidades
			+ start(), pause(), resume(), gameOver()
			+ update(), pulsarAccion(), moverJugador()
			+ quickSave(): String
		}
```

**Diagrama de Casos de Uso (Mermaid)**
```mermaid
%% Actor Jugador interactúa con MotorJuego
actor Jugador
Jugador --> (Iniciar Partida)
Jugador --> (Pausar/Continuar)
Jugador --> (Mover y Disparar)
Jugador --> (Quick Save)
```

## Especificación de Casos de Uso

Nombre	CU-01 Iniciar Partida
Objetivo	Permitir al jugador iniciar una nueva partida.
Actor Principal	Jugador
Precondiciones	No existir una partida en ejecución (estado != RUNNING).
Flujo Principal	1. Jugador solicita iniciar partida.
Paso 2	MotorJuego cambia a estado RUNNING.
Paso 3	MotorJuego inicia bucle de actualización.
Flujos Alternativos	Si ya está en RUNNING, la petición es ignorada.
Postcondiciones	Motor en estado RUNNING; entidades comienzan a actualizarse.
Reglas de Negocio	No se puede iniciar una nueva partida si ya hay una en curso.

Nombre	CU-02 Disparar y Colisión
Objetivo	El jugador dispara y un proyectil puede destruir una nave enemiga.
Actor Principal	Jugador
Precondiciones	Partida iniciada; jugador activo.
Flujo Principal	1. Jugador pulsa acción de disparo.
Paso 2	MotorJuego crea un `Proyectil` desde la `NaveJugador`.
Paso 3	Bucle de actualización mueve el proyectil y detecta colisión con `NaveEnemiga`.
Paso 4	Si hay colisión, enemigo y proyectil mueren; jugador suma puntos.
Flujos Alternativos	Si el proyectil sale de los límites, se elimina sin efecto.
Postcondiciones	Entidad enemiga eliminada si hubo impacto; puntos actualizados.
Reglas de Negocio	Los proyectiles del jugador solo afectan a enemigos; al morir el jugador se termina la partida.

## Bitácora del Uso de IA

- Herramienta usada: ChatGPT/GPT-5 mini (asistente) para proponer estructura y snippets Java; yo actué como revisor y reduje el diseño cuando fue necesario.

- Prompts (ejemplos exactos usados durante desarrollo):

1) "Proponme un diseño OO en Java para un motor de Space Invaders con máximo 6 clases, y muestra el esqueleto de cada clase." 

2) "Genera el código Java para una clase MotorJuego que gestione el bucle, entidades, colisiones básicas y un método quickSave que devuelva estado en JSON." 

- Error de la IA y corrección: Inicialmente el modelo propuso más de 8 clases y separó el `SistemaPuntuacion` y `GestorEntradas` en clases propias. Requirí explícitamente el límite de 6 clases; consolidé puntuación y entrada dentro de `MotorJuego` y `NaveJugador` para cumplir la restricción.

- Reflexión crítica: La IA acelera el diseño y prototipado, pero tiende a sobre-diseñar. Requiere supervisión para evitar violar restricciones y para garantizar legibilidad y coherencia.

## Git y flujo sugerido

- Ramas: `main`, `develop`, `feature/motor-core`, `feature/avanzadas`, `feature/documentacion`.
- Ejemplos de commits (Conventional Commits):
	- `feat: add base EntidadJuego and NaveJugador classes`
	- `feat: implement MotorJuego core loop and collision detection`
	- `docs: add UML diagrams and use cases to README`

## Notas finales
- Este motor es una simulación textual; no hay interfaz gráfica. Los próximos pasos recomendados: añadir tests unitarios y crear PRs por feature hacia `develop`.

# space-collector-engine