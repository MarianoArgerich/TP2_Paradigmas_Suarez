package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.ControladorJuego;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;

public class VistaTablero extends GridPane {

    private final VistaCasilla[][] celdas = new VistaCasilla[8][8];

    public VistaTablero(ControladorJuego controlador) {
        this.setAlignment(Pos.CENTER);
        this.setHgap(2);
        this.setVgap(2);
        this.setStyle("-fx-background-color: #1b1e23; -fx-padding: 10;");

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Posicion posicion = new Posicion(x, y);
                VistaCasilla vistaCasilla = new VistaCasilla();
                vistaCasilla.setOnMouseClicked(e -> controlador.alHacerClicEnCasilla(posicion));

                celdas[x][y] = vistaCasilla;

                this.add(vistaCasilla, x, 7 - y);
            }
        }
    }
    public void actualizar(Tablero tablero, Posicion seleccionada) {
        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Posicion pos = new Posicion(x, y);
                Casilla casilla = tablero.getCasilla(pos);
                boolean esSeleccionada = pos.equals(seleccionada);
                boolean amenazada = tablero.tieneAtaqueAnunciadoEn(pos);
                boolean emergencia = tablero.tieneEmergenciaAnunciadaEn(pos);

                celdas[x][y].actualizar(casilla, esSeleccionada, amenazada, emergencia);
            }
        }
    }
}
