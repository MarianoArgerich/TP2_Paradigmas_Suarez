package edu.fiuba.algo3.vistas.componentes;

import javafx.beans.binding.Bindings;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import java.net.URL;

public class VistaMenuPrincipal extends StackPane {

    public VistaMenuPrincipal(Runnable alIniciarPartida) {
        this.setMinSize(0, 0);
        this.setStyle("-fx-background-color: #121417;");
        agregarFondoNitido();

        Button btnJugar = new Button("INICIAR PARTIDA");
        btnJugar.setStyle(
                "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: white;"
                        + "-fx-background-color: rgba(35, 28, 58, 0.9);"
                        + "-fx-border-color: white;"
                        + "-fx-border-width: 2px;"
                        + "-fx-padding: 10 26 10 26;"
                        + "-fx-cursor: hand;"
        );
        btnJugar.setOnAction(e -> alIniciarPartida.run());

        VBox capaBoton = new VBox(btnJugar);
        capaBoton.setAlignment(Pos.BOTTOM_CENTER);
        capaBoton.paddingProperty().bind(Bindings.createObjectBinding(
                () -> new Insets(0, 0, this.getHeight() * 0.14, 0),
                this.heightProperty()
        ));

        this.getChildren().add(capaBoton);
    }

    private void agregarFondoNitido() {
        String ruta = "/imagenes/fondo.png";
        URL urlImagen = getClass().getResource(ruta);

        Image imagen = new Image(urlImagen.toExternalForm());

        double proporcion = imagen.getWidth() / imagen.getHeight();

        ImageView iv = new ImageView(imagen);
        iv.setSmooth(false);
        iv.setPreserveRatio(true);
        iv.fitWidthProperty().bind(Bindings.max(
                this.widthProperty(),
                this.heightProperty().multiply(proporcion)
        ));

        this.getChildren().add(0, iv);
    }
}