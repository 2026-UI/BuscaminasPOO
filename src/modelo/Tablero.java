package modelo;

import excepciones.CasillaYaDescubiertaException;
import java.io.*;
import java.util.Random;

/**
 * Gestiona la matriz de 10x10 casillas, la colocación aleatoria de 10 minas,
 * el descubrimiento en cascada y la persistencia binaria.
 */
public class Tablero implements Serializable, IPersistencia {
    private static final long serialVersionUID = 1L;
    public static final int TAMANO = 10;
    public static final int TOTAL_MINAS = 10;

    private Casilla[][] matriz;
    private boolean juegoTerminado;
    private boolean victoria;

    public Tablero() {
        this.matriz = new Casilla[TAMANO][TAMANO];
        this.juegoTerminado = false;
        this.victoria = false;
        inicializarTablero();
    }

    /**
     * Inicializa el tablero vacío, coloca las 10 minas aleatoriamente y calcula adyacencias.
     */
    public void inicializarTablero() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                matriz[i][j] = new CasillaVacia();
            }
        }
        colocarMinasAleatorias();
        calcularNumerosAdyacentes();
    }

    private void colocarMinasAleatorias() {
        Random random = new Random();
        int minasColocadas = 0;
        while (minasColocadas < TOTAL_MINAS) {
            int fila = random.nextInt(TAMANO);
            int col = random.nextInt(TAMANO);
            if (!matriz[fila][col].esMina()) {
                matriz[fila][col] = new CasillaMina();
                minasColocadas++;
            }
        }
    }

    private void calcularNumerosAdyacentes() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (!matriz[i][j].esMina()) {
                    int minas = contarMinasVecinas(i, j);
                    ((CasillaVacia) matriz[i][j]).setMinasAlrededor(minas);
                }
            }
        }
    }

    private int contarMinasVecinas(int fila, int col) {
        int contador = 0;
        for (int i = fila - 1; i <= fila + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (esCoordenadaValida(i, j) && matriz[i][j].esMina()) {
                    contador++;
                }
            }
        }
        return contador;
    }

    public boolean esCoordenadaValida(int fila, int col) {
        return fila >= 0 && fila < TAMANO && col >= 0 && col < TAMANO;
    }

    /**
     * Descubre una casilla y aplica recursividad si está vacía (0 minas vecinas).
     */
    public void descubrirCasilla(int fila, int col) throws CasillaYaDescubiertaException {
        if (!esCoordenadaValida(fila, col)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del rango 10x10.");
        }

        Casilla actual = matriz[fila][col];
        if (actual.isDescubierta()) {
            throw new CasillaYaDescubiertaException("La casilla seleccionada ya fue descubierta.");
        }
        if (actual.isMarcada()) {
            throw new CasillaYaDescubiertaException("La casilla está marcada con 'M'. Desmárcala primero.");
        }

        actual.setDescubierta(true);

        if (actual.esMina()) {
            this.juegoTerminado = true;
            this.victoria = false;
            return;
        }

        // Descubrimiento automático en cascada si no hay minas alrededor
        CasillaVacia vacia = (CasillaVacia) actual;
        if (vacia.getMinasAlrededor() == 0) {
            for (int i = fila - 1; i <= fila + 1; i++) {
                for (int j = col - 1; j <= col + 1; j++) {
                    if (esCoordenadaValida(i, j) && !matriz[i][j].isDescubierta() && !matriz[i][j].isMarcada()) {
                        descubrirCasilla(i, j);
                    }
                }
            }
        }

        verificarVictoria();
    }

    public void marcarCasilla(int fila, int col) throws CasillaYaDescubiertaException {
        if (!esCoordenadaValida(fila, col)) {
            throw new ArrayIndexOutOfBoundsException("Coordenada fuera del rango 10x10.");
        }
        if (matriz[fila][col].isDescubierta()) {
            throw new CasillaYaDescubiertaException("No puedes marcar una casilla que ya está descubierta.");
        }
        matriz[fila][col].alternarMarca();
    }

    private void verificarVictoria() {
        int descubiertas = 0;
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (!matriz[i][j].esMina() && matriz[i][j].isDescubierta()) {
                    descubiertas++;
                }
            }
        }
        if (descubiertas == (TAMANO * TAMANO) - TOTAL_MINAS) {
            this.juegoTerminado = true;
            this.victoria = true;
        }
    }

    public Casilla getCasilla(int fila, int col) {
        return matriz[fila][col];
    }

    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }

    public boolean isVictoria() {
        return victoria;
    }

    @Override
    public void guardarPartida(Tablero tablero, Jugador jugador, String rutaArchivo) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(rutaArchivo))) {
            oos.writeObject(tablero);
            oos.writeObject(jugador);
        }
    }

    @Override
    public Object[] cargarPartida(String rutaArchivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(rutaArchivo))) {
            Tablero t = (Tablero) ois.readObject();
            Jugador j = (Jugador) ois.readObject();
            return new Object[]{t, j};
        }
    }
}