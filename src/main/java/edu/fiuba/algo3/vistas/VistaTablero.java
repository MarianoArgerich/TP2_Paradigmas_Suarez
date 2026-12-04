package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.controllers.CasillaClick;
import edu.fiuba.algo3.controllers.ControladorJuego;
import edu.fiuba.algo3.modelo.Juego.Juego;
import edu.fiuba.algo3.modelo.Ocupante.SinOcupante;
import edu.fiuba.algo3.modelo.Tablero.Tablero;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.direccion.*;
import edu.fiuba.algo3.modelo.excepciones.CasillaInvalidaException;
import edu.fiuba.algo3.modelo.posicion.Posicion;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arco;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arma;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.DisparoCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.Estado.Estado;
import edu.fiuba.algo3.modelo.unidades.Mech.Estado.Finalizado;
import edu.fiuba.algo3.modelo.unidades.Mech.Estado.Movido;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import javafx.geometry.Pos;
import javafx.scene.layout.GridPane;

import java.util.ArrayList;
import java.util.List;

public class VistaTablero extends GridPane {

    private final VistaCasilla[][] celdas = new VistaCasilla[8][8];

    public VistaTablero(ControladorJuego controlador) {
        this.setAlignment(Pos.CENTER);
        this.setHgap(2);
        this.setVgap(2);
        this.setMinSize(0, 0);
        this.setStyle("-fx-background-color: #1b1e23; -fx-padding: 10;");

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Posicion posicion = new Posicion(x, y);
                VistaCasilla vistaCasilla = new VistaCasilla();
                vistaCasilla.setOnMouseClicked(new CasillaClick(controlador, posicion));

                celdas[x][y] = vistaCasilla;

                this.add(vistaCasilla, x, 7 - y);
            }
        }

        this.widthProperty().addListener((obs, oldVal, newVal) -> redimensionarCeldas());
        this.heightProperty().addListener((obs, oldVal, newVal) -> redimensionarCeldas());
    }

    private void redimensionarCeldas() {
        double anchoDisponible = this.getWidth() - 20 - (7 * this.getHgap());
        double altoDisponible = this.getHeight() - 20 - (7 * this.getVgap());
        if (anchoDisponible <= 0 || altoDisponible <= 0) {
            return;
        }

        double lado = Math.max(24, Math.floor(Math.min(anchoDisponible, altoDisponible) / 8.0));

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                celdas[x][y].setPrefSize(lado, lado);
                celdas[x][y].setMaxSize(lado, lado);
            }
        }
    }

    public void actualizar(Juego juego, Posicion seleccionada, ControladorJuego.ModoAccion modoActual) {
        Tablero tablero = juego.getTablero();
        List<Posicion> alcanzables = List.of();
        List<Posicion> objetivosValidos = List.of();

        if (seleccionada != null) {
            if (modoActual == ControladorJuego.ModoAccion.ATACAR) {
                objetivosValidos = juego.getObjetivosValidos(seleccionada);
            } else {
                alcanzables = juego.getCasillasAlcanzables(seleccionada);
            }
        }

        for (int x = 0; x < 8; x++) {
            for (int y = 0; y < 8; y++) {
                Posicion pos = new Posicion(x, y);
                Casilla casilla = tablero.getCasilla(pos);
                boolean esSeleccionada = pos.equals(seleccionada);
                boolean amenazada = tablero.tieneAtaqueAnunciadoEn(pos);
                boolean emergencia = tablero.tieneEmergenciaAnunciadaEn(pos);
                boolean esAlcanzable = alcanzables.contains(pos);
                boolean esObjetivo = objetivosValidos.contains(pos);

                celdas[x][y].actualizar(casilla, esSeleccionada, amenazada, emergencia, esAlcanzable, esObjetivo);
            }
        }
    }
}