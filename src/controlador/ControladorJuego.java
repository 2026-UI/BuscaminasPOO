package controlador;

import java.io.IOException;
import excepciones.CasillaYaDescubiertaException;
import modelo.JuegoBuscaminas;
import modelo.Jugador;
import modelo.Tablero;
import vista.VistaConsola;

public class ControladorJuego {
    private static final String ARCHIVO_GUARDADO = "partida_buscaminas.dat";

    private final VistaConsola vista;
    private JuegoBuscaminas juego;

    public ControladorJuego(VistaConsola vista) {
        this.vista = vista;
    }

    public void iniciarJuego() {
        vista.mostrarBienvenida();

        if (vista.preguntarCargarPartida()) {
            try {
                juego = JuegoBuscaminas.cargarEstado(ARCHIVO_GUARDADO);
                vista.mostrarMensaje("Partida cargada correctamente desde " + ARCHIVO_GUARDADO);
            } catch (IOException | ClassNotFoundException e) {
                vista.mostrarError("No se pudo cargar la partida (" + e.getMessage() + "). Se iniciara una nueva.");
                crearNuevaPartida();
            }
        } else {
            crearNuevaPartida();
        }

        cicloPrincipal();
    }

    private void crearNuevaPartida() {
        String nombre = vista.solicitarNombreJugador();
        Jugador jugador = new Jugador(nombre);
        this.juego = new JuegoBuscaminas(jugador);
    }

    private void cicloPrincipal() {
        boolean salir = false;

        while (!salir && !juego.isDerrota() && !juego.isVictoria()) {
            vista.mostrarDosTableros(juego);
            vista.mostrarMenuAcciones();

            try {
                int opcion = leerEnteroMenu();
                switch (opcion) {
                    case 1:
                        manejarDescubrir();
                        break;
                    case 2:
                        manejarMarcar();
                        break;
                    case 3:
                        manejarGuardar();
                        break;
                    case 4:
                        salir = true;
                        vista.mostrarMensaje("Saliendo del juego...");
                        break;
                    default:
                        vista.mostrarError("Opcion invalida. Elija entre 1 y 4.");
                        break;
                }
            } catch (NumberFormatException e) {
                vista.mostrarError("Debe ingresar un numero valido.");
            }
        }

        if (juego.isDerrota()) {
            vista.mostrarDosTableros(juego);
            if (juego.getNivelActual() == 1) {
                vista.mostrarMensaje("¡BOOM! Pisaste una mina en el Nivel 1. Fin del juego.");
            } else {
                vista.mostrarMensaje("¡BOOM! Explotaste 2 minas en el Nivel 2. Fin del juego.");
            }
        } else if (juego.isVictoria()) {
            vista.mostrarDosTableros(juego);
            vista.mostrarMensaje("¡Felicidades! Completaste ambos niveles sin perder.");
        }
    }

    private int leerEnteroMenu() {
        return vista.leerOpcionMenu();
    }

    private void manejarDescubrir() {
        try {
            int nivel = validarNivel(vista.solicitarNivel());
            int[] coords = convertirCoordenada(vista.solicitarCoordenada());
            boolean explotoMina = juego.descubrir(nivel, coords[0], coords[1]);

            if (explotoMina) {
                if (nivel == 2 && !juego.isDerrota()) {
                    vista.mostrarMensaje("¡Cuidado! Explotaste 1 mina en Nivel 2 ("
                            + juego.getMinasExplotadasNivel2() + "/2). El juego continua.");
                }
            } else {
                vista.mostrarMensaje("Casilla descubierta en Nivel " + nivel + ".");
            }
        } catch (NumberFormatException e) {
            vista.mostrarError("Entrada numerica invalida.");
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException | CasillaYaDescubiertaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void manejarMarcar() {
        try {
            int nivel = validarNivel(vista.solicitarNivel());
            int[] coords = convertirCoordenada(vista.solicitarCoordenada());
            juego.alternarMarca(nivel, coords[0], coords[1]);
            vista.mostrarMensaje("Marca actualizada en Nivel " + nivel + ".");
        } catch (NumberFormatException e) {
            vista.mostrarError("Entrada numerica invalida.");
        } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException | CasillaYaDescubiertaException e) {
            vista.mostrarError(e.getMessage());
        }
    }

    private void manejarGuardar() {
        try {
            JuegoBuscaminas.guardarEstado(juego, ARCHIVO_GUARDADO);
            vista.mostrarMensaje("Partida guardada exitosamente en " + ARCHIVO_GUARDADO);
        } catch (IOException e) {
            vista.mostrarError("Error al guardar partida: " + e.getMessage());
        }
    }

    private int validarNivel(int nivel) {
        if (nivel != 1 && nivel != 2) {
            throw new IllegalArgumentException("El nivel debe ser 1 o 2.");
        }
        return nivel;
    }

    private int[] convertirCoordenada(String coord) {
        if (coord == null || coord.length() < 2 || coord.length() > 3) {
            throw new IllegalArgumentException("Coordenada fuera del rango 10x10.");
        }
        char filaChar = coord.charAt(0);
        int fila = filaChar - 'A';
        int col = Integer.parseInt(coord.substring(1)) - 1;

        if (fila < 0 || fila >= Tablero.TAMANO || col < 0 || col >= Tablero.TAMANO) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del rango 10x10.");
        }
        return new int[]{fila, col};
    }
}