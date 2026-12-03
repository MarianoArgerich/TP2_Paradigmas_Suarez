package edu.fiuba.algo3.Unitarios.FaseVek;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Juego.EnCurso;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.GeneradorEmergenciasFijo;
import edu.fiuba.algo3.modelo.Turno.Fases.Fase;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseJugador;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseVek;
import edu.fiuba.algo3.modelo.Turno.Turno;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaEnFaseException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FaseVekTest {

    private static final Posicion POSICION_EMERGENCIA = new Posicion(7, 7);

    private FaseVek crearFase() {
        return new FaseVek(new GeneradorEmergenciasFijo(POSICION_EMERGENCIA, new Luciernaga()));
    }

    @Test
    public void testAvanzarDevuelveLaFaseJugador() {
        Tablero tablero = TableroTestFactory.crearVacio();

        Fase siguiente = crearFase().avanzar(tablero);

        assertEquals(FaseJugador.class, siguiente.getClass());
    }

    @Test
    public void testAvanzarHaceQueCadaVekAnuncieSuAtaque() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());

        crearFase().avanzar(tablero);

        assertTrue(tablero.tieneAtaqueAnunciadoEn(new Posicion(3, 4)));
    }

    @Test
    public void testAvanzarNoEjecutaLosAtaquesAnunciadosSoloLosAnuncia() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());

        crearFase().avanzar(tablero);

        assertEquals(5, tablero.getEnergia());
    }

    @Test
    public void testAvanzarAnunciaLaEmergenciaEnLaPosicionDelGenerador() {
        Tablero tablero = TableroTestFactory.crearVacio();

        crearFase().avanzar(tablero);

        assertTrue(tablero.tieneEmergenciaAnunciadaEn(POSICION_EMERGENCIA));
    }

    @Test
    public void testAvanzarNoHaceEmergerAlVekTodaviaSoloAnunciaLaCasilla() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();

        new FaseVek(POSICION_EMERGENCIA, saltador).avanzar(tablero);

        assertFalse(tablero.unidadEstaEn(saltador, POSICION_EMERGENCIA));
    }

    @Test
    public void testElConstructorConPosicionYVekAnunciaLaEmergenciaEnEsaPosicion() {
        Tablero tablero = TableroTestFactory.crearVacio();

        new FaseVek(new Posicion(4, 4), new Saltador()).avanzar(tablero);

        assertTrue(tablero.tieneEmergenciaAnunciadaEn(new Posicion(4, 4)));
    }

    @Test
    public void testAvanzarReiniciaElTurnoDeLosMechsParaQuePuedanVolverAActuar() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 2), mech);
        tablero.mover(new Posicion(2, 2), new Derecha(), 1);

        crearFase().avanzar(tablero);
        tablero.mover(new Posicion(3, 2), new Derecha(), 1);

        assertTrue(tablero.unidadEstaEn(mech, new Posicion(4, 2)));
    }

    @Test
    public void testNoSePuedeMoverUnMechDuranteLaFaseVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> crearFase().mover(tablero, new Posicion(2, 2), new Derecha(), 1));
    }

    @Test
    public void testNoSePuedeAtacarDuranteLaFaseVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> crearFase().atacar(tablero, new Posicion(2, 2), new Posicion(2, 3)));
    }

    @Test
    public void testNoSePuedeDeshacerMovimientoDuranteLaFaseVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> crearFase().deshacerMovimiento(tablero, new Posicion(2, 2)));
    }

    @Test
    public void testAlFinalizarNoEvaluaElFinDePartida() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Juego juego = new Juego(tablero, new Turno(tablero, crearFase()), 1);

        crearFase().alFinalizar(juego);

        assertEquals(new EnCurso(), juego.getEstado());
    }
}