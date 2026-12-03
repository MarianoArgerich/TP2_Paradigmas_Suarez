package edu.fiuba.algo3.entrega1.mechTest;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.excepciones.ObjetivoDesalineadoException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.Vek.Vek;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CanionTest {

    private Tablero tablero;
    private Mech canion;

    @BeforeEach
    public void setUp() {
        tablero = TableroTestFactory.crearVacio();
        canion = new FabricaCanion().crear();
    }

    @Test
    public void testCanionDaniaALaPrimeraUnidadEnLineaRecta() {
        tablero.colocarUnidad(new Posicion(2, 2), canion);

        Vek vek = new Luciernaga();
        Posicion ubicacionVek = new Posicion(2, 5);
        tablero.colocarUnidad(ubicacionVek, vek);

        tablero.atacar(new Posicion(2, 2), ubicacionVek);

        assertTrue(vek.suVidaEsIgualA(2));
    }

    @Test
    public void testCanionNoImpactaALasUnidadesDeAtras() {
        tablero.colocarUnidad(new Posicion(2, 2), canion);
        Vek delante = new Luciernaga();
        Vek atras = new Luciernaga();
        tablero.colocarUnidad(new Posicion(2, 4), delante);
        tablero.colocarUnidad(new Posicion(2, 7), atras);

        tablero.atacar(new Posicion(2, 2), new Posicion(2, 7));

        assertTrue(delante.suVidaEsIgualA(2));
        assertTrue(atras.suVidaEsIgualA(3));
    }

    @Test
    public void testUnaMontaniaFrenaElDisparoDelCanion() {
        tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(2, 4), new Montania());
        tablero.colocarUnidad(new Posicion(2, 2), canion);
        Vek atras = new Luciernaga();
        tablero.colocarUnidad(new Posicion(2, 7), atras);

        tablero.atacar(new Posicion(2, 2), new Posicion(2, 7));

        assertTrue(atras.suVidaEsIgualA(3));
    }

    @Test
    public void testUnEdificioFrenaElDisparoDelCanion() {
        tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(2, 4), new Edificio());
        tablero.colocarUnidad(new Posicion(2, 2), canion);
        Vek atras = new Luciernaga();
        tablero.colocarUnidad(new Posicion(2, 7), atras);

        tablero.atacar(new Posicion(2, 2), new Posicion(2, 7));

        assertTrue(atras.suVidaEsIgualA(3));
    }

    @Test
    public void testCanionQueNoEncuentraNadaEnLaLineaNoFalla() {
        tablero.colocarUnidad(new Posicion(2, 2), canion);

        assertDoesNotThrow(() -> tablero.atacar(new Posicion(2, 2), new Posicion(2, 7)));
    }

    @Test
    public void testCanionEmpujaUnaCasillaALaUnidadImpactada() {
        tablero.colocarUnidad(new Posicion(2, 2), canion);
        Vek vek = new Luciernaga();
        tablero.colocarUnidad(new Posicion(2, 5), vek);

        tablero.atacar(new Posicion(2, 2), new Posicion(2, 5));

        assertTrue(tablero.unidadEstaEn(vek, new Posicion(2, 6)));
    }

    @Test
    public void testCanionNoPuedeDispararFueraDeLineaRecta() {
        tablero.colocarUnidad(new Posicion(2, 2), canion);

        assertThrows(ObjetivoDesalineadoException.class, () -> tablero.atacar(new Posicion(2, 2), new Posicion(4, 3)));
    }
}