package edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero;

import edu.fiuba.algo3.modelo.Ocupante.SinOcupante;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Destruible;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.unidades.Unidad;

public class Proyectil extends VisitanteDeTablero {

    private final Direccion direccion;
    private final VisitanteDeTablero impacto;

    public Proyectil(Direccion direccion, VisitanteDeTablero impacto) {
        this.direccion = direccion;
        this.impacto = impacto;
    }

    @Override
    public void visitar(SinOcupante sinOcupante, Terreno terreno, Casilla casillaActual, Tablero tablero) {
        tablero.aplicarEfecto(casillaActual.siguienteEn(this.direccion), this);
    }

    @Override
    public void visitar(Unidad unidad, Terreno terreno, Casilla casillaActual, Tablero tablero) {
        casillaActual.aceptar(this.impacto, tablero);
    }

    @Override
    public void visitar(Destruible destruible, Terreno terreno, Casilla casillaActual, Tablero tablero) {
        casillaActual.aceptar(this.impacto, tablero);
    }

    @Override
    public void visitar(Montania montania, Terreno terreno, Casilla casillaActual, Tablero tablero) {
        casillaActual.aceptar(this.impacto, tablero);
    }
}
