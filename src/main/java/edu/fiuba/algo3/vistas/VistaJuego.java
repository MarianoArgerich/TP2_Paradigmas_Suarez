package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorJuego;
import edu.fiuba.algo3.modelo.Juego.Juego;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class VistaJuego extends BorderPane {

    private final Juego juego;
    private final ControladorJuego controlador;
    private final VistaTablero vistaTablero;

    private final Label lblEnergia = new Label();
    private final Label lblTurno = new Label();
    private final Label lblFase = new Label();
    private final Label lblMensaje = new Label("Selecciona un Mech para comenzar.");

    public VistaJuego(Juego juego, Runnable alReiniciar) {
        this.juego = juego;
        this.controlador = new ControladorJuego(juego, this);
        this.vistaTablero = new VistaTablero(controlador);

        this.setStyle("-fx-background-color: #121417;");
        this.setTop(crearBarraSuperior());
        this.setCenter(vistaTablero);
        this.setBottom(crearBarraInferior(alReiniciar));

        actualizar();
    }

    private HBox crearBarraSuperior() {
        String estiloInfo = "-fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold;";
        lblEnergia.setStyle("-fx-text-fill: #ffd166; -fx-font-size: 15px; -fx-font-weight: bold;");
        lblTurno.setStyle(estiloInfo);
        lblFase.setStyle("-fx-text-fill: #4cc9f0; -fx-font-size: 15px; -fx-font-weight: bold;");

        HBox barra = new HBox(30, lblEnergia, lblTurno, lblFase);
        barra.setAlignment(Pos.CENTER);
        barra.setPadding(new Insets(12));
        barra.setStyle("-fx-background-color: #212529;");
        return barra;
    }

    private VBox crearBarraInferior(Runnable alReiniciar) {
        Button btnMover = new Button("Mover");
        Button btnAtacar = new Button("Atacar");
        Button btnDeshacer = new Button("Deshacer Mov.");
        Button btnAvanzar = new Button("Avanzar Fase");
        Button btnReiniciar = new Button("Nueva Partida");

        btnMover.setOnAction(e -> controlador.activarModoMover());
        btnAtacar.setOnAction(e -> controlador.activarModoAtacar());
        btnDeshacer.setOnAction(e -> controlador.deshacerMovimiento());
        btnAvanzar.setOnAction(e -> controlador.avanzarFase());
        btnReiniciar.setOnAction(e -> alReiniciar.run());

        HBox botones = new HBox(12, btnMover, btnAtacar, btnDeshacer, btnAvanzar, btnReiniciar);
        botones.setAlignment(Pos.CENTER);

        lblMensaje.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 13px;");

        VBox contenedor = new VBox(8, lblMensaje, botones);
        contenedor.setAlignment(Pos.CENTER);
        contenedor.setPadding(new Insets(12));
        contenedor.setStyle("-fx-background-color: #212529;");
        return contenedor;
    }

    public void actualizar() {
        lblEnergia.setText("Red Eléctrica: " + juego.getTablero().getEnergia());
        lblTurno.setText("Turno: " + juego.getTurnoActual() + " / " + juego.getTurnosTotales());
        lblFase.setText("Fase: " + juego.getNombreFase());
        vistaTablero.actualizar(juego.getTablero(), controlador.getPosicionSeleccionada());
    }

    public void mostrarMensaje(String texto) {
        lblMensaje.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 13px;");
        lblMensaje.setText(texto);
    }

    public void mostrarError(String texto) {
        lblMensaje.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 13px; -fx-font-weight: bold;");
        lblMensaje.setText("Error: " + texto);
    }

    public void mostrarFinDePartida(String texto) {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Fin de la Partida");
        alerta.setHeaderText(null);
        alerta.setContentText(texto);
        alerta.showAndWait();
    }
}
