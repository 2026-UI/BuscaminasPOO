package test;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import excepciones.CasillaYaDescubiertaException;
import modelo.Tablero;

public class TableroTest {
    private Tablero tablero;

    @BeforeEach
    public void setUp() {
        tablero = new Tablero();
    }

    @Test
    public void testCantidadExactaDeMinas() {
        int minasContadas = 0;
        for (int i = 0; i < Tablero.TAMANO; i++) {
            for (int j = 0; j < Tablero.TAMANO; j++) {
                if (tablero.getCasilla(i, j).esMina()) {
                    minasContadas++;
                }
            }
        }
        assertEquals(10, minasContadas, "El tablero debe tener exactamente 10 minas.");
    }

    @Test
    public void testCoordenadaFueraDeRangoLanzaExcepcion() {
        assertThrows(ArrayIndexOutOfBoundsException.class, () -> {
            tablero.descubrirCasilla(15, 20);
        });
    }

    @Test
    public void testCasillaYaDescubiertaLanzaExcepcionPersonalizada() throws CasillaYaDescubiertaException {
        for (int i = 0; i < Tablero.TAMANO; i++) {
            for (int j = 0; j < Tablero.TAMANO; j++) {
                if (!tablero.getCasilla(i, j).esMina()) {
                    tablero.descubrirCasilla(i, j);
                    final int f = i;
                    final int c = j;
                    assertThrows(CasillaYaDescubiertaException.class, () -> {
                        tablero.descubrirCasilla(f, c);
                    });
                    return;
                }
            }
        }
    }
}