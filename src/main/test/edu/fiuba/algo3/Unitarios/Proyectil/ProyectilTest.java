package edu.fiuba.algo3.Unitarios.Proyectil;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Disparo;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Proyectil;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ProyectilTest {

    private Tablero tablero;

    @BeforeEach
    public void setUp() {
        tablero = TableroTestFactory.crearVacio();
    }

    @Test
    public void proyectilAtraviesaCasillaVaciaEImpactaEnLaSiguiente() {
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 0), mech);

        tablero.aplicarEfecto(new Posicion(1, 0), new Proyectil(new Derecha(), new Disparo(1)));

        assertTrue(mech.suVidaEsIgualA(2));
    }

    @Test
    public void proyectilSeDetieneEnCasillaConUnidadYLaDania() {
        Mech mechAdelante = new FabricaCombate().crear();
        Mech mechAtras = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(1, 0), mechAdelante);
        tablero.colocarUnidad(new Posicion(2, 0), mechAtras);

        tablero.aplicarEfecto(new Posicion(1, 0), new Proyectil(new Derecha(), new Disparo(1)));

        assertTrue(mechAdelante.suVidaEsIgualA(2));
    }

    @Test
    public void proyectilDetenidoEnCasillaConUnidadNoDaniaALaSiguienteUnidadEnEsaDireccion() {
        Mech mechAdelante = new FabricaCombate().crear();
        Mech mechAtras = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(1, 0), mechAdelante);
        tablero.colocarUnidad(new Posicion(2, 0), mechAtras);

        tablero.aplicarEfecto(new Posicion(1, 0), new Proyectil(new Derecha(), new Disparo(1)));

        assertTrue(mechAtras.suVidaEsIgualA(3));
    }

    @Test
    public void proyectilImpactaEnEdificioSinAlcanzarLaUnidadPosteriorDaniaElEdificio() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(1, 0), new Edificio());
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 0), mech);
        int energia = tablero.getEnergia();

        tablero.aplicarEfecto(new Posicion(0, 0), new Proyectil(new Derecha(), new Disparo(1)));

        assertEquals(energia - 1, tablero.getEnergia());
    }

    @Test
    public void proyectilImpactaEnEdificioSinAlcanzarLaUnidadPosteriorNoAlcanzaLaUnidadPosterior() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(1, 0), new Edificio());
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 0), mech);
        int energia = tablero.getEnergia();

        tablero.aplicarEfecto(new Posicion(0, 0), new Proyectil(new Derecha(), new Disparo(1)));

        assertTrue(mech.suVidaEsIgualA(3));
    }

    @Test
    public void proyectilSeDetieneEnUnaMontaniaSinAlcanzarLaUnidadPosterior() {
        Tablero tablero = TableroTestFactory.crearConOcupanteEn(new Posicion(1, 0), new Montania());
        Mech mech = new FabricaCombate().crear();
        tablero.colocarUnidad(new Posicion(2, 0), mech);

        tablero.aplicarEfecto(new Posicion(0, 0), new Proyectil(new Derecha(), new Disparo(1)));

        assertTrue(mech.suVidaEsIgualA(3));
    }
}