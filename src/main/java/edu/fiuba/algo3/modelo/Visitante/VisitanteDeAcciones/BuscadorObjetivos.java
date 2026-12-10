package edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;

import java.util.ArrayList;
import java.util.List;

public class BuscadorObjetivos extends VisitanteDeAcciones{

    private final Posicion origen;
    private final Terreno terreno;
    private final Tablero tablero;
    private final List<Posicion> resultados = new ArrayList<>();

    public BuscadorObjetivos(Posicion origen, Terreno terreno, Tablero tablero) {
        this.origen = origen;
        this.terreno = terreno;
        this.tablero = tablero;
    }

    @Override
    public void visitar(Mech mech) {
        this.resultados.addAll(mech.obtenerObjetivosValidos(this.origen, this.terreno, this.tablero));
    }

    public List<Posicion> obtenerResultados() {
        return this.resultados;
    }
}
