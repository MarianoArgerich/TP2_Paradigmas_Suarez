package edu.fiuba.algo3.vistas.componentes;

import edu.fiuba.algo3.controllers.mapas.FabricaMapa;
import edu.fiuba.algo3.controllers.mapas.FabricaMapaCordillera;
import edu.fiuba.algo3.controllers.mapas.FabricaMapaCostero;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.function.Consumer;

public class VistaSeleccionMapa extends VBox{

    public VistaSeleccionMapa(Consumer<FabricaMapa> alElegirMapa, Runnable alVolver) {
        super(30);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(30));
        this.setStyle("-fx-background-color: #121417;");

        Label titulo = new Label("SELECCIONÁ UN MAPA");
        titulo.setStyle("-fx-text-fill: #ffd166; -fx-font-size: 26px; -fx-font-weight: bold;");

        VBox tarjetaCostero = crearTarjetaMapa(
                "Mapa Costero",
                "Terreno equilibrado con lagos centrales, ácido y edificios distribuidos.",
                () -> alElegirMapa.accept(new FabricaMapaCostero())
        );

        VBox tarjetaCordillera = crearTarjetaMapa(
                "Mapa Cordillera",
                "Cadena montañosa central, zonas de agua al norte y pozos de ácido.",
                () -> alElegirMapa.accept(new FabricaMapaCordillera())
        );

        HBox filaMapas = new HBox(30, tarjetaCostero, tarjetaCordillera);
        filaMapas.setAlignment(Pos.CENTER);

        Button btnVolver = new Button("Volver al Menú");
        btnVolver.setStyle("-fx-background-color: #343a40; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 18 8 18; -fx-background-radius: 5; -fx-cursor: hand;");
        btnVolver.setOnAction(e -> alVolver.run());

        this.getChildren().addAll(titulo, filaMapas, btnVolver);
    }

    private VBox crearTarjetaMapa(String nombre, String descripcion, Runnable alSeleccionar) {
        VBox tarjeta = new VBox(15);
        tarjeta.setAlignment(Pos.CENTER);
        tarjeta.setPrefWidth(280);
        tarjeta.setPadding(new Insets(24));
        tarjeta.setStyle("-fx-background-color: #1b1e23; -fx-border-color: #2f353d; -fx-border-width: 2; -fx-background-radius: 8; -fx-border-radius: 8;");

        Label lblNombre = new Label(nombre);
        lblNombre.setStyle("-fx-text-fill: #4cc9f0; -fx-font-size: 18px; -fx-font-weight: bold;");

        Label lblDesc = new Label(descripcion);
        lblDesc.setStyle("-fx-text-fill: #adb5bd; -fx-font-size: 13px;");
        lblDesc.setWrapText(true);
        lblDesc.setAlignment(Pos.CENTER);

        Button btnElegir = new Button("JUGAR AQUÍ");
        btnElegir.setStyle("-fx-background-color: #4cc9f0; -fx-text-fill: #121417; -fx-font-weight: bold; -fx-padding: 8 20 8 20; -fx-background-radius: 5; -fx-cursor: hand;");
        btnElegir.setOnAction(e -> alSeleccionar.run());

        tarjeta.getChildren().addAll(lblNombre, lblDesc, btnElegir);
        return tarjeta;
    }
}
