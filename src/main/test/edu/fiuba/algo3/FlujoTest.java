package edu.fiuba.algo3;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Terreno.Acido;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.FabricaCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import edu.fiuba.algo3.modelo.unidades.Vek.Vek;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FlujoTest {

    private Tablero tablero;
    private Mech mechCanion;
    private Vek luciernaga;
    @Test
    public void test01(){

        Posicion atacante = new Posicion(1, 2);
        Posicion objetivo = new Posicion(3, 2);
        Posicion acido = new Posicion(4, 2);

        mechCanion = new FabricaCanion().crear();
        luciernaga = new Luciernaga();

        tablero = TableroTestFactory.iniciar()
                .conTerrenoEn(acido, new Acido())
                .conOcupanteEn(objetivo, luciernaga)
                .conOcupanteEn(atacante, mechCanion)
                .construir();


        tablero.atacar(atacante,objetivo);
        tablero.reiniciarTurnoMechs();

        tablero.atacar(atacante,objetivo);

        assertTrue(luciernaga.suVidaEsIgualA(0));
    }
}