package edu.fiuba.algo3.Unitarios;

import edu.fiuba.algo3.modelo.Ocupante.Ocupante;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.DesplazamientoUnidad;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.excepciones.YaSeMovioException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

public class DesplazamientoUnidadTest {
    @Test
    public void test01ElMechSeDesplazaDosCasillasVaciasHaciaLaDerechaYQuedaEnLaCasillaDeDestino() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla intermedia = new Casilla(new Posicion(1, 0));
        Casilla destino = new Casilla(new Posicion(2, 0));
        Tablero tablero = new Tablero(List.of(origen, intermedia, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        intermedia.aceptar(new DesplazamientoUnidad(origen, mech, new Derecha(), 2), tablero);
        assertTrue(destino.tieneUnidad(mech));
    }

    @Test
    public void test02AlDesplazarElMechDosCasillasHaciaLaDerechaLaCasillaDeOrigenQuedaVacia() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla intermedia = new Casilla(new Posicion(1, 0));
        Casilla destino = new Casilla(new Posicion(2, 0));
        Tablero tablero = new Tablero(List.of(origen, intermedia, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        intermedia.aceptar(new DesplazamientoUnidad(origen, mech, new Derecha(), 2), tablero);
        assertFalse(origen.tieneUnidad(mech));
    }

    @Test
    public void test03AlDesplazarElMechDosCasillasHaciaLaDerechaQuedaRegistradoQueYaSeMovioYNoPuedeVolverAMoverse() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla intermedia = new Casilla(new Posicion(1, 0));
        Casilla destino = new Casilla(new Posicion(2, 0));
        Tablero tablero = new Tablero(List.of(origen, intermedia, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        intermedia.aceptar(new DesplazamientoUnidad(origen, mech, new Derecha(), 2), tablero);
        assertThrows(YaSeMovioException.class, () -> mech.moverDesde(destino, new Derecha(), 1, tablero));
    }

}
