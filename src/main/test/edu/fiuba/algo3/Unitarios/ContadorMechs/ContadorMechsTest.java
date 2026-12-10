package edu.fiuba.algo3.Unitarios.ContadorMechs;

import edu.fiuba.algo3.modelo.Ocupante.SinOcupante;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones.ContadorMechs;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCombate;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ContadorMechsTest {

    @Test
    public void test01VisitanteIgnoraOcupantesQueNoSonMechs() {
        ContadorMechs contador = new ContadorMechs();
        new SinOcupante().aceptar(contador);
        new Edificio().aceptar(contador);
        new Montania().aceptar(contador);
        new Saltador().aceptar(contador);
        assertEquals(0, contador.cantidad());
    }

    @Test
    public void test02ElVisitanteVisitaDosMechYActualizaSuContadorCorrectamente() {
        ContadorMechs contador = new ContadorMechs();
        new FabricaCombate().crear().aceptar(contador);
        new FabricaCombate().crear().aceptar(contador);
        assertEquals(2, contador.cantidad());
    }
}
