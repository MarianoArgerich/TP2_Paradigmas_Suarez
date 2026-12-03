package edu.fiuba.algo3.controllers;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class BotonAvanzarFase implements EventHandler<ActionEvent> {
    private final ControladorJuego controlador;

    public BotonAvanzarFase(ControladorJuego controlador) {
        this.controlador = controlador;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        controlador.avanzarFase();
    }
}
