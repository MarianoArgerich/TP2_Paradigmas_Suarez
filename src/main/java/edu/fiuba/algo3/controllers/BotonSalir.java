package edu.fiuba.algo3.controllers;

import javafx.event.ActionEvent;
import javafx.event.EventHandler;

public class BotonSalir implements EventHandler<ActionEvent>{

    private final ControladorJuego controlador;

    public BotonSalir(ControladorJuego controlador) {
        this.controlador = controlador;
    }

    @Override
    public void handle(ActionEvent actionEvent) {
        controlador.salir();
    }
}
