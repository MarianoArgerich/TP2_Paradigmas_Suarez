package edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones;

import edu.fiuba.algo3.modelo.unidades.Mech.Mech;

public class ReiniciarTurnoMech extends VisitanteDeAcciones {
    @Override
    public void visitar(Mech mech) {
        mech.reiniciarTurno();
    }
}
