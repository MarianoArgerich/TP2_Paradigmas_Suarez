package edu.fiuba.algo3.modelo.Tablero;


import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.EmergenciaAnunciada;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.SinEmergencia;
import edu.fiuba.algo3.modelo.Turno.Fases.Emergencia.AparicionVek;

import edu.fiuba.algo3.modelo.Visitante.VisitanteDeAcciones.*;
import edu.fiuba.algo3.modelo.Visitante.VisitanteDeTablero.VisitanteDeTablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.excepciones.CasillaInvalidaException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.redElectrica.RedElectrica;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.Vek.IA.AtaqueAnunciado;
import edu.fiuba.algo3.modelo.unidades.Vek.Vek;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Tablero {

    private final List<Casilla> casillas;
    private final RedElectrica redElectrica;
    private final List<AtaqueAnunciado> ataquesAnunciados = new ArrayList<>();
    private AparicionVek emergenciaActual = new SinEmergencia();
    private final ContadorVeks veksTotales = new ContadorVeks();

    public Tablero(List<Casilla> casillas){
        this.casillas = casillas;
        this.redElectrica = new RedElectrica();
        this.registrarVeksActuales();
    }

    public void aplicarEfecto(Posicion posicion, VisitanteDeTablero visitante) {
        Casilla casilla;
        try {
            casilla = casillaEn(posicion);
        } catch (CasillaInvalidaException e) {
            return;
        }
        casilla.aceptar(visitante, this);
    }

    private Casilla casillaEn(Posicion posicion) {
        for (Casilla casilla : casillas) {
            if (casilla.estaEn(posicion)) {
                return casilla;
            }
        }
        throw new CasillaInvalidaException("No se encontro la casilla con esa posicion");
    }

    public void transferirOcupanteA(Casilla origen, Posicion destino) {
        origen.transferirOcupanteA(casillaEn(destino));
    }

    public void colocarUnidad(Posicion posicion, Unidad unidad) {
        casillaEn(posicion).colocarOcupante(unidad);
        unidad.aceptar(this.veksTotales);
    }

    public void mover(Posicion origen, Direccion direccion, int distancia) {
        casillaEn(origen).moverOcupante(direccion, distancia, this);
    }

    public void atacar(Posicion origen, Posicion objetivo) {
        casillaEn(origen).ejecutarAtaque(objetivo, this);
    }

    public boolean unidadEstaEn(Unidad unidad, Posicion posicion) {
        for (Casilla casilla : casillas) {
            if (casilla.estaEn(posicion) && casilla.tieneUnidad(unidad)) {
                return true;
            }
        }
        return false;
    }

    public void anunciarAtaque(Vek atacante, Direccion direccion) {
        this.ataquesAnunciados.add(new AtaqueAnunciado(atacante, direccion));

    }

    public void deshacerMovimiento(Posicion posicionActual) {
        casillaEn(posicionActual).deshacerMovimientoOcupante(this);
    }

    public void reducirRedElectrica() {
        this.redElectrica.reducirEnergia();
    }

    public List<Posicion> obtenerPosicionesDeEdificios() {
        List<Posicion> posiciones = new ArrayList<>();
        for (Casilla casilla : casillas) {
            casilla.agregarPosicionDeEdificioA(posiciones);
        }
        return posiciones;
    }

    public void resolverAtaques() {
        for (AtaqueAnunciado ataque : ataquesAnunciados) {
            ataque.resolver(this);
        }
        ataquesAnunciados.clear();
    }

    public void ejecutarAtaqueVek(Vek atacante, Direccion direccion) {
        for (Casilla casilla : casillas) {
            if (casilla.tieneUnidad(atacante)) {
                casilla.ejecutarAtaqueVek(atacante, direccion, this);
                return;
            }
        }
    }

    public void resolverEmergencia() {
        this.emergenciaActual.resolver(this);
        this.emergenciaActual = new SinEmergencia();
        this.registrarVeksActuales();
    }

    public void anunciarEmergencia(Vek vek) {
        List<Posicion> candidatas = obtenerPosicionesDisponiblesParaEmergencia();
        if(candidatas.isEmpty()){
            return;
        }
        Collections.shuffle(candidatas, new Random());

        casillaEn(candidatas.get(0)).validarEmergencia();
        this.emergenciaActual = new EmergenciaAnunciada(candidatas.get(0), vek);
    }

    public void anunciarEmergencia(Posicion posicion, Vek vek) {
        try {
            casillaEn(posicion).validarEmergencia();
        } catch (CasillaInvalidaException e) {
            return;
        }
        this.emergenciaActual = new EmergenciaAnunciada(posicion, vek);
    }

    public List<Posicion> obtenerPosicionesDisponiblesParaEmergencia(){
        List<Posicion> posiciones = new ArrayList<>();
        for (Casilla casilla : casillas) {
            casilla.agregarPosicionCandidataParaEmergenciaA(posiciones);
        }
        return posiciones;
    }

    public void aplicarEnOcupante(Posicion posicion, VisitanteDeAcciones visitante) {
        Casilla casilla;
        try {
            casilla = casillaEn(posicion);
        } catch (CasillaInvalidaException e) {
            return;
        }
        casilla.aceptar(visitante);
    }

    public int getEnergia(){
        return this.redElectrica.getEnergia();
    }

    public boolean vekAmenazaEnDireccion(Vek atacante, Direccion direccion, Posicion posicionObjetivo) {
        for (Casilla casilla : casillas) {
            if (casilla.tieneUnidad(atacante)) {
                return casilla.amenazaPosicion(atacante, direccion, posicionObjetivo, this);
            }
        }
        return false;
    }


    public boolean tieneAtaqueAnunciadoEn(Posicion posicion) {
        for (AtaqueAnunciado ataque : ataquesAnunciados) {
            if (ataque.amenazaA(posicion, this)) {
                return true;
            }
        }
        return false;
    }

    public boolean tieneEmergenciaAnunciadaEn(Posicion posicion) {
        return this.emergenciaActual.estaEn(posicion);
    }

    public void ejecutarTurnoVeks() {
        List<Vek> yaActuaron = new ArrayList<>();
        for (Casilla casilla : casillas) {
            casilla.ejecutarTurnoVek(this, yaActuaron);
        }
    }

    public void reiniciarTurnoMechs() {
        for (Casilla casilla : casillas) {
            casilla.reiniciarTurnoMech();
        }
    }

    public int cantidadDeMechsVivos() {
        ContadorMechs contador = new ContadorMechs();
        for (Casilla casilla : casillas) {
            casilla.aceptar(contador);
        }
        return contador.cantidad();
    }


    public Casilla getCasilla(Posicion posicion) {
        return this.casillaEn(posicion);
    }

    private void registrarVeksActuales() {
        for (Casilla casilla : casillas) {
            casilla.aceptar(this.veksTotales);
        }
    }

    private int cantidadDeVeksVivos() {
        ContadorVeks veksVivos = new ContadorVeks();
        for (Casilla casilla : casillas) {
            casilla.aceptar(veksVivos);
        }
        return veksVivos.cantidad();
    }

    public int cantidadDeVeksEliminados() {
        return this.veksTotales.cantidad() - this.cantidadDeVeksVivos();
    }

    public boolean contienePosicion(Posicion posicion) {
        for (Casilla casilla : casillas) {
            if (casilla.estaEn(posicion)) {
                return true;
            }
        }
        return false;
    }

    public List<Posicion> casillasAlcanzablesDesde(Posicion origen) {
        BuscadorAlcanzables buscador = new BuscadorAlcanzables(origen, this);
        this.aplicarEnOcupante(origen, buscador);
        return buscador.obtenerResultados();
    }

    public List<Posicion> objetivosValidosDesde(Posicion origen) {
        try {
            Casilla casilla = casillaEn(origen);
            BuscadorObjetivos buscador = new BuscadorObjetivos(origen, casilla.getTerreno(), this);
            casilla.aceptar(buscador);
            return buscador.obtenerResultados();
        } catch (CasillaInvalidaException e) {
            return List.of();
        }
    }
}
