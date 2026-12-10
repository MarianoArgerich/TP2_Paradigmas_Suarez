package edu.fiuba.algo3.modelo.unidades.Mech.Arma;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.direccion.Arriba;
import edu.fiuba.algo3.modelo.direccion.Abajo;
import edu.fiuba.algo3.modelo.direccion.Izquierda;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.List;

public abstract class Arma {

    protected int danio;

    abstract public void ejecutarAtaque(Posicion origen, Posicion objetivo, Tablero tablero);

    public int getDanio() {
        return danio;
    }

    protected List<Direccion> direccionesOrtogonales() {
        return List.of(new Arriba(), new Abajo(), new Izquierda(), new Derecha());
    }

    public abstract List<Posicion> obtenerObjetivosValidos(Posicion origen, Tablero tablero);
}
