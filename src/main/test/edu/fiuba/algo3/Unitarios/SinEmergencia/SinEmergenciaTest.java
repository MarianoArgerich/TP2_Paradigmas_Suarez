package edu.fiuba.algo3.Unitarios.SinEmergencia;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.AparicionVek;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.SinEmergencia;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SinEmergenciaTest {

    @Test
    public void testNoEstaEnNingunaPosicion() {
        AparicionVek sinEmergencia = new SinEmergencia();

        assertFalse(sinEmergencia.estaEn(new Posicion(0, 0)));
        assertFalse(sinEmergencia.estaEn(new Posicion(7, 7)));
    }

    @Test
    public void testResolverNoAlteraElTablero() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(3, 3), mech);

        new SinEmergencia().resolver(tablero);

        assertTrue(mech.suVidaEsIgualA(3));
        assertTrue(tablero.unidadEstaEn(mech, new Posicion(3, 3)));
        assertEquals(5, tablero.getEnergia());
    }

    @Test
    public void testElTableroNuevoNoTieneEmergenciaAnunciada() {
        Tablero tablero = TableroTestFactory.crearVacio();

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(new Posicion(0, 0)));
    }

    @Test
    public void testTrasResolverLaEmergenciaDelTableroVuelveASerSinEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.anunciarEmergencia(new Posicion(4, 4), new edu.fiuba.algo3.modelo.unidades.Vek.Saltador());

        tablero.resolverEmergencia();

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(new Posicion(4, 4)));
    }
}