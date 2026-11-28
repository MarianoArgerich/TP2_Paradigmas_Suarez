package edu.fiuba.algo3.Unitarios;

import edu.fiuba.algo3.TableroTestFactory;
import edu.fiuba.algo3.modelo.Ocupante.Ocupante;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones.AtaqueDesdeCasilla;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.Terreno.Suelo;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class AtaqueDesdeCasillaTest {
    @Test
    public void test01UnMechAtacaEjecutaElAtaqueDesdeUnaCasillaHaciendoDanioAlObjetivo() {
        Tablero tablero = TableroTestFactory.crearVacio();

        Mech atacante = Mech.combate();
        tablero.colocarUnidad(new Posicion(1, 0), atacante);

        Mech atacado = Mech.combate();
        tablero.colocarUnidad(new Posicion(2, 0), atacado);


        AtaqueDesdeCasilla ataque = new AtaqueDesdeCasilla(new Posicion(1, 0), new Posicion(2, 0), tablero, new Suelo());

        atacante.aceptar(ataque);

        assertTrue(atacado.suVidaEsIgualA(1));
    }

    @Test
    public void test02UnVekAtacaEjecutaElAtaqueDesdeUnaCasillaHaciendoDanioAlObjetivo() {
        Tablero tablero = TableroTestFactory.crearVacio();
        Mech objetivo = Mech.combate();
        tablero.colocarUnidad(new Posicion(1, 0), objetivo);

        new Saltador().aceptar(new AtaqueDesdeCasilla(new Posicion(0, 0), new Posicion(1, 0), tablero, new Suelo()));

        assertTrue(objetivo.suVidaEsIgualA(1));
    }

    @Test
    public void test03LanzaExcepcionCuandoSeIntentaAtacarDesdeUnaCasillaVacia() {
        Posicion origen = new Posicion(0, 0);
        Casilla casilla = new Casilla(origen);
        Tablero tablero = new Tablero(List.of(casilla));

        AtaqueDesdeCasilla ataque = new AtaqueDesdeCasilla(origen, new Posicion(1, 0), tablero, new Suelo());

        assertThrows(AtaqueInvalidoException.class, () -> {
            casilla.aceptar(ataque);
        });
    }

    @Test
    public void test04LanzaExcepcionCuandoSeIntentaAtacarDesdeUnaCasillaConUnObstaculo() {
        Posicion origen = new Posicion(0, 0);
        Casilla casilla = new Casilla(origen);
        casilla.colocarOcupante(new Edificio());
        Tablero tablero = new Tablero(List.of(casilla));

        AtaqueDesdeCasilla ataque = new AtaqueDesdeCasilla(origen, new Posicion(1, 0), tablero, new Suelo());

        assertThrows(AtaqueInvalidoException.class, () -> {
            casilla.aceptar(ataque);
        });
    }





}
