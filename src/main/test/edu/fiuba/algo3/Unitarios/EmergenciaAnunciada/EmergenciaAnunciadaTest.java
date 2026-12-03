package edu.fiuba.algo3.Unitarios.EmergenciaAnunciada;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.AparicionVek;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.EmergenciaAnunciada;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EmergenciaAnunciadaTest {

    private static final Posicion POSICION = new Posicion(5, 5);

    @Test
    public void testEstaEnLaPosicionAnunciada() {
        AparicionVek emergencia = new EmergenciaAnunciada(POSICION, new Saltador());

        assertTrue(emergencia.estaEn(new Posicion(5, 5)));
    }

    @Test
    public void testNoEstaEnUnaPosicionDistintaALaAnunciada() {
        AparicionVek emergencia = new EmergenciaAnunciada(POSICION, new Saltador());

        assertFalse(emergencia.estaEn(new Posicion(5, 6)));
    }

    @Test
    public void testResolverColocaAlVekEnLaCasillaVacia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();

        new EmergenciaAnunciada(POSICION, saltador).resolver(tablero);

        assertTrue(tablero.unidadEstaEn(saltador, POSICION));
    }

    @Test
    public void testResolverNoColocaAlVekEnOtraCasilla() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();

        new EmergenciaAnunciada(POSICION, saltador).resolver(tablero);

        assertFalse(tablero.unidadEstaEn(saltador, new Posicion(5, 6)));
    }

    @Test
    public void testResolverConUnaUnidadEnLaCasillaLeCausaUnDanio() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(POSICION, mech);

        new EmergenciaAnunciada(POSICION, new Saltador()).resolver(tablero);

        assertTrue(mech.suVidaEsIgualA(2));
    }

    @Test
    public void testResolverConUnaUnidadEnLaCasillaBloqueaLaAparicionDelVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        Saltador saltador = new Saltador();
        tablero.colocarUnidad(POSICION, mech);

        new EmergenciaAnunciada(POSICION, saltador).resolver(tablero);

        assertTrue(tablero.unidadEstaEn(mech, POSICION));
        assertFalse(tablero.unidadEstaEn(saltador, POSICION));
    }

    @Test
    public void testResolverConUnaUnidadQueMuereConElDanioNoHaceAparecerAlVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador ocupante = new Saltador();
        Saltador nuevo = new Saltador();
        tablero.colocarUnidad(POSICION, ocupante);

        new EmergenciaAnunciada(POSICION, nuevo).resolver(tablero);
        new EmergenciaAnunciada(POSICION, nuevo).resolver(tablero);

        // 2 de vida: el primer choque deja 1, el segundo lo elimina, el nuevo Vek nunca emerge en esos intentos
        assertTrue(ocupante.suVidaEsIgualA(0));
        assertFalse(tablero.unidadEstaEn(nuevo, POSICION));
    }

    @Test
    public void testResolverSobreUnEdificioNoLoDaniaNiColocaAlVek() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(POSICION, new Edificio());
        Saltador saltador = new Saltador();

        new EmergenciaAnunciada(POSICION, saltador).resolver(tablero);

        assertEquals(5, tablero.getEnergia());
        assertFalse(tablero.unidadEstaEn(saltador, POSICION));
    }

    @Test
    public void testResolverSobreUnaMontaniaNoColocaAlVek() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(POSICION, new Montania());
        Saltador saltador = new Saltador();

        new EmergenciaAnunciada(POSICION, saltador).resolver(tablero);

        assertFalse(tablero.unidadEstaEn(saltador, POSICION));
    }
}