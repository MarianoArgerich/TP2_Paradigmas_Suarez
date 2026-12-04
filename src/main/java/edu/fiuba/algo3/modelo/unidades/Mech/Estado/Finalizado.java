package edu.fiuba.algo3.modelo.unidades.Mech.Estado;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.excepciones.NoSePuedeDeshacerMovimiento;
import edu.fiuba.algo3.modelo.excepciones.YaAtacoException;
import edu.fiuba.algo3.modelo.excepciones.YaSeMovioException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arma;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;

import java.util.List;

public class Finalizado implements Estado {
    @Override
    public void mover(Mech mech, Casilla origen, Direccion direccion, int distancia, Tablero tablero) {
        throw new YaSeMovioException("El mech no debería poder moverse dos veces en un turno");
    }

    @Override
    public void atacar(Mech mech, Arma arma, Posicion origen,Posicion objetivo, Tablero tablero) {
        throw new YaAtacoException("El mech no debería poder atacar dos veces en un turno");
    }
    @Override
    public void deshacerMovimiento(Mech mech, Casilla casillaActual, Tablero tablero) {
        throw new NoSePuedeDeshacerMovimiento("No se puede deshacer un movimiento despues de atacar");
    }

    @Override
    public List<Posicion> obtenerCasillasAlcanzables(Mech mech, Posicion origen, Tablero tablero) {
        return List.of();
    }

    @Override
    public List<Posicion> obtenerObjetivosValidos(Arma arma, Posicion origen, Tablero tablero) {
        return List.of();
    }
}
