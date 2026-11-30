# BuscaminasPOO

Implementación del juego **Buscaminas** en Java aplicando Programación Orientada a Objetos (POO), manejo de excepciones, persistencia de datos y pruebas unitarias.

## Estructura del proyecto

* `src/main/Principal.java`: Punto de entrada de la aplicación.
* `src/modelo/`: Clases principales del dominio del juego (`Tablero`, `Jugador`, `Casilla`, `CasillaMina`, `CasillaVacia` e `IPersistencia`).
* `src/controlador/ControladorJuego.java`: Coordina el flujo de la partida y las acciones del juego.
* `src/vista/VistaConsola.java`: Interfaz de interacción en consola con el usuario.
* `src/excepciones/CasillaYaDescubiertaException.java`: Excepción personalizada para intentos de descubrir una casilla ya revelada.
* `src/test/TableroTest.java`: Pruebas unitarias sobre la lógica del tablero.
* `partida_buscaminas.dat`: Archivo de persistencia para guardar/cargar el estado de la partida.

## Requisitos y ejecución

1. Abrir el proyecto en **Eclipse IDE** (o compilar desde consola con JDK).
2. Ejecutar la clase `Principal.java`.
3. Para ejecutar las pruebas, correr `TableroTest.java` con JUnit desde el IDE.
