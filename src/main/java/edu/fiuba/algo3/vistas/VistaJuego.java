package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorJuego;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.vistas.componentes.BarraAccionesVista;
import edu.fiuba.algo3.vistas.componentes.BarraSuperiorVista;
import edu.fiuba.algo3.vistas.componentes.PanelDetalle;
import javafx.scene.control.Alert;
import javafx.scene.layout.BorderPane;
import javafx.application.Platform;
import javafx.stage.Stage;

public class VistaJuego extends BorderPane {

    private final Juego juego;
    private final ControladorJuego controlador;
    private final BarraSuperiorVista barraSuperior;
    private final VistaTablero vistaTablero;
    private final PanelDetalle panelDetalle;
    private final BarraAccionesVista barraAcciones;


    public VistaJuego(Juego juego, Runnable alReiniciar) {
        this.juego = juego;
        this.controlador = new ControladorJuego(juego, this);

        this.barraSuperior = new BarraSuperiorVista();
        this.vistaTablero = new VistaTablero(controlador);
        this.panelDetalle = new PanelDetalle();
        this.barraAcciones = new BarraAccionesVista(controlador, alReiniciar);

        this.setStyle("-fx-background-color: #121417;");
        this.setTop(barraSuperior);
        this.setCenter(vistaTablero);
        this.setRight(panelDetalle);
        this.setBottom(barraAcciones);

        actualizar();
    }

    public void actualizar() {
        Posicion seleccionada = controlador.getPosicionSeleccionada();
        Casilla casillaSeleccionada = (seleccionada != null)
                ? juego.getTablero().getCasilla(seleccionada)
                : null;

        barraSuperior.actualizar(juego);
        vistaTablero.actualizar(juego.getTablero(), seleccionada);
        panelDetalle.actualizar(casillaSeleccionada);
        barraAcciones.actualizarModo(controlador.getModoActual());
    }

    public void mostrarMensaje(String texto) {
        barraAcciones.mostrarMensaje(texto);
    }

    public void mostrarError(String texto) {
        barraAcciones.mostrarError(texto);
    }

    public void mostrarFinDePartida(String texto) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Fin de la Partida");
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();

        Stage ventana = (Stage) this.getScene().getWindow();
        ventana.close();
    }
}
