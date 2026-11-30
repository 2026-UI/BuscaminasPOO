package modelo;

/**
 * Representa una casilla segura ('V' si no tiene minas alrededor, o el número de minas adyacentes).
 */
public class CasillaVacia extends Casilla {
    private static final long serialVersionUID = 1L;
    private int minasAlrededor;

    public CasillaVacia() {
        super();
        this.minasAlrededor = 0;
    }

    public int getMinasAlrededor() {
        return minasAlrededor;
    }

    public void setMinasAlrededor(int minasAlrededor) {
        this.minasAlrededor = minasAlrededor;
    }

    @Override
    public boolean esMina() {
        return false;
    }

    @Override
    public String obtenerSimbolo(boolean mostrarOcultas) {
        if (isDescubierta()) {
            return (minasAlrededor == 0) ? "V" : String.valueOf(minasAlrededor);
        }
        return isMarcada() ? "M" : ".";
    }
}