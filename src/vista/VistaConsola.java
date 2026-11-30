package vista;

import modelo.Jugador;
import modelo.Tablero;

/**
 * Vista encargada exclusivamente de renderizar el tablero y mensajes en consola.
 * Se usan filas de A a J (10 filas) y columnas de 1 a 10 para completar el 10x10.
 */
public class VistaConsola {

    public void mostrarBienvenida() {
        System.out.println("==========================================");
        System.out.println("      BUSCAMINAS EN CONSOLA - POO UPS     ");
        System.out.println("==========================================");
        System.out.println("Leyenda: [.] Oculta | [V] Vacía | [1-8] Minas cerca | [M] Marcada | [X] Mina");
    }

    public void mostrarTablero(Tablero tablero, Jugador jugador, boolean revelarTodo) {
        System.out.println("\nJugador: " + jugador.getNombre() + " | Movimientos: " + jugador.getMovimientos());
        System.out.print("    ");
        for (int col = 1; col <= Tablero.TAMANO; col++) {
            System.out.printf("%-3d", col);
        }
        System.out.println("\n   +------------------------------");

        for (int fila = 0; fila < Tablero.TAMANO; fila++) {
            char letraFila = (char) ('A' + fila);
            System.out.print(" " + letraFila + " | ");
            for (int col = 0; col < Tablero.TAMANO; col++) {
                String simbolo = tablero.getCasilla(fila, col).obtenerSimbolo(revelarTodo);
                System.out.printf("%-3s", simbolo);
            }
            System.out.println();
        }
    }

    public void mostrarMenuAcciones() {
        System.out.println("\nOpciones:");
        System.out.println("1. Descubrir casilla (ej. A5)");
        System.out.println("2. Marcar/Desmarcar mina (ej. B3)");
        System.out.println("3. Guardar partida");
        System.out.println("4. Salir");
        System.out.print("Seleccione una opción: ");
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">> " + mensaje);
    }

    public void mostrarError(String error) {
        System.err.println("[ERROR] " + error);
    }
}