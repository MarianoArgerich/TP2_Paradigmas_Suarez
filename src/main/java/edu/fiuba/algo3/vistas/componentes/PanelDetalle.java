package edu.fiuba.algo3.vistas.componentes;

import edu.fiuba.algo3.modelo.Ocupante.Ocupante;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Acido;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.Terreno.Terreno;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arco;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arma;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.DisparoCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.Vek.Avispon;
import edu.fiuba.algo3.modelo.unidades.Vek.Luciernaga;
import edu.fiuba.algo3.modelo.unidades.Vek.Saltador;
import edu.fiuba.algo3.modelo.unidades.Vek.Vek;
import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class PanelDetalle extends VBox {

    private final Label lblNombre = new Label();
    private final Label lblVida = new Label();
    private final Label lblMovimiento = new Label();
    private final Label lblDanio = new Label();
    private final Label lblRangoAtaque = new Label();
    private final Label lblDescripcion = new Label();

    public PanelDetalle() {
        this.setPrefWidth(240);
        this.setSpacing(8);
        this.setPadding(new Insets(15));
        this.setStyle("-fx-background-color: #1b1e23; -fx-border-color: #2f353d; -fx-border-width: 0 0 0 2;");

        lblNombre.setStyle("-fx-text-fill: #ffd166; -fx-font-size: 16px; -fx-font-weight: bold;");
        lblVida.setStyle("-fx-text-fill: #80ed99; -fx-font-size: 13px; -fx-font-weight: bold;");
        lblMovimiento.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 13px;");
        lblDanio.setStyle("-fx-text-fill: #e9ecef; -fx-font-size: 13px;");
        lblRangoAtaque.setStyle("-fx-text-fill: #4cc9f0; -fx-font-size: 13px;");
        lblRangoAtaque.setWrapText(true);

        lblDescripcion.setStyle("-fx-text-fill: #adb5bd; -fx-font-size: 12px;");
        lblDescripcion.setWrapText(true);

        this.getChildren().addAll(
                lblNombre,
                lblVida,
                lblMovimiento,
                lblDanio,
                lblRangoAtaque,
                lblDescripcion
        );

        limpiar();
    }

    public void actualizar(Casilla casilla) {
        if (casilla == null) {
            limpiar();
            return;
        }

        Ocupante ocupante = casilla.getOcupante();
        Terreno terreno = casilla.getTerreno();

        if (ocupante instanceof Mech) {
            mostrarMech((Mech) ocupante, terreno);
        } else if (ocupante instanceof Vek) {
            mostrarVek((Vek) ocupante);
        } else if (ocupante instanceof Edificio) {
            mostrarElementoSinStats("Edificio", "Si recibe daño, la Red Eléctrica pierde 1 de energía.");
        } else if (ocupante instanceof Montania) {
            mostrarElementoSinStats("Montaña", "Obstáculo indestructible. Bloquea el paso y los disparos.");
        } else {
            mostrarTerreno(terreno);
        }
    }

    private void mostrarMech(Mech mech, Terreno terreno) {
        Arma arma = mech.getArma();
        mostrarStatsUnidad(mech, arma.getDanio());

        if (arma instanceof DisparoCanion) {
            lblNombre.setText("Mech Cañón");
            lblRangoAtaque.setText("Rango de ataque: Línea recta");
            lblDescripcion.setText("Dispara un proyectil que daña y empuja 1 casilla al primer objetivo.");
        } else if (arma instanceof Arco) {
            lblNombre.setText("Mech Artillería");
            lblRangoAtaque.setText("Rango de ataque: Línea recta (fuera de 3x3)");
            lblDescripcion.setText("Dispara por encima de obstáculos y empuja las 4 casillas adyacentes al objetivo.");
        } else {
            lblNombre.setText("Mech de Combate");
            lblRangoAtaque.setText("Rango de ataque: Adyacente (1 casilla)");
            lblDescripcion.setText("Golpea una casilla adyacente y empuja al objetivo 1 casilla.");
        }

        if (terreno instanceof Agua) {
            lblDescripcion.setText(lblDescripcion.getText() + "\n\nEn Agua: no puede atacar.");
        }
    }

    private void mostrarVek(Vek vek) {
        mostrarStatsUnidad(vek, vek.getDanio());

        if (vek instanceof Luciernaga) {
            lblNombre.setText("Luciérnaga (Vek)");
            lblRangoAtaque.setText("Rango de ataque: Línea recta");
            lblDescripcion.setText("Dispara ácido a distancia. Contamina al objetivo (recibe doble daño).");
        } else if (vek instanceof Saltador) {
            lblNombre.setText("Saltador (Vek)");
            lblRangoAtaque.setText("Rango de ataque: Adyacente (1 casilla)");
            lblDescripcion.setText("Ataca cuerpo a cuerpo a la casilla adyacente.");
        } else if (vek instanceof Avispon) {
            lblNombre.setText("Avispón (Vek)");
            lblRangoAtaque.setText("Rango de ataque: Adyacente (1 casilla)");
            lblDescripcion.setText("Volador: no muere en el agua ni se contamina con ácido.");
        }
    }

    private void mostrarStatsUnidad(Unidad unidad, int danio) {
        setVisibleStats(true);
        lblVida.setText("Vida: " + unidad.getVidaActual() + " / " + unidad.getVidaMax()
                + (unidad.estaContaminada() ? " (ÁCIDO)" : ""));
        lblMovimiento.setText("Movimiento: " + unidad.getRangoDeMovimiento());
        lblDanio.setText("Daño: " + danio);
    }

    private void mostrarTerreno(Terreno terreno) {
        if (terreno instanceof Agua) {
            mostrarElementoSinStats("Agua", "Mata a Veks terrestres. Los Mechs no pueden atacar desde el agua.");
        } else if (terreno instanceof Acido) {
            mostrarElementoSinStats("Ácido", "Contamina unidades terrestres y duplica el daño que reciben.");
        } else {
            mostrarElementoSinStats("Suelo", "Casilla libre y transitable.");
        }
    }

    private void mostrarElementoSinStats(String nombre, String descripcion) {
        setVisibleStats(false);
        lblNombre.setText(nombre);
        lblDescripcion.setText(descripcion);
    }

    private void limpiar() {
        mostrarElementoSinStats("Sin selección", "Hacé clic en una casilla para ver su información.");
    }

    private void setVisibleStats(boolean visible) {
        for (Label lbl : new Label[]{lblVida, lblMovimiento, lblDanio, lblRangoAtaque}) {
            lbl.setVisible(visible);
            lbl.setManaged(visible);
        }
    }
}