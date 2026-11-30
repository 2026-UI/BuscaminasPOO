package modelo;

import java.io.Serializable;

/**
 * Clase base abstracta que representa una celda genérica del tablero.
 * Implementa Serializable para permitir el guardado binario del estado.
 */
public abstract class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private boolean descubierta;
    private boolean marcada;

    public Casilla() {
        this.descubierta = false;
        this.marcada = false;
    }

    public boolean isDescubierta() {
        return descubierta;
    }

    public void setDescubierta(boolean descubierta) {
        this.descubierta = descubierta;
    }

    public boolean isMarcada() {
        return marcada;
    }

    public void alternarMarca() {
        if (!descubierta) {
            this.marcada = !this.marcada;
        }
    }

    /**
     * Método polimórfico para determinar si la casilla contiene una mina.
     */
    public abstract boolean esMina();

    /**
     * Método polimórfico que devuelve el símbolo visual en consola.
     */
    public abstract String obtenerSimbolo(boolean mostrarOcultas);
}