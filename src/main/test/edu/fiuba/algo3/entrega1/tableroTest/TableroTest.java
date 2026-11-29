package edu.fiuba.algo3.entrega1.tableroTest;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Terreno.Suelo;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import static edu.fiuba.algo3.modelo.unidades.Mech.Mech.combate;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TableroTest {

    @Test
    public void tableroSeCargaConDimensiones8x8() {
        Tablero tablero = TableroTestFactory.crearVacio();

        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                Posicion posicion = new Posicion(i, j);
                Mech mech = combate();
                tablero.colocarUnidad(posicion, mech);
                assertTrue(tablero.unidadEstaEn(mech, posicion));
            }
        }

        Mech mechFuera = combate();
        tablero.colocarUnidad(new Posicion(8, 0), mechFuera);
        assertFalse(tablero.unidadEstaEn(mechFuera, new Posicion(8, 0)));
    }

    @Test
    public void tableroSeCargaConSuelo() {
        Posicion posicion = new Posicion(0, 0);
        Tablero tablero = TableroTestFactory.crearConTerrenoEn(posicion, new Suelo());
        Mech mech = combate();

        tablero.colocarUnidad(posicion, mech);

        assertTrue(tablero.unidadEstaEn(mech, posicion));
    }
}