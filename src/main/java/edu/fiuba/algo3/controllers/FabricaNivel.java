package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Acido;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.*;
import edu.fiuba.algo3.modelo.unidades.Vek.Avispon;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;

import java.util.ArrayList;
import java.util.List;

public class FabricaNivel {

    public static Juego crearPartidaEstandar() {
        List<Casilla> casillas = new ArrayList<>();
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                casillas.add(new Casilla(new Posicion(x, y)));
            }
        }

        reemplazarTerreno(casillas, new Posicion(3, 3), new Agua());
        reemplazarTerreno(casillas, new Posicion(3, 4), new Agua());
        reemplazarTerreno(casillas, new Posicion(4, 3), new Acido());

        colocarEn(casillas, new Posicion(1, 2), new Edificio());
        colocarEn(casillas, new Posicion(2, 2), new Edificio());
        colocarEn(casillas, new Posicion(5, 1), new Edificio());
        colocarEn(casillas, new Posicion(6, 2), new Edificio());
        colocarEn(casillas, new Posicion(1, 5), new Edificio());
        colocarEn(casillas, new Posicion(4, 5), new Montania());
        colocarEn(casillas, new Posicion(6, 5), new Montania());

        Tablero tablero = new Tablero(casillas);

        FabricaMech fabricaCombate = new FabricaCombate();
        FabricaMech fabricaCanion =  new FabricaCanion();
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

    private static void reemplazarTerreno(List<Casilla> casillas, Posicion pos, Terreno terreno) {
        casillas.removeIf(c -> c.estaEn(pos));
        casillas.add(new Casilla(pos, terreno));
    }

    private static void colocarEn(List<Casilla> casillas, Posicion pos, edu.fiuba.algo3.modelo.Ocupante.Ocupante ocupante) {
        casillas.stream()
                .filter(c -> c.estaEn(pos))
                .findFirst()
                .ifPresent(c -> c.colocarOcupante(ocupante));
    }
}
