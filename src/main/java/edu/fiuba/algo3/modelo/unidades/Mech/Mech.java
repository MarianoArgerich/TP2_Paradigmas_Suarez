package edu.fiuba.algo3.modelo.unidades.Mech;

import edu.fiuba.algo3.modelo.Tablero.Tablero;

import edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones.VisitanteDeAcciones;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.ExploradorMovimientoMech;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.direccion.*;
import edu.fiuba.algo3.modelo.excepciones.AtaqueInvalidoException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arco;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arma;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.DisparoCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Punio;
import edu.fiuba.algo3.modelo.unidades.Mech.Estado.Estado;
import edu.fiuba.algo3.modelo.unidades.Mech.Estado.InicioTurno;
import edu.fiuba.algo3.modelo.unidades.Mech.Estado.Movido;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.capacidades.Atacante;
import edu.fiuba.algo3.modelo.unidades.capacidades.DeshaceMovimiento;

import java.util.ArrayList;
import java.util.List;

public class Mech extends Unidad implements DeshaceMovimiento, Atacante {

    private final Arma arma;
    private Estado estado;

    public Mech(int vidaMax, int movimiento, Arma arma) {
        super(vidaMax, movimiento);
        this.arma = arma;
        this.estado = new InicioTurno();
    }

    public void cambiarEstado(Estado estado) {
        this.estado = estado;
    }

    @Override
    public void registrarMovimientoDesde(Posicion posicion) {
        this.estado = new Movido(posicion);
    }

    @Override
    public void atacar(Posicion origen, Posicion posicionObjetivo, Tablero tablero) {
        this.estado.atacar(this, this.arma, origen, posicionObjetivo, tablero);
    }

    public void deshacerMovimientoDesde(Casilla casillaActual, Tablero tablero){
        this.estado.deshacerMovimiento(this, casillaActual, tablero);
    }

    @Override
    public void moverDesde(Casilla origen, Direccion direccion, int distancia, Tablero tablero) {
        this.estado.mover(this, origen, direccion, distancia, tablero);
    }

    public void ejecutarDesplazamiento(Casilla origen, Direccion direccion, int distancia, Tablero tablero){
        super.moverDesde(origen, direccion, distancia, tablero);
    }

    @Override
    public void verificarAtaqueEnAgua() {
        throw new AtaqueInvalidoException("Un Mech en el Agua no puede atacar");
    }

    @Override
    public void aceptar(VisitanteDeAcciones visitante) {
        visitante.visitar(this);
    }

    public void reiniciarTurno() {
        this.estado = new InicioTurno();
    }

    public Arma getArma() {
        return arma;
    }

    public List<Posicion> obtenerCasillasAlcanzables(Posicion origen, Tablero tablero) {
        return this.estado.obtenerCasillasAlcanzables(this, origen, tablero);
    }

    public List<Posicion> explorarCasillasAlcanzables(Posicion origen, Tablero tablero) {
        List<Posicion> alcanzables = new ArrayList<>();
        List<Direccion> direcciones = List.of(new Arriba(), new Abajo(), new Izquierda(), new Derecha());
        for (Direccion dir : direcciones) {
            new ExploradorMovimientoMech(origen, dir, this.getRangoDeMovimiento(), alcanzables).explorarEn(tablero);
        }
        return alcanzables;
    }

    public List<Posicion> obtenerObjetivosValidos(Posicion origen, Terreno terreno, Tablero tablero) {
        try {
            this.verificarAtaqueEn(terreno);
        } catch (AtaqueInvalidoException e) {
            return List.of();
        }
        return this.estado.obtenerObjetivosValidos(this.arma, origen, tablero);
    }
}
