package edu.fiuba.algo3.Unitarios.GeneradorEmergenciaFijo;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.GeneradorEmergencias;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.GeneradorEmergenciasFijo;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class GeneradorEmergenciasFijoTest {

    private static final Posicion POSICION = new Posicion(6, 6);

    @Test
    public void testGenerarAnunciaLaEmergenciaEnLaPosicionConfigurada() {
        Tablero tablero = TableroTestFactory.crearVacio();
        GeneradorEmergencias generador = new GeneradorEmergenciasFijo(POSICION, new Saltador());

        generador.generarEn(tablero);

        assertTrue(tablero.tieneEmergenciaAnunciadaEn(POSICION));
    }

    @Test
    public void testGenerarNoAnunciaEmergenciaEnOtrasPosiciones() {
        Tablero tablero = TableroTestFactory.crearVacio();

        new GeneradorEmergenciasFijo(POSICION, new Saltador()).generarEn(tablero);

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(new Posicion(6, 7)));
    }

    @Test
    public void testGenerarNoHaceAparecerAlVekHastaQueSeResuelvaLaEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();

        new GeneradorEmergenciasFijo(POSICION, saltador).generarEn(tablero);

        assertFalse(tablero.unidadEstaEn(saltador, POSICION));
    }

    @Test
    public void testElVekGeneradoApareceAlResolverLaEmergencia() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Saltador saltador = new Saltador();
        new GeneradorEmergenciasFijo(POSICION, saltador).generarEn(tablero);

        tablero.resolverEmergencia();

        assertTrue(tablero.unidadEstaEn(saltador, POSICION));
    }

    @Test
    public void testGenerarSobreUnaCasillaConUnidadAnunciaLaEmergenciaParaBloquearla() {
        Tablero tablero = TableroTestFactory.crearVacio();
        tablero.colocarUnidad(POSICION, new FabricaCombate().crear());

        new GeneradorEmergenciasFijo(POSICION, new Saltador()).generarEn(tablero);

        assertTrue(tablero.tieneEmergenciaAnunciadaEn(POSICION));
    }

    @Test
    public void testGenerarSobreUnEdificioNoAnunciaEmergencia() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(POSICION, new Edificio());

        new GeneradorEmergenciasFijo(POSICION, new Saltador()).generarEn(tablero);

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(POSICION));
    }

    @Test
    public void testGenerarSobreUnaMontaniaNoAnunciaEmergencia() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(POSICION, new Montania());

        new GeneradorEmergenciasFijo(POSICION, new Saltador()).generarEn(tablero);

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(POSICION));
    }

    @Test
    public void testGenerarSobreAguaNoAnunciaEmergencia() {
        Tablero tablero = TableroTestFactory.crearConTerrenoEn(POSICION, new Agua());

        new GeneradorEmergenciasFijo(POSICION, new Saltador()).generarEn(tablero);

        assertFalse(tablero.tieneEmergenciaAnunciadaEn(POSICION));
    }

    @Test
    public void testGenerarFueraDelTableroNoAnunciaEmergenciaNiLanzaExcepcion() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Posicion fuera = new Posicion(8, 8);

        assertDoesNotThrow(() -> new GeneradorEmergenciasFijo(fuera, new Saltador()).generarEn(tablero));
        assertFalse(tablero.tieneEmergenciaAnunciadaEn(fuera));
    }
}