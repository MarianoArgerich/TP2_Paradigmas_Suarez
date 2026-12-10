package edu.fiuba.algo3.modelo.Juego;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Turno;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;

public abstract class EstadoJuego {

    public void mover(Turno turno, Posicion origen, Direccion direccion, int distancia) {}

    public void atacar(Turno turno, Posicion origen, Posicion objetivo) {}

    public void deshacerMovimiento(Turno turno, Posicion posicionActual) {}

    public void avanzarFase(Turno turno, Juego juego) {}

    public EstadoJuego evaluarFin(Tablero tablero, int turnoActual, int turnosTotales) {
        return this;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        return obj != null && getClass() == obj.getClass();
    }
}
