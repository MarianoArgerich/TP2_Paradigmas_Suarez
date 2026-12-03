package edu.fiuba.algo3.Unitarios.FaseResolucion;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Juego.Derrota;
import edu.fiuba.algo3.modelo.Juego.EnCurso;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Juego.Victoria;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.GeneradorEmergenciasFijo;
import edu.fiuba.algo3.modelo.Turno.Fases.Fase;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseEmergencia;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseResolucion;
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

public class FaseResolucionTest {

    private static final Posicion POSICION_EMERGENCIA = new Posicion(7, 7);

    private void ejecutarFaseVek(Tablero tablero) {
        new FaseVek(new GeneradorEmergenciasFijo(POSICION_EMERGENCIA, new Luciernaga())).avanzar(tablero);
    }

    @Test
    public void testAvanzarDevuelveLaFaseEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();

        Fase siguiente = new FaseResolucion().avanzar(tablero);

        assertEquals(FaseEmergencia.class, siguiente.getClass());
    }

    @Test
    public void testAvanzarEjecutaLosAtaquesAnunciadosPorLosVeks() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());
        ejecutarFaseVek(tablero);

        new FaseResolucion().avanzar(tablero);

        assertEquals(4, tablero.getEnergia());
    }

    @Test
    public void testAvanzarEjecutaElAtaqueAnunciadoSobreUnMech() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(3, 4), mech);
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());
        ejecutarFaseVek(tablero);

        new FaseResolucion().avanzar(tablero);

        assertTrue(mech.suVidaEsIgualA(1));
    }

    @Test
    public void testAvanzarSinAtaquesAnunciadosNoCausaDanio() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());

        new FaseResolucion().avanzar(tablero);

        assertEquals(5, tablero.getEnergia());
    }

    @Test
    public void testLosAtaquesSeDescartanLuegoDeResolverseYNoSeEjecutanDosVeces() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(3, 4), mech);
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());
        ejecutarFaseVek(tablero);

        new FaseResolucion().avanzar(tablero);
        new FaseResolucion().avanzar(tablero);

        assertTrue(mech.suVidaEsIgualA(1));
    }

    @Test
    public void testUnVekMuertoAntesDeLaResolucionNoAtaca() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());
        tablero.colocarUnidad(new Posicion(2, 3), new FabricaCombate().crear());
        ejecutarFaseVek(tablero);

        // El Puño hace 2 de daño y el Saltador tiene 2 de vida
        tablero.atacar(new Posicion(2, 3), new Posicion(3, 3));
        new FaseResolucion().avanzar(tablero);

        assertEquals(5, tablero.getEnergia());
    }

    @Test
    public void testAlFinalizarConTurnosCumplidosYRedElectricaPositivaEsVictoria() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Juego juego = new Juego(tablero, new Turno(tablero), 1);

        new FaseResolucion().alFinalizar(juego);

        assertEquals(new Victoria(), juego.getEstado());
    }

    @Test
    public void testAlFinalizarSinMechsVivosEsDerrota() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Juego juego = new Juego(tablero, new Turno(tablero), 5);

        new FaseResolucion().alFinalizar(juego);

        assertEquals(new Derrota(), juego.getEstado());
    }

    @Test
    public void testAlFinalizarConTurnosPendientesYMechsVivosElJuegoSigueEnCurso() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Juego juego = new Juego(tablero, new Turno(tablero), 5);

        new FaseResolucion().alFinalizar(juego);

        assertEquals(new EnCurso(), juego.getEstado());
    }

    @Test
    public void testNoSePuedeMoverUnMechDuranteLaFaseResolucion() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> new FaseResolucion().mover(tablero, new Posicion(2, 2), new Derecha(), 1));
    }

    @Test
    public void testNoSePuedeAtacarDuranteLaFaseResolucion() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> new FaseResolucion().atacar(tablero, new Posicion(2, 2), new Posicion(2, 3)));
    }

    @Test
    public void testNoSePuedeDeshacerMovimientoDuranteLaFaseResolucion() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> new FaseResolucion().deshacerMovimiento(tablero, new Posicion(2, 2)));
    }
}