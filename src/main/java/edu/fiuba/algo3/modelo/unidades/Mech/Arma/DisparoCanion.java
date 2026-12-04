package edu.fiuba.algo3.modelo.unidades.Mech.Arma;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Golpe;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Proyectil;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.ArrayList;
import java.util.List;

public class DisparoCanion extends Arma {


    public DisparoCanion() {
        this.danio = 1;
    }

    public void ejecutarAtaque(Posicion origen, Posicion objetivo, Tablero tablero) {

        Direccion direccion = origen.calcularDireccionHacia(objetivo);
        tablero.aplicarEfecto(origen.siguienteEn(direccion), new Proyectil(direccion, new Golpe(danio, direccion)));
    }

    @Override
    public List<Posicion> obtenerObjetivosValidos(Posicion origen, Tablero tablero) {
        List<Posicion> objetivos = new ArrayList<>();
        for (Direccion dir : direccionesOrtogonales()) {
            Posicion actual = origen.siguienteEn(dir);
            while (tablero.contienePosicion(actual)) {
                objetivos.add(actual);
                actual = actual.siguienteEn(dir);
            }
        }
        return objetivos;
    }
}