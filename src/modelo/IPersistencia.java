package modelo;

import java.io.IOException;

/**
 * Interfaz que define el contrato para la persistencia de datos del juego.
 */
public interface IPersistencia {
    void guardarPartida(Tablero tablero, Jugador jugador, String rutaArchivo) throws IOException;
    Object[] cargarPartida(String rutaArchivo) throws IOException, ClassNotFoundException;
}