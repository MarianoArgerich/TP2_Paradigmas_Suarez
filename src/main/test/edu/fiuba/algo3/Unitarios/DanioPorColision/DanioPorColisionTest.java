package edu.fiuba.algo3.Unitarios.DanioPorColision;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.DanioPorColision;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DanioPorColisionTest {
    @Test
    public void test01ElVisitanteVisitaAUnMechInfligiendoUnPuntoDeDanio() {
        Casilla casilla = new Casilla(new Posicion(0, 0));
        Mech mech = new FabricaCombate().crear();
        casilla.colocarOcupante(mech);
        casilla.aceptar(new DanioPorColision(), TableroTestFactory.crearVacio());
        assertTrue(mech.suVidaEsIgualA(2));
    }

    @Test
    public void test02ElVisitanteVisitaUnEdificioYLaRedElectricaPierdeUnPuntoDeEnergia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Casilla casilla = new Casilla(new Posicion(0, 0));
        casilla.colocarOcupante(new Edificio());
        int energia = tablero.getEnergia();
        casilla.aceptar(new DanioPorColision(), tablero);
        assertEquals(energia - 1, tablero.getEnergia());
    }

    @Test
    public void test03ElVisitanteDestruyeUnEdificioYPermiteColocarUnMechEnLaCasilla() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Casilla casilla = new Casilla(new Posicion(0, 0));
        casilla.colocarOcupante(new Edificio());
        int energia = tablero.getEnergia();
        casilla.aceptar(new DanioPorColision(), tablero);
        assertDoesNotThrow(() -> casilla.colocarOcupante(new FabricaCombate().crear()));
    }

    @Test
    public void test04ElVisitanteVisitaUnaMontaniaYNoLeInfligeDanio() {
        Casilla casilla = new Casilla(new Posicion(0, 0));
        casilla.colocarOcupante(new Montania());
        assertDoesNotThrow(() -> casilla.aceptar(new DanioPorColision(), TableroTestFactory.crearVacio()));
    }

    @Test
    public void test05ElVisitanteVisitaUnaCasillaSinOcupanteYNoLeInfligeDanio() {
        Casilla casilla = new Casilla(new Posicion(0, 0));
        assertDoesNotThrow(() -> casilla.aceptar(new DanioPorColision(), TableroTestFactory.crearVacio()));
    }



}
