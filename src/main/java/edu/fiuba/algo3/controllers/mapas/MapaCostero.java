package edu.fiuba.algo3.controllers.mapas;

import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Acido;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.List;

public class MapaCostero extends Mapa {

    @Override
    protected List<Casilla> crearCasillas() {
        List<Casilla> casillas = crearCasillasBase();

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

        return casillas;
    }
}
