package edu.fiuba.algo3.modelo.unidades.Mech.Estado;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arma;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;

import java.util.List;

public interface Estado {
    void mover(Mech mech, Casilla origen, Direccion direccion, int distancia, Tablero tablero);
    void atacar(Mech mech, Arma arma, Posicion origen, Posicion objetivo, Tablero tablero);
    void deshacerMovimiento(Mech mech, Casilla casillaActual, Tablero tablero);

    List<Posicion> obtenerCasillasAlcanzables(Mech mech, Posicion origen, Tablero tablero);
    List<Posicion> obtenerObjetivosValidos(Arma arma, Posicion origen, Tablero tablero);
}
