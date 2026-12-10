package edu.fiuba.algo3.controllers.mapas;

import edu.fiuba.algo3.modelo.Tablero.Tablero;

public abstract class FabricaMapa {
    public abstract Mapa crearMapa();

    public Tablero crearTablero() {
        return crearMapa().crearTablero();
    }
}
