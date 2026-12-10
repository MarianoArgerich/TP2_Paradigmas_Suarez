package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.controllers.mapas.FabricaMapa;
import edu.fiuba.algo3.controllers.mapas.Mapa;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaArtilleria;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaMech;
import edu.fiuba.algo3.modelo.unidades.Vek.Avispon;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;

public class FabricaPartida {
    private final FabricaMapa fabricaMapa;

    public FabricaPartida(FabricaMapa fabricaMapa) {
        this.fabricaMapa = fabricaMapa;
    }

    public Juego crear() {
        Mapa mapa = this.fabricaMapa.crearMapa();
        Tablero tablero = mapa.crearTablero();

        FabricaMech fabricaCombate = new FabricaCombate();
        FabricaMech fabricaCanion = new FabricaCanion();
        FabricaMech fabricaArtilleria = new FabricaArtilleria();

        tablero.colocarUnidad(new Posicion(2, 1), fabricaCombate.crear());
        tablero.colocarUnidad(new Posicion(4, 1), fabricaCanion.crear());
        tablero.colocarUnidad(new Posicion(3, 0), fabricaArtilleria.crear());

        tablero.colocarUnidad(new Posicion(1, 7), new Luciernaga());
        tablero.colocarUnidad(new Posicion(4, 6), new Saltador());
        tablero.colocarUnidad(new Posicion(6, 7), new Avispon());

        Juego juego = new Juego(tablero);
        juego.avanzarFase();
        return juego;
    }
}
