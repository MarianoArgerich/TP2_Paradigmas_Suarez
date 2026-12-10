package edu.fiuba.algo3.Unitarios.ContaminarOcupante;

import edu.fiuba.algo3.modelo.Ocupante.SinOcupante;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones.ContaminarOcupante;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ContaminarOcupanteTest {
    @Test
    public void test01ElVisitanteVisitaAlMechContaminandolo() {
        ContaminarOcupante visitante = new ContaminarOcupante();
        Mech mech = new FabricaCombate().crear();
        Casilla casilla = new Casilla(new Posicion(0, 0));

        mech.aceptar(visitante);
        mech.recibirDanio(1, casilla);

        assertTrue(mech.suVidaEsIgualA(1));
    }

    @Test
    public void test02ElVisitanteVisitaAlVekContaminandolo() {
        Saltador vek = new Saltador();
        Casilla casilla = new Casilla(new Posicion(0, 0));
        vek.aceptar(new ContaminarOcupante());
        vek.recibirDanio(1, casilla);
        assertTrue(vek.suVidaEsIgualA(0));
    }

    @Test
    public void test03VisitanteNoContaminaCasillasVaciasNiObstaculos() {
        ContaminarOcupante visitante = new ContaminarOcupante();
        assertDoesNotThrow(() -> {
            new SinOcupante().aceptar(visitante);
            new Edificio().aceptar(visitante);
            new Montania().aceptar(visitante);
        });
    }
}
