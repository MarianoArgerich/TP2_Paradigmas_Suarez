package edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;

import java.util.ArrayList;
import java.util.List;

public class BuscadorAlcanzables extends VisitanteDeAcciones{

    private final Posicion origen;
    private final Tablero tablero;
    private final List<Posicion> resultados = new ArrayList<>();

    public BuscadorAlcanzables(Posicion origen, Tablero tablero) {
        this.origen = origen;
        this.tablero = tablero;
    }

    @Override
    public void visitar(Mech mech) {
        this.resultados.addAll(mech.obtenerCasillasAlcanzables(this.origen, this.tablero));
    }

    public List<Posicion> obtenerResultados() {
        return this.resultados;
    }
}
