package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.SystemInfo;
import edu.fiuba.algo3.controllers.FabricaPartida;
import edu.fiuba.algo3.controllers.mapas.FabricaMapaCordillera;
import edu.fiuba.algo3.controllers.mapas.FabricaMapaCostero;
import edu.fiuba.algo3.controllers.mapas.FabricaMapa;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.vistas.componentes.VistaMenuPrincipal;
import edu.fiuba.algo3.vistas.componentes.VistaSeleccionMapa;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

/**
 * JavaFX App
 */
public class App extends Application {

    private Stage stage;
    private Scene scene;
    public ReproductorSonido sonido;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        this.scene = new Scene(new Pane(), 1060, 600);
        stage.setTitle("Into the Breach - Algo3 FIUBA");
        stage.setMinWidth(760);
        stage.setMinHeight(520);
        stage.setScene(scene);

        this.sonido = new ReproductorSonido();

        mostrarMenuInicial();
        stage.show();
    }

    private void mostrarMenuInicial() {
        this.sonido.reproducirMusicaMenu();
        VistaMenuPrincipal menu = new VistaMenuPrincipal(this::mostrarSeleccionMapa);
        scene.setRoot(menu);
    }

    private void iniciarPartida(FabricaMapa fabricaMapa) {
        this.sonido.reproducirMusicaJuego();
        Juego juego = new FabricaPartida(fabricaMapa).crear();
        VistaJuego vistaJuego = new VistaJuego(juego, () -> iniciarPartida(fabricaMapa), this.sonido);
        scene.setRoot(vistaJuego);
    }

    public static void main(String[] args) {
        launch();
    }

    @Override
    public void stop() {
        if (this.sonido != null) {
            this.sonido.detenerMusica();
        }
    }

    private void mostrarSeleccionMapa() {
        VistaSeleccionMapa seleccion = new VistaSeleccionMapa(
                this::iniciarPartida,
                this::mostrarMenuInicial
        );
        scene.setRoot(seleccion);
    }

}