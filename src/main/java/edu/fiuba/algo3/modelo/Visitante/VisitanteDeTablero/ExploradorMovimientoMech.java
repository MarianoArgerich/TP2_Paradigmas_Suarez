package edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero;

import edu.fiuba.algo3.modelo.Ocupante.SinOcupante;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.List;

public class ExploradorMovimientoMech extends VisitanteDeTablero{

    private final Direccion direccion;
    private Posicion posicionActual;
    private int pasosRestantes;
    private final List<Posicion> alcanzables;

    public ExploradorMovimientoMech(Posicion origen, Direccion direccion, int rango, List<Posicion> alcanzables) {
        this.direccion = direccion;
        this.posicionActual = origen.siguienteEn(direccion);
        this.pasosRestantes = rango;
        this.alcanzables = alcanzables;
    }

    public void explorarEn(Tablero tablero) {
        tablero.aplicarEfecto(this.posicionActual, this);
    }

    @Override
    public void visitar(SinOcupante sinOcupante, Terreno terreno, Casilla casillaActual, Tablero tablero) {
        this.alcanzables.add(this.posicionActual);
        if (this.pasosRestantes > 1) {
            this.pasosRestantes--;
            this.posicionActual = this.posicionActual.siguienteEn(this.direccion);
            tablero.aplicarEfecto(this.posicionActual, this);
        }
    }
}
