package edu.fiuba.algo3.Unitarios;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Disparo;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.excepciones.CasillaInvalidaException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DisparoTest {
    @Test
    public void test01ElDisparoDeDosPuntosReduceLaVidaDelMechHastaUnPunto() {
        Casilla casilla = new Casilla(new Posicion(0, 0));
        Mech mech = Mech.combate();
        casilla.colocarOcupante(mech);
        casilla.aceptar(new Disparo(2), TableroTestFactory.crearVacio());
        assertTrue(mech.suVidaEsIgualA(1));
    }

    @Test
    public void test02ElDisparoDeDosPuntosReduceUnPuntoDeEnergiaDeLaRedAlDaniarUnEdificio() {
        Casilla casilla = new Casilla(new Posicion(0, 0));
        casilla.colocarOcupante(new Edificio());
        Tablero tablero = TableroTestFactory.crearVacio();
        int energia = tablero.getEnergia();
        casilla.aceptar(new Disparo(2), tablero);
        assertEquals(energia - 1, tablero.getEnergia());
    }

}
