package edu.fiuba.algo3.Unitarios.Turno;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Juego.EnCurso;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Juego.Victoria;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.GeneradorEmergenciasFijo;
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

public class TurnoTest {

    private static final Posicion POSICION_EMERGENCIA = new Posicion(7, 7);

    private Turno crearTurno(Tablero tablero) {
        return new Turno(tablero, new FaseVek(new GeneradorEmergenciasFijo(POSICION_EMERGENCIA, new Luciernaga())));
    }

    @Test
    public void testElTurnoArrancaEnFaseVekYNoPermiteMoverUnMech() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());
        Turno turno = crearTurno(tablero);

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> turno.mover(new Posicion(2, 2), new Derecha(), 1));
    }

    @Test
    public void testAvanzarFaseDesdeFaseVekHabilitaLasAccionesDelJugador() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 2), mech);
        Turno turno = crearTurno(tablero);

        turno.avanzarFase();
        turno.mover(new Posicion(2, 2), new Derecha(), 1);

        assertTrue(tablero.unidadEstaEn(mech, new Posicion(3, 2)));
    }

    @Test
    public void testAvanzarFaseDesdeFaseVekHaceActuarALosVeks() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());
        Turno turno = crearTurno(tablero);

        turno.avanzarFase();

        assertTrue(tablero.tieneAtaqueAnunciadoEn(new Posicion(3, 4)));
    }

    @Test
    public void testAvanzarFaseDesdeFaseVekAnunciaLaEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Turno turno = crearTurno(tablero);

        turno.avanzarFase();

        assertTrue(tablero.tieneEmergenciaAnunciadaEn(POSICION_EMERGENCIA));
    }

    @Test
    public void testAvanzarFaseDesdeFaseJugadorNoPermiteSeguirActuandoElJugador() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());
        Turno turno = crearTurno(tablero);

        turno.avanzarFase();
        turno.avanzarFase();

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> turno.mover(new Posicion(2, 2), new Derecha(), 1));
    }

    @Test
    public void testAvanzarFaseDesdeFaseResolucionEjecutaLosAtaquesAnunciados() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 3), new Saltador());
        Turno turno = crearTurno(tablero);

        turno.avanzarFase(); // Fase Vek -> Fase Jugador
        turno.avanzarFase(); // Fase Jugador -> Fase Resolucion
        turno.avanzarFase(); // Fase Resolucion -> Fase Emergencia

        assertEquals(4, tablero.getEnergia());
    }

    @Test
    public void testAvanzarFaseDesdeFaseEmergenciaHaceEmergerElVekAnunciado() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();
        Turno turno = new Turno(tablero, new FaseVek(POSICION_EMERGENCIA, saltador));

        turno.avanzarFase(); // Fase Vek -> Fase Jugador
        turno.avanzarFase(); // Fase Jugador -> Fase Resolucion
        turno.avanzarFase(); // Fase Resolucion -> Fase Emergencia
        turno.avanzarFase(); // Fase Emergencia -> Fase Vek

        assertTrue(tablero.unidadEstaEn(saltador, POSICION_EMERGENCIA));
    }

    @Test
    public void testDespuesDeCuatroFasesElTurnoVuelveAFaseVek() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(2, 2), new FabricaCombate().crear());
        Turno turno = crearTurno(tablero);

        for (int i = 0; i < 4; i++) {
            turno.avanzarFase();
        }

        assertThrows(AccionInvalidaEnFaseException.class,
                () -> turno.mover(new Posicion(2, 2), new Derecha(), 1));
    }

    @Test
    public void testAtacarDuranteFaseJugadorSeDelegaAlTablero() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(3, 3), new Edificio());
        tablero.colocarUnidad(new Posicion(3, 2), new FabricaCombate().crear());
        Turno turno = crearTurno(tablero);

        turno.avanzarFase();
        turno.atacar(new Posicion(3, 2), new Posicion(3, 3));

        assertEquals(4, tablero.getEnergia());
    }

    @Test
    public void testDeshacerMovimientoDuranteFaseJugadorSeDelegaAlTablero() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 2), mech);
        Turno turno = crearTurno(tablero);

        turno.avanzarFase();
        turno.mover(new Posicion(2, 2), new Derecha(), 1);
        turno.deshacerMovimiento(new Posicion(3, 2));

        assertTrue(tablero.unidadEstaEn(mech, new Posicion(2, 2)));
    }

    @Test
    public void testAvanzarFaseConJuegoEvaluaElFinDePartidaAlTerminarLaFaseResolucion() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Turno turno = crearTurno(tablero);
        Juego juego = new Juego(tablero, turno, 1);

        turno.avanzarFase(juego); // Fase Vek
        turno.avanzarFase(juego); // Fase Jugador
        assertEquals(new EnCurso(), juego.getEstado());

        turno.avanzarFase(juego); // Fase Resolucion

        assertEquals(new Victoria(), juego.getEstado());
    }

    @Test
    public void testAvanzarFaseConJuegoAvanzaElNumeroDeTurnoAlTerminarLaFaseEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(new Posicion(0, 0), new FabricaCombate().crear());
        Turno turno = crearTurno(tablero);
        Juego juego = new Juego(tablero, turno, 2);

        for (int i = 0; i < 4; i++) {
            turno.avanzarFase(juego); // turno 1 completo
        }
        assertEquals(new EnCurso(), juego.getEstado());

        for (int i = 0; i < 3; i++) {
            turno.avanzarFase(juego); // Vek, Jugador, Resolucion del turno 2
        }

        assertEquals(new Victoria(), juego.getEstado());
    }
}