package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.posicion.Posicion;
import javafx.event.EventHandler;
import javafx.scene.input.MouseEvent;

public class CasillaClick implements EventHandler<MouseEvent> {
    private final ControladorJuego controlador;
    private final Posicion posicion;


    public CasillaClick(ControladorJuego controlador, Posicion posicion) {
        this.controlador = controlador;
        this.posicion = posicion;
    }

    @Override
    public void handle(MouseEvent event) {
        controlador.alHacerClicEnCasilla(posicion);
    }
}
