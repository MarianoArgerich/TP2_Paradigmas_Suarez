package edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones;

import edu.fiuba.algo3.modelo.unidades.Vek.Vek;

import java.util.ArrayList;
import java.util.List;

public class ContadorVeks extends VisitanteDeAcciones{

    private final List<Vek> veks = new ArrayList<>();

    @Override
    public void visitar(Vek vek) {
        if (!this.veks.contains(vek)) {
            this.veks.add(vek);
        }
    }

    public int cantidad() {
        return this.veks.size();
    }
}
