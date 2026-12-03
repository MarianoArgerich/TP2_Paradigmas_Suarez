package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.Juego.Derrota;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Juego.Victoria;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.vistas.VistaJuego;

public class ControladorJuego {

    public enum ModoAccion { SELECCIONAR, MOVER, ATACAR }

    private final Juego juego;
    private final VistaJuego vista;
    private Posicion posicionSeleccionada;
    private ModoAccion modoActual = ModoAccion.SELECCIONAR;

    public ControladorJuego(Juego juego, VistaJuego vista) {
        this.juego = juego;
        this.vista = vista;
    }

    public Posicion getPosicionSeleccionada() {
        return this.posicionSeleccionada;
    }

    public ModoAccion getModoActual() {
        return this.modoActual;
    }

    public void alHacerClicEnCasilla(Posicion posicion) {
        try {
            if (modoActual == ModoAccion.SELECCIONAR) {
                this.posicionSeleccionada = posicion;
                ReproductorSonido.reproducir("seleccion.wav");
                vista.mostrarMensaje("Casilla seleccionada.");
            } else if (modoActual == ModoAccion.MOVER) {
                ejecutarMovimiento(posicion);
            } else if (modoActual == ModoAccion.ATACAR) {
                ejecutarAtaque(posicion);
            }
        } catch (RuntimeException e) {
            ReproductorSonido.reproducir("error.wav");
            vista.mostrarError(e.getMessage());
            this.modoActual = ModoAccion.SELECCIONAR;
        }
        vista.actualizar();
    }

    private void ejecutarMovimiento(Posicion destino) {
        if (posicionSeleccionada == null) {
            throw new IllegalStateException("Primero selecciona un Mech.");
        }
        Direccion direccion = posicionSeleccionada.calcularDireccionHacia(destino);
        int distancia = posicionSeleccionada.distanciaA(destino);
        juego.mover(posicionSeleccionada, direccion, distancia);

        ReproductorSonido.reproducir("mover.wav");
        this.posicionSeleccionada = destino;
        this.modoActual = ModoAccion.SELECCIONAR;
        vista.mostrarMensaje("Movimiento realizado.");
    }

    private void ejecutarAtaque(Posicion objetivo) {
        if (posicionSeleccionada == null) {
            throw new IllegalStateException("Primero selecciona un Mech.");
        }
        juego.atacar(posicionSeleccionada, objetivo);

        ReproductorSonido.reproducir("ataque.wav");
        this.modoActual = ModoAccion.SELECCIONAR;
        vista.mostrarMensaje("Ataque ejecutado.");
    }

    public void activarModoMover() {
        if (posicionSeleccionada == null) {
            vista.mostrarError("Selecciona primero la casilla de un Mech.");
            return;
        }
        this.modoActual = ModoAccion.MOVER;
        vista.mostrarMensaje("Haz clic en una casilla alineada para moverte.");
        vista.actualizar();
    }

    public void activarModoAtacar() {
        if (posicionSeleccionada == null) {
            vista.mostrarError("Selecciona primero la casilla de un Mech.");
            return;
        }
        this.modoActual = ModoAccion.ATACAR;
        vista.mostrarMensaje("Haz clic en la casilla objetivo para atacar.");
        vista.actualizar();
    }

    public void deshacerMovimiento() {
        if (posicionSeleccionada == null) {
            vista.mostrarError("Selecciona el Mech cuyo movimiento quieres deshacer.");
            return;
        }
        try {
            juego.deshacerMovimiento(posicionSeleccionada);
            ReproductorSonido.reproducir("seleccion.wav");
            this.posicionSeleccionada = null;
            this.modoActual = ModoAccion.SELECCIONAR;
            vista.mostrarMensaje("Movimiento deshecho.");
        } catch (RuntimeException e) {
            ReproductorSonido.reproducir("error.wav");
            vista.mostrarError(e.getMessage());
        }
        vista.actualizar();
    }

    public void avanzarFase() {
        try {
            juego.avanzarFase();
            ReproductorSonido.reproducir("fase.wav");
            this.posicionSeleccionada = null;
            this.modoActual = ModoAccion.SELECCIONAR;
            vista.mostrarMensaje("Fase actual: " + juego.getNombreFase());

            if (juego.getEstado().equals(new Victoria())) {
                vista.actualizar();
                ReproductorSonido.reproducir("victoria.wav");
                vista.mostrarFinDePartida("¡VICTORIA! Sobreviviste a la invasión Vek.");
                return;
            } else if (juego.getEstado().equals(new Derrota())) {
                vista.actualizar();
                ReproductorSonido.reproducir("derrota.wav");
                vista.mostrarFinDePartida("DERROTA. La red eléctrica o tus Mechs cayeron.");
                return;
            }
        } catch (RuntimeException e) {
            ReproductorSonido.reproducir("error.wav");
            vista.mostrarError(e.getMessage());
        }
        vista.actualizar();
    }
}
