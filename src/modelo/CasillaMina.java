package modelo;

/**
 * Representa una casilla que contiene una mina ('X').
 */
public class CasillaMina extends Casilla {
    private static final long serialVersionUID = 1L;

    @Override
    public boolean esMina() {
        return true;
    }

    @Override
    public String obtenerSimbolo(boolean mostrarOcultas) {
        if (isDescubierta() || mostrarOcultas) {
            return "X";
        }
        return isMarcada() ? "M" : ".";
    }
}