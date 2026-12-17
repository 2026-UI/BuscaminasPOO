package main;

import controlador.ControladorJuego;
import vista.VistaConsola;

public class Principal {
    public static void main(String[] args) {
        VistaConsola vista = new VistaConsola();
        ControladorJuego controlador = new ControladorJuego(vista);
        controlador.iniciarJuego();
    }
}