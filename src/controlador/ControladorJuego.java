package controlador;

import excepciones.CasillaYaDescubiertaException;
import modelo.Jugador;
import modelo.Tablero;
import vista.VistaConsola;

import java.io.IOException;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Controlador que coordina la interacción entre VistaConsola y el Modelo (Tablero y Jugador).
 */
public class ControladorJuego {
    private Tablero tablero;
    private Jugador jugador;
    private VistaConsola vista;
    private Scanner scanner;
    private static final String ARCHIVO_GUARDADO = "partida_buscaminas.dat";

    public ControladorJuego(VistaConsola vista) {
        this.vista = vista;
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        vista.mostrarBienvenida();
        configurarPartidaInicial();

        while (!tablero.isJuegoTerminado()) {
            vista.mostrarTablero(tablero, jugador, false);
            vista.mostrarMenuAcciones();

            try {
                int opcion = scanner.nextInt();
                scanner.nextLine(); // Limpiar buffer

                switch (opcion) {
                    case 1:
                        procesarCoordenada(true);
                        break;
                    case 2:
                        procesarCoordenada(false);
                        break;
                    case 3:
                        tablero.guardarPartida(tablero, jugador, ARCHIVO_GUARDADO);
                        vista.mostrarMensaje("Partida guardada exitosamente en " + ARCHIVO_GUARDADO);
                        break;
                    case 4:
                        vista.mostrarMensaje("Saliendo del juego...");
                        return;
                    default:
                        vista.mostrarError("Opción no válida. Elija entre 1 y 4.");
                }
            } catch (InputMismatchException e) {
                vista.mostrarError("Entrada inválida: Debe ingresar un número entero para el menú.");
                scanner.nextLine(); // Limpiar entrada errónea
            } catch (IOException e) {
                vista.mostrarError("Error al guardar el archivo: " + e.getMessage());
            }
        }

        // Mostrar resultado final con todas las minas descubiertas
        vista.mostrarTablero(tablero, jugador, true);
        if (tablero.isVictoria()) {
            vista.mostrarMensaje("¡FELICIDADES " + jugador.getNombre() + "! Has descubierto todas las casillas seguras.");
        } else {
            vista.mostrarMensaje("¡BOOM! Pisaste una mina. Fin del juego.");
        }
    }

    private void configurarPartidaInicial() {
        System.out.print("¿Desea cargar una partida guardada? (S/N): ");
        String resp = scanner.nextLine().trim().toUpperCase();

        if (resp.equals("S")) {
            try {
                Tablero temp = new Tablero();
                Object[] datos = temp.cargarPartida(ARCHIVO_GUARDADO);
                this.tablero = (Tablero) datos[0];
                this.jugador = (Jugador) datos[1];
                vista.mostrarMensaje("Partida cargada correctamente.");
                return;
            } catch (Exception e) {
                vista.mostrarError("No se pudo cargar partida previa (" + e.getMessage() + "). Iniciando nueva.");
            }
        }

        System.out.print("Ingrese el nombre del jugador: ");
        String nombre = scanner.nextLine().trim();
        this.jugador = new Jugador(nombre.isEmpty() ? "Jugador1" : nombre);
        this.tablero = new Tablero();
    }

    private void procesarCoordenada(boolean descubrir) {
        System.out.print("Ingrese coordenada (Fila A-J y Columna 1-10, ej. A5): ");
        String entrada = scanner.nextLine().trim().toUpperCase();

        try {
            if (entrada.length() < 2 || entrada.length() > 3) {
                throw new IllegalArgumentException("Formato incorrecto. Use formato letra+número (ej. A5, J10).");
            }

            char letraFila = entrada.charAt(0);
            int fila = letraFila - 'A';
            int columna = Integer.parseInt(entrada.substring(1)) - 1;

            if (descubrir) {
                tablero.descubrirCasilla(fila, columna);
                jugador.incrementarMovimientos();
            } else {
                tablero.marcarCasilla(fila, columna);
                vista.mostrarMensaje("Marca actualizada en " + entrada);
            }

        } catch (NumberFormatException e) {
            vista.mostrarError("La columna debe ser un número válido entre 1 y 10.");
        } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException | CasillaYaDescubiertaException e) {
            vista.mostrarError(e.getMessage());
        }
    }
}