package edu.fiuba.algo3.Unitarios.Tablero;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.excepciones.CasillaInvalidaException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TableroTest {

    private Tablero tablero;

    @BeforeEach
    void setUp() {
        tablero = TableroTestFactory.crearVacio();
    }

    @Test
    public void tableroColocaUnidadEnUnaCoordenadaValida() {
        Posicion posicion = new Posicion(0, 0);
        Luciernaga luciernaga = new Luciernaga();

        tablero.colocarUnidad(posicion, luciernaga);

        assertTrue(tablero.unidadEstaEn(luciernaga, posicion));
    }

    @Test
    public void tableroLanzaExcepcionAlColocarUnidadEnPosicionInexistente() {
        Posicion posicionFuera = new Posicion(8, 8);
        Mech mech = new FabricaCombate().crear();

        assertThrows(CasillaInvalidaException.class,
                () -> tablero.colocarUnidad(posicionFuera, mech));
        assertFalse(tablero.unidadEstaEn(mech, posicionFuera));
    }
}