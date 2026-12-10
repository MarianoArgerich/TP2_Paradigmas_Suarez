package edu.fiuba.algo3.controllers.mapas;

import edu.fiuba.algo3.modelo.Ocupante.Ocupante;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class Mapa {
    private static final int TAMANIO_TABLERO = 8;

    public Tablero crearTablero() {
        return new Tablero(crearCasillas());
    }

    protected abstract List<Casilla> crearCasillas();

    protected List<Casilla> crearCasillasBase() {
        List<Casilla> casillas = new ArrayList<>();
        for (int x = 0; x < TAMANIO_TABLERO; x++) {
            for (int y = 0; y < TAMANIO_TABLERO; y++) {
                casillas.add(new Casilla(new Posicion(x, y)));
            }
        }
        return casillas;
    }

    protected void reemplazarTerreno(List<Casilla> casillas, Posicion posicion, Terreno terreno) {
        Iterator<Casilla> iterador = casillas.iterator();
        while (iterador.hasNext()) {
            Casilla casilla = iterador.next();
            if (casilla.estaEn(posicion)) {
                iterador.remove();
            }
        }
        casillas.add(new Casilla(posicion, terreno));
    }

    protected void colocarEn(List<Casilla> casillas, Posicion posicion, Ocupante ocupante) {
        for (Casilla casilla : casillas) {
            if (casilla.estaEn(posicion)) {
                casilla.colocarOcupante(ocupante);
                return;
            }
        }
    }
}
