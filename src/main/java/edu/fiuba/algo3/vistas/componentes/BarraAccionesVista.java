package edu.fiuba.algo3.vistas.componentes;

import edu.fiuba.algo3.controllers.*;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class BarraAccionesVista extends VBox {

    private static final String ESTILO_BOTON_NORMAL = "-fx-background-color: #343a40; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 7 14 7 14; -fx-background-radius: 5;";
    private static final String ESTILO_BOTON_ACTIVO = "-fx-background-color: #4cc9f0; -fx-text-fill: #121417; -fx-font-weight: bold; -fx-padding: 7 14 7 14; -fx-background-radius: 5;";
    private static final String ESTILO_BOTON_SALIR = "-fx-background-color: #8b2635; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 7 14 7 14; -fx-background-radius: 5;";

    private final Button btnMover = new Button("Mover");
    private final Button btnAtacar = new Button("Atacar");
    private final Button btnDeshacer = new Button("Deshacer Mov.");
    private final Button btnAvanzar = new Button("Avanzar Fase");
    private final Label lblMensaje = new Label("Selecciona una casilla o Mech para comenzar.");
    private final Button btnSalir = new Button("Salir");

    public BarraAccionesVista(ControladorJuego controlador, Runnable alReiniciar) {
        super(8);

        btnMover.setOnAction(new BotonMover(controlador));
        btnAtacar.setOnAction(new BotonAtacar(controlador));
        btnDeshacer.setOnAction(new BotonDeshacer(controlador));
        btnAvanzar.setOnAction(new BotonAvanzarFase(controlador));
        btnSalir.setOnAction(new BotonSalir(controlador));
        btnSalir.setStyle(ESTILO_BOTON_SALIR);

        aplicarEstilosPorDefecto();

        HBox filaBotones = new HBox(12, btnMover, btnAtacar, btnDeshacer, btnAvanzar, btnSalir);
        filaBotones.setAlignment(Pos.CENTER);

        lblMensaje.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 13px;");

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(12));
        this.setStyle("-fx-background-color: #212529;");
        this.getChildren().addAll(lblMensaje, filaBotones);

    }

    public void actualizarModo(ControladorJuego.ModoAccion modoActual) {
        aplicarEstilosPorDefecto();
        if (modoActual == ControladorJuego.ModoAccion.MOVER) {
            btnMover.setStyle(ESTILO_BOTON_ACTIVO);
        } else if (modoActual == ControladorJuego.ModoAccion.ATACAR) {
            btnAtacar.setStyle(ESTILO_BOTON_ACTIVO);
        }
    }

    public void mostrarMensaje(String texto) {
        lblMensaje.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 13px;");
        lblMensaje.setText(texto);
    }

    public void mostrarError(String texto) {
        lblMensaje.setStyle("-fx-text-fill: #ff6b6b; -fx-font-size: 13px; -fx-font-weight: bold;");
        lblMensaje.setText("Error: " + texto);
    }

    private void aplicarEstilosPorDefecto() {
        btnMover.setStyle(ESTILO_BOTON_NORMAL);
        btnAtacar.setStyle(ESTILO_BOTON_NORMAL);
        btnDeshacer.setStyle(ESTILO_BOTON_NORMAL);
        btnAvanzar.setStyle(ESTILO_BOTON_NORMAL);
    }


}
