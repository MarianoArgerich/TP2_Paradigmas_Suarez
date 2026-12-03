package edu.fiuba.algo3.Unitarios.FaseEmergencia;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Juego.EnCurso;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Juego.Victoria;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Fase;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseEmergencia;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseVek;
import edu.fiuba.algo3.modelo.Turno.Turno;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.excepciones.AccionInvalidaEnFaseException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FaseEmergenciaTest {

    private static final Posicion POSICION_EMERGENCIA = new Posicion(7, 7);

    @Test
    public void testAvanzarDevuelveLaFaseVek() {
        Tablero tablero = TableroTestFactory.crearVacio();

        Fase siguiente = new FaseEmergencia().avanzar(tablero);

        assertEquals(FaseVek.class, siguiente.getClass());
    }

    @Test
    public void testAvanzarHaceEmergerAlVekEnLaCasillaAnunciada() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();
        tablero.anunciarEmergencia(POSICION_EMERGENCIA, saltador);

        new FaseEmergencia().avanzar(tablero);

        assertTrue(tablero.unidadEstaEn(saltador, POSICION_EMERGENCIA));
    }

    @Test
    public void testAvanzarDejaSinEmergenciaAnunciadaAlTablero() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.anunciarEmergencia(POSICION_EMERGENCIA, new Saltador());

        new FaseEmergencia().avanzar(tablero);

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(POSICION_EMERGENCIA));
    }

    @Test
    public void testAvanzarSinEmergenciaAnunciadaNoHaceAparecerNingunVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();

        new FaseEmergencia().avanzar(tablero);

        assertFalse(tablero.unidadEstaEn(saltador, POSICION_EMERGENCIA));
    }

    @Test
    public void testUnaUnidadSobreLaCasillaBloqueaLaEmergenciaYRecibeUnDanio() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        Saltador saltador = new Saltador();
        tablero.colocarUnidad(POSICION_EMERGENCIA, mech);
        tablero.anunciarEmergencia(POSICION_EMERGENCIA, saltador);

        new FaseEmergencia().avanzar(tablero);

        assertTrue(mech.suVidaEsIgualA(2));
        assertTrue(tablero.unidadEstaEn(mech, POSICION_EMERGENCIA));
        assertFalse(tablero.unidadEstaEn(saltador, POSICION_EMERGENCIA));
    }

    @Test
    public void testAlFinalizarAvanzaElNumeroDeTurnoDelJuego() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Juego juego = new Juego(tablero, new Turno(tablero), 2);

        new FaseEmergencia().alFinalizar(juego);
        juego.evaluarFinDePartida();

        assertEquals(new Victoria(), juego.getEstado());
    }

    @Test
    public void testAlFinalizarNoEvaluaElFinDePartida() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Juego juego = new Juego(tablero, new Turno(tablero), 5);

        new FaseEmergencia().alFinalizar(juego);

        // Sin Mechs vivos seria Derrota si se hubiera evaluado
        assertEquals(new EnCurso(), juego.getEstado());
    }

    @Test
    public void testNoSePuedeMoverUnMechDuranteLaFaseEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> new FaseEmergencia().mover(tablero, new Posicion(2, 2), new Derecha(), 1));
    }

    @Test
    public void testNoSePuedeAtacarDuranteLaFaseEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> new FaseEmergencia().atacar(tablero, new Posicion(2, 2), new Posicion(2, 3)));
    }

    @Test
    public void testNoSePuedeDeshacerMovimientoDuranteLaFaseEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> new FaseEmergencia().deshacerMovimiento(tablero, new Posicion(2, 2)));
    }
}