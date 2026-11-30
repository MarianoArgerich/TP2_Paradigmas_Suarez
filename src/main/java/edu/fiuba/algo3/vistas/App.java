package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.SystemInfo;
import edu.fiuba.algo3.controllers.FabricaNivel;
import edu.fiuba.algo3.modelo.Juego.Juego;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        stage.setTitle("Into the Breach - Algo3 FIUBA");
        mostrarMenuInicial();
        stage.show();
    }

    private void mostrarMenuInicial() {
        Label titulo = new Label("INTO THE BREACH");
        titulo.setStyle("-fx-font-size: 36px; -fx-font-weight: bold; -fx-text-fill: #ffd166;");

        Button btnJugar = new Button("Iniciar Partida");
        btnJugar.setStyle("-fx-font-size: 18px; -fx-padding: 10 25 10 25;");
        btnJugar.setOnAction(e -> iniciarPartida());

        VBox menu = new VBox(25, titulo, btnJugar);
        menu.setAlignment(Pos.CENTER);
        menu.setStyle("-fx-background-color: #121417;");

        stage.setScene(new Scene(menu, 720, 760));
    }

    private void iniciarPartida() {
        Juego juego = FabricaNivel.crearPartidaEstandar();
        VistaJuego vistaJuego = new VistaJuego(juego, this::iniciarPartida);
        stage.setScene(new Scene(vistaJuego, 720, 760));
    }

    public static void main(String[] args) {
        launch();
    }

}