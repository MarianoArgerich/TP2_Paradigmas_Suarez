package edu.fiuba.algo3.Unitarios.FaseJugador;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Juego.EnCurso;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Fase;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseJugador;
import edu.fiuba.algo3.modelo.Turno.Fases.FaseResolucion;
import edu.fiuba.algo3.modelo.Turno.Turno;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.excepciones.DistanciaInvalidaException;
import edu.fiuba.algo3.modelo.excepciones.NoSePuedeDeshacerMovimiento;
import edu.fiuba.algo3.modelo.excepciones.YaSeMovioException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class FaseJugadorTest {

    @Test
    public void testMoverDesplazaAlMechEnLaDireccionIndicada() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 2), mech);

        new FaseJugador().mover(tablero, new Posicion(2, 2), new Derecha(), 2);

        assertTrue(tablero.unidadEstaEn(mech, new Posicion(4, 2)));
    }

    @Test
    public void testMoverMasAllaDelRangoDelMechLanzaExcepcionYNoLoMueve() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(0, 0), mech);

        assertThrows(DistanciaInvalidaException.class,
                () -> new FaseJugador().mover(tablero, new Posicion(0, 0), new Derecha(), 4));
        assertTrue(tablero.unidadEstaEn(mech, new Posicion(0, 0)));
    }

    @Test
    public void testMoverDosVecesAlMismoMechLanzaYaSeMovio() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());
        FaseJugador fase = new FaseJugador();

        fase.mover(tablero, new Posicion(2, 2), new Derecha(), 1);

        assertThrows(YaSeMovioException.class,
                () -> fase.mover(tablero, new Posicion(3, 2), new Derecha(), 1));
    }

    @Test
    public void testAtacarEjecutaElArmaDelMechSobreElObjetivo() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 3), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 2), new FabricaCombate().crear());

        new FaseJugador().atacar(tablero, new Posicion(3, 2), new Posicion(3, 3));

        assertEquals(4, tablero.getEnergia());
    }

    @Test
    public void testDeshacerMovimientoDevuelveAlMechASuPosicionAnterior() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 2), mech);
        FaseJugador fase = new FaseJugador();

        fase.mover(tablero, new Posicion(2, 2), new Derecha(), 1);
        fase.deshacerMovimiento(tablero, new Posicion(3, 2));

        assertTrue(tablero.unidadEstaEn(mech, new Posicion(2, 2)));
    }

    @Test
    public void testDeshacerMovimientoSinHaberMovidoAlMechLanzaExcepcion() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());

        assertThrows(NoSePuedeDeshacerMovimiento.class,
                () -> new FaseJugador().deshacerMovimiento(tablero, new Posicion(2, 2)));
    }

    @Test
    public void testAvanzarDevuelveLaFaseResolucion() {
        Tablero tablero = TableroTestFactory.crearVacio();

        Fase siguiente = new FaseJugador().avanzar(tablero);

        assertEquals(FaseResolucion.class, siguiente.getClass());
    }

    @Test
    public void testAvanzarNoModificaElTablero() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 3), new Edificio());
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(3, 2), mech);

        new FaseJugador().avanzar(tablero);

        assertTrue(tablero.unidadEstaEn(mech, new Posicion(3, 2)));
        assertEquals(5, tablero.getEnergia());
    }

    @Test
    public void testAlFinalizarNoEvaluaElFinDePartida() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Juego juego = new Juego(tablero, new Turno(tablero), 1);

        new FaseJugador().alFinalizar(juego);

        assertEquals(new EnCurso(), juego.getEstado());
    }
}