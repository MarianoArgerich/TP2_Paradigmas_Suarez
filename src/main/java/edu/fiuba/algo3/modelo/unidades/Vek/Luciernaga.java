package edu.fiuba.algo3.modelo.unidades.Vek;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.LineaDeTiro;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Proyectil;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Vek.Ataque.DisparoAcido;

public class Luciernaga extends Vek {
    public Luciernaga() {
        super(3, 2, 1);
    }


    @Override
    public void atacar(Posicion origen, Posicion objetivo, Tablero tablero) {

        Direccion direccion = origen.calcularDireccionHacia(objetivo);
        this.resolverAtaque(origen, direccion, tablero);
    }

    @Override
    public void resolverAtaque(Posicion posicionActual, Direccion direccion, Tablero tablero) {
        tablero.aplicarEfecto(posicionActual.siguienteEn(direccion), new Proyectil(direccion, new DisparoAcido(danio)));
    }


    @Override
    protected Posicion calcularObjetivoEn(Posicion origen, Direccion direccion, Tablero tablero) {
        LineaDeTiro lineaDeTiro = new LineaDeTiro(origen, direccion);
        lineaDeTiro.explorarEn(tablero);
        return lineaDeTiro.destinoFinal();
    }

    //No borrar, se usa para los tests
    @Override
    public boolean amenazaDesde(Posicion origen, Direccion direccion, Posicion objetivo, Tablero tablero) {
        LineaDeTiro lineaDeTiro = new LineaDeTiro(origen, direccion);
        lineaDeTiro.explorarEn(tablero);
        return lineaDeTiro.alcanzaA(objetivo);
    }


    @Override
    public void caerAlAguaEn(Casilla casilla) {
        this.vidaActual = 0;
        super.caerAlAguaEn(casilla);
    }
}
