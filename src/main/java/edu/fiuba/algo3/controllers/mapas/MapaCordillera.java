package edu.fiuba.algo3.controllers.mapas;

import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Acido;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.List;

public class MapaCordillera extends Mapa {

    @Override
    protected List<Casilla> crearCasillas() {
        List<Casilla> casillas = crearCasillasBase();

        reemplazarTerreno(casillas, new Posicion(0, 5), new Agua());
        reemplazarTerreno(casillas, new Posicion(1, 5), new Agua());
        reemplazarTerreno(casillas, new Posicion(2, 5), new Agua());
        reemplazarTerreno(casillas, new Posicion(5, 3), new Acido());
        reemplazarTerreno(casillas, new Posicion(5, 4), new Acido());

        colocarEn(casillas, new Posicion(0, 2), new Edificio());
        colocarEn(casillas, new Posicion(1, 3), new Edificio());
        colocarEn(casillas, new Posicion(4, 2), new Edificio());
        colocarEn(casillas, new Posicion(6, 3), new Edificio());
        colocarEn(casillas, new Posicion(7, 4), new Edificio());

        colocarEn(casillas, new Posicion(3, 5), new Montania());
        colocarEn(casillas, new Posicion(4, 5), new Montania());
        colocarEn(casillas, new Posicion(5, 5), new Montania());

        return casillas;
    }
}
