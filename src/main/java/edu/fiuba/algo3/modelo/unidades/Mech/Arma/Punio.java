package edu.fiuba.algo3.modelo.unidades.Mech.Arma;

import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.Golpe;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;

import java.util.ArrayList;
import java.util.List;

public class Punio extends Arma {

    public Punio() {
        this.danio = 2;
    }

    public void ejecutarAtaque(Posicion origen, Posicion objetivo, Tablero tablero) {
        Direccion direccionGolpe = origen.calcularDireccionHacia(objetivo);
        origen.validarAdyacenciaCon(objetivo);
        tablero.aplicarEfecto(objetivo, new Golpe(danio, direccionGolpe));
    }

    @Override
    public List<Posicion> obtenerObjetivosValidos(Posicion origen, Tablero tablero) {
        List<Posicion> objetivos = new ArrayList<>();
        for (Direccion dir : direccionesOrtogonales()) {
            Posicion adyacente = origen.siguienteEn(dir);
            if (tablero.contienePosicion(adyacente)) {
                objetivos.add(adyacente);
            }
        }
        return objetivos;
    }
}
