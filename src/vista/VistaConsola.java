package vista;

import java.util.Scanner;
import modelo.JuegoBuscaminas;
import modelo.Jugador;
import modelo.Tablero;

public class VistaConsola {
    private final Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    public void mostrarBienvenida() {
        System.out.println("============================================================");
        System.out.println("        BUSCAMINAS EN CONSOLA (2 NIVELES) - POO UPS");
        System.out.println("============================================================");
        System.out.println("Leyenda: [.] Oculta | [V] Vacia | [1-8] Minas cerca | [M] Marcada | [X] Mina");
        System.out.println("Reglas: Nivel 1 pierde al explotar 1 mina; Nivel 2 pierde al explotar 2 minas.");
    }

    public boolean preguntarCargarPartida() {
        System.out.print("Desea cargar una partida guardada? (S/N): ");
        String resp = scanner.nextLine().trim().toUpperCase();
        return resp.equals("S") || resp.equals("SI");
    }

    public String solicitarNombreJugador() {
        System.out.print("Ingrese el nombre del jugador: ");
        String nombre = scanner.nextLine().trim();
        return nombre.isEmpty() ? "Jugador" : nombre;
    }

    public void mostrarDosTableros(JuegoBuscaminas juego) {
        Tablero n1 = juego.getTableroNivel1();
        Tablero n2 = juego.getTableroNivel2();
        Jugador jugador = juego.getJugador();

        System.out.println("\nJugador: " + (jugador != null ? jugador.getNombre() : "Jugador")
                + " | Nivel actual: " + juego.getNivelActual()
                + " | Minas explotadas N2: " + juego.getMinasExplotadasNivel2() + "/2");

        System.out.println("   N1   1  2  3  4  5  6  7  8  9 10          N2   1  2  3  4  5  6  7  8  9 10");
        System.out.println("      +------------------------------             +------------------------------");

        for (int fila = 0; fila < Tablero.TAMANO; fila++) {
            char letraFila = (char) ('A' + fila);

            System.out.print("   " + letraFila + "  |");
            for (int col = 0; col < Tablero.TAMANO; col++) {
                String simbolo = n1.getCasilla(fila, col).obtenerSimbolo(false);
                System.out.printf("%-3s", simbolo);
            }

            System.out.print("          " + letraFila + "  |");
            for (int col = 0; col < Tablero.TAMANO; col++) {
                String simbolo = n2.getCasilla(fila, col).obtenerSimbolo(false);
                System.out.printf("%-3s", simbolo);
            }
            System.out.println();
        }
    }

    public void mostrarMenuAcciones() {
        System.out.println("\nOpciones:");
        System.out.println("1. Descubrir casilla (ej. nivel 1, A5)");
        System.out.println("2. Marcar/Desmarcar mina (ej. nivel 2, B3)");
        System.out.println("3. Guardar partida");
        System.out.println("4. Salir");
        System.out.println("Seleccione una opcion: ");
    }

    public int leerOpcionMenu() {
        String entrada = scanner.nextLine().trim();
        return Integer.parseInt(entrada);
    }

    public int solicitarNivel() {
        System.out.print("Seleccione el nivel (1 o 2): ");
        String entrada = scanner.nextLine().trim();
        return Integer.parseInt(entrada);
    }

    public String solicitarCoordenada() {
        System.out.print("Ingrese coordenada (Fila A-J y Columna 1-10, ej. A5): ");
        return scanner.nextLine().trim().toUpperCase();
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(">> " + mensaje);
    }

    public void mostrarError(String error) {
        System.out.println("[ERROR] " + error);
    }
}