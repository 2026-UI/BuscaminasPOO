package excepciones;

/**
 * Excepción personalizada que se lanza cuando el jugador intenta
 * descubrir o marcar una casilla que ya fue revelada previamente.
 */
public class CasillaYaDescubiertaException extends Exception {
    private static final long serialVersionUID = 1L;

    public CasillaYaDescubiertaException(String mensaje) {
        super(mensaje);
    }
}