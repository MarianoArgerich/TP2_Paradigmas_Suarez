package edu.fiuba.algo3.Unitarios;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.Visitante.Empuje;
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

public class EmpujeTest {
    @Test
    public void test01ElEmpujeMueveElMechUnaCasillaHaciaLaDerechaYDejaVaciaLaCasillaDeOrigen() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        origen.aceptar(new Empuje(new Derecha()), tablero);
        assertFalse(origen.tieneUnidad(mech));
    }

    @Test
    public void test02ElEmpujeMueveElMechUnaCasillaHaciaLaDerechaHastaLaCasillaDeDestino() {
        Casilla origen = new Casilla(new Posicion(0, 0));
        Casilla destino = new Casilla(new Posicion(1, 0));
        Tablero tablero = new Tablero(List.of(origen, destino));
        Mech mech = Mech.combate();
        origen.colocarOcupante(mech);
        origen.aceptar(new Empuje(new Derecha()), tablero);
        assertTrue(destino.tieneUnidad(mech));
    }

}
