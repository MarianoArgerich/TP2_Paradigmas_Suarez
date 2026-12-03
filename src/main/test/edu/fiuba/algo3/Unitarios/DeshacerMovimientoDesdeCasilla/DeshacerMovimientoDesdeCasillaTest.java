package edu.fiuba.algo3.Unitarios.DeshacerMovimientoDesdeCasilla;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones.DeshacerMovimientoDesdeCasilla;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.direccion.Derecha;
import edu.fiuba.algo3.modelo.excepciones.NoSePuedeDeshacerMovimiento;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class DeshacerMovimientoDesdeCasillaTest {
    @Test
    public void test01AlDeshacerElMovimientoDesdeLaCasillaDestinoDondeSeMovioElMechEsteRegresaALaCasillaAnteriorEnQueEstaba() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = new FabricaCombate().crear();
        origen.colocarOcupante(mech);
        tablero.mover(new Posicion(0, 0), new Derecha(), 1);

        destino.aceptar(new DeshacerMovimientoDesdeCasilla(destino, tablero));

        assertTrue(origen.tieneUnidad(mech));
    }

    @Test
    public void test02AlDeshacerElMovimientoDelMechDejaVaciaLaCasillaDondeEstaba() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = new FabricaCombate().crear();
        origen.colocarOcupante(mech);
        tablero.mover(new Posicion(0, 0), new Derecha(), 1);
        destino.aceptar(new DeshacerMovimientoDesdeCasilla(destino, tablero));

        assertFalse(destino.tieneUnidad(mech));
    }

    @Test
    public void test03LanzaUnaExcepcionAlIntentarDeshacerElMovimientoDeUnMechQueNoSeMovio() {
        Casilla casillaActual = new Casilla(new Posicion(0, 0));
        Mech mech = new FabricaCombate().crear();
        casillaActual.colocarOcupante(mech);
        Tablero tablero = new Tablero(List.of(casillaActual));

        assertThrows(NoSePuedeDeshacerMovimiento.class,
                () -> mech.aceptar(new DeshacerMovimientoDesdeCasilla(casillaActual, tablero)));
    }

}
