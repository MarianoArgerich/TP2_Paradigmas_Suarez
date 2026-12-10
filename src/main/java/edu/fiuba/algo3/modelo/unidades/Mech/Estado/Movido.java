package edu.fiuba.algo3.modelo.unidades.Mech.Estado;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.excepciones.CasillaInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.NoSePuedeDeshacerMovimiento;
import edu.fiuba.algo3.modelo.excepciones.YaSeMovioException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arma;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.estadoContaminacion.EstadoContaminacion;

import java.util.List;

public class Movido implements Estado {
    private final Posicion posicionAnterior;
    private final EstadoContaminacion contaminacionAnterior;

    public Movido(Posicion posicion, EstadoContaminacion contaminacionAnterior) {
        this.posicionAnterior = posicion;
        this.contaminacionAnterior = contaminacionAnterior;
    }

    @Override
    public void mover(Mech mech, Casilla origen, Direccion direccion, int distancia, Tablero tablero) {
        throw new YaSeMovioException("El mech no debería poder moverse dos veces en un turno");
    }

    @Override
    public void atacar(Mech mech, Arma arma, Posicion origen, Posicion objetivo, Tablero tablero) {
        arma.ejecutarAtaque(origen, objetivo, tablero);
        mech.cambiarEstado(new Finalizado());
    }

    @Override
    public void deshacerMovimiento(Mech mech, Casilla casillaActual, Tablero tablero) {
        try {
            tablero.transferirOcupanteA(casillaActual, this.posicionAnterior);
            mech.cambiarEstadoContaminacion(this.contaminacionAnterior);
        } catch (CasillaInvalidaException e) {
            throw new NoSePuedeDeshacerMovimiento("No se puede colocar la unidad en una casilla ocupada");
        }
        mech.cambiarEstado(new MovimientoDeshecho());
    }

    @Override
    public List<Posicion> obtenerCasillasAlcanzables(Mech mech, Posicion origen, Tablero tablero) {
        return List.of();
    }

    @Override
    public List<Posicion> obtenerObjetivosValidos(Arma arma, Posicion origen, Tablero tablero) {
        return arma.obtenerObjetivosValidos(origen, tablero);
    }
}
