package edu.fiuba.algo3.Unitarios;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Golpe;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.excepciones.CasillaInvalidaException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class GolpeTest {
    @Test
    public void test01ElGolpeDeDosPuntosReduceLaVidaDelMechAUnPuntoSinDestruirlo() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        origen.aceptar(new Golpe(2, new Derecha()), tablero);
        assertTrue(mech.suVidaEsIgualA(1));
    }

    @Test
    public void test02ElGolpeDeDosPuntosDaniaAlMechYLoEmpujaUnaCasillaHaciaLaDerecha() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        origen.aceptar(new Golpe(2, new Derecha()), tablero);
        assertTrue(destino.tieneUnidad(mech));
    }


    @Test
    public void test04ElGolpeDeTresPuntosDestruyeAlMechSinEmpujarloHastaLaCasillaDeDestino() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        origen.aceptar(new Golpe(3, new Derecha()), tablero);
        assertFalse(destino.tieneUnidad(mech));
    }

    @Test
    public void test05ElGolpeDeTresPuntosDestruyeAlMechYDejaVaciaLaCasillaDeOrigen() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        origen.aceptar(new Golpe(3, new Derecha()), tablero);
        assertFalse(destino.tieneUnidad(mech));
    }

    @Test
    public void test06ElGolpeDaniaUnEdificioYLaRedPierdeUnPuntoDeEnergia() {

        Casilla edificio = new Casilla(new Posicion(0, 0));
        edificio.colocarOcupante(new Edificio());
        Tablero tablero = new Tablero(List.of(edificio));
        int energia = tablero.getEnergia();
        Golpe golpe = new Golpe(2, new Derecha());
        edificio.aceptar(golpe, tablero);

        assertEquals(energia - 1, tablero.getEnergia());
    }

}
