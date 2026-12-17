package modelo;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import excepciones.CasillaYaDescubiertaException;

public class JuegoBuscaminas implements Serializable {
    private static final long serialVersionUID = 1L;
    private static final int MAX_MINAS_EXPLOTADAS_N2 = 2;

    private Tablero tableroNivel1;
    private Tablero tableroNivel2;
    private int minasExplotadasNivel2;
    private int nivelActual;
    private boolean derrota;
    private boolean victoria;
    private Jugador jugador;

    public JuegoBuscaminas(Jugador jugador) {
        this.jugador = jugador;
        this.tableroNivel1 = new Tablero();
        this.tableroNivel2 = new Tablero();
        this.minasExplotadasNivel2 = 0;
        this.nivelActual = 1;
        this.derrota = false;
        this.victoria = false;
    }

    public Tablero getTablero(int nivel) {
        if (nivel == 1) return tableroNivel1;
        if (nivel == 2) return tableroNivel2;
        throw new IllegalArgumentException("Nivel inválido. Use 1 o 2.");
    }

    public Tablero getTableroNivel1() { return tableroNivel1; }
    public Tablero getTableroNivel2() { return tableroNivel2; }
    public int getMinasExplotadasNivel2() { return minasExplotadasNivel2; }
    public int getNivelActual() { return nivelActual; }
    public boolean isDerrota() { return derrota; }
    public boolean isVictoria() { return victoria; }
    public Jugador getJugador() { return jugador; }

    public boolean descubrir(int nivel, int fila, int col) throws CasillaYaDescubiertaException {
        this.nivelActual = nivel;
        Tablero tablero = getTablero(nivel);
        tablero.descubrirCasilla(fila, col);
        boolean esMina = tablero.getCasilla(fila, col).esMina();

        if (esMina) {
            if (nivel == 1) {
                derrota = true;
            } else {
                minasExplotadasNivel2++;
                if (minasExplotadasNivel2 >= MAX_MINAS_EXPLOTADAS_N2) {
                    derrota = true;
                }
            }
        } else {
            verificarVictoriaGlobal();
        }
        return esMina;
    }

    public void alternarMarca(int nivel, int fila, int col) throws CasillaYaDescubiertaException {
        this.nivelActual = nivel;
        Casilla casilla = getTablero(nivel).getCasilla(fila, col);
        if (casilla.isDescubierta()) {
            throw new CasillaYaDescubiertaException("No se puede marcar una casilla ya descubierta.");
        }
        casilla.alternarMarca();
    }

    private boolean tableroCompletado(Tablero tablero) {
        for (int i = 0; i < Tablero.TAMANO; i++) {
            for (int j = 0; j < Tablero.TAMANO; j++) {
                Casilla c = tablero.getCasilla(i, j);
                if (!c.esMina() && !c.isDescubierta()) {
                    return false;
                }
            }
        }
        return true;
    }

    public void verificarVictoriaGlobal() {
        if (!derrota && tableroCompletado(tableroNivel1) && tableroCompletado(tableroNivel2)) {
            victoria = true;
        }
    }

    public static void guardarEstado(JuegoBuscaminas juego, String archivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(juego);
        }
    }

    public static JuegoBuscaminas cargarEstado(String archivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            return (JuegoBuscaminas) ois.readObject();
        }
    }
}