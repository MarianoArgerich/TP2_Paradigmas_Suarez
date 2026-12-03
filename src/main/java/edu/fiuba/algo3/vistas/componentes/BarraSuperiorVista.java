package edu.fiuba.algo3.vistas.componentes;

import edu.fiuba.algo3.modelo.Juego.Juego;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

public class BarraSuperiorVista extends HBox {

    private final Label lblEnergia = new Label();
    private final Label lblTurno = new Label();
    private final Label lblFase = new Label();

    public BarraSuperiorVista() {
        super(30);
        lblEnergia.setStyle("-fx-text-fill: #ffd166; -fx-font-size: 15px; -fx-font-weight: bold;");
        lblTurno.setStyle("-fx-text-fill: white; -fx-font-size: 15px; -fx-font-weight: bold;");
        lblFase.setStyle("-fx-text-fill: #4cc9f0; -fx-font-size: 15px; -fx-font-weight: bold;");

        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(12));
        this.setStyle("-fx-background-color: #212529;");
        this.getChildren().addAll(lblEnergia, lblTurno, lblFase);
    }

    public void actualizar(Juego juego) {
        lblEnergia.setText("Red Eléctrica: " + juego.getTablero().getEnergia());
        lblTurno.setText("Turno: " + juego.getTurnoActual() + " / " + juego.getTurnosTotales());
        lblFase.setText("Fase: " + juego.getNombreFase());
    }
}
