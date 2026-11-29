# Inazuma Eleven TCG

Backend de un juego de cartas táctico por turnos simultáneos basado en el universo de *Inazuma Eleven*.

El proyecto está diseñado como un **monolito modular** con un motor de juego desacoplado en Java puro,
pensado para integrar y practicar conceptos de sistemas distribuidos, comunicación en tiempo real,
control de concurrencia y arquitectura limpia.

> **Estado actual**: En fase inicial de diseño y configuración del entorno.

## Concepto del juego
- **Campo en 3 zonas**
- **Turnos simultáneos**: Ambos jugadores eligen su acción y el servidor resuelve el duelo.
- **Información oculta**: El servidor proyecta vistas específicas por jugador para no exponer la mano del rival.

## Stack Tecnológico (Planificado)
- **Core**: Java, Spring Boot
- **Persistencia**: PostgreSQL
- **Tiempo Real**: Websockets (STOMP) + Redis Pub/Sub

## Documentación
[Ver documentación](docs/)