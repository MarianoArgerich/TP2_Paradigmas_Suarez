package edu.fiuba.algo3.controllers;

import edu.fiuba.algo3.modelo.Juego.Derrota;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Juego.Victoria;
import edu.fiuba.algo3.modelo.direccion.Direccion;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.vistas.VistaJuego;
import edu.fiuba.algo3.vistas.ReproductorSonido;

public class ControladorJuego {

    public enum ModoAccion { SELECCIONAR, MOVER, ATACAR }

    private final Juego juego;
    private final VistaJuego vista;
    private Posicion posicionSeleccionada;
    private ModoAccion modoActual = ModoAccion.SELECCIONAR;
    private final ReproductorSonido sonido;


    public ControladorJuego(Juego juego, VistaJuego vista, ReproductorSonido sonido) {
        this.juego = juego;
        this.vista = vista;
        this.sonido = sonido;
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
                vista.mostrarMensaje("Casilla seleccionada.");
            } else if (modoActual == ModoAccion.MOVER) {
                ejecutarMovimiento(posicion);
            } else if (modoActual == ModoAccion.ATACAR) {
                ejecutarAtaque(posicion);
            }
        } catch (RuntimeException e) {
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

        this.posicionSeleccionada = destino;
        this.modoActual = ModoAccion.SELECCIONAR;
        vista.mostrarMensaje("Movimiento realizado.");
    }

    private void ejecutarAtaque(Posicion objetivo) {
        if (posicionSeleccionada == null) {
            throw new IllegalStateException("Primero selecciona un Mech.");
        }
        int veksAntes = juego.getVeksEliminados();
        juego.atacar(posicionSeleccionada, objetivo);

        sonido.reproducirDisparo();
        if (juego.getVeksEliminados() > veksAntes) {
            sonido.muerte();
        }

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
            this.posicionSeleccionada = null;
            this.modoActual = ModoAccion.SELECCIONAR;
            vista.mostrarMensaje("Movimiento deshecho.");
        } catch (RuntimeException e) {
            vista.mostrarError(e.getMessage());
        }
        vista.actualizar();
    }

    public void avanzarFase() {
        try {
            int veksAntes = juego.getVeksEliminados();
            int mechsAntes = juego.getTablero().cantidadDeMechsVivos();

            juego.avanzarFase();

            if (juego.getVeksEliminados() > veksAntes
                    || juego.getTablero().cantidadDeMechsVivos() < mechsAntes) {
                sonido.muerte();
            }

            this.posicionSeleccionada = null;
            this.modoActual = ModoAccion.SELECCIONAR;
            vista.mostrarMensaje("Fase actual: " + juego.getNombreFase());

            if (juego.getEstado().equals(new Victoria())) {
                vista.actualizar();
                sonido.detenerMusica();
                sonido.reproducirVictoria();
                vista.mostrarFinDePartida("¡VICTORIA! Sobreviviste a la invasión Vek.\n\n"
                        + "Vek eliminados: " + juego.getVeksEliminados() + "\n"
                        + "Red Eléctrica final: " + juego.getEnergia());
                return;
            } else if (juego.getEstado().equals(new Derrota())) {
                vista.actualizar();
                sonido.detenerMusica();
                sonido.reproducirDerrota();
                vista.mostrarFinDePartida("DERROTA. La red eléctrica o tus Mechs cayeron.\n\n"
                        + "Vek eliminados: " + juego.getVeksEliminados() + "\n"
                        + "Red Eléctrica final: " + juego.getEnergia());
                return;
            }
        } catch (RuntimeException e) {
            vista.mostrarError(e.getMessage());
        }
        vista.actualizar();
    }

    public void salir() {
        vista.confirmarSalida();
    }
}
