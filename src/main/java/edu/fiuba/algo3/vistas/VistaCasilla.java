package edu.fiuba.algo3.vistas;

import edu.fiuba.algo3.modelo.Ocupante.Ocupante;
import edu.fiuba.algo3.modelo.Ocupante.SinOcupante;
import edu.fiuba.algo3.modelo.casillas.Casilla;
import edu.fiuba.algo3.modelo.casillas.Terreno.Acido;
import edu.fiuba.algo3.modelo.casillas.Terreno.Agua;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Edificio;
import edu.fiuba.algo3.modelo.casillas.obstaculo.Montania;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arco;
import edu.fiuba.algo3.modelo.unidades.Mech.Arma.DisparoCanion;
import edu.fiuba.algo3.modelo.unidades.Mech.Mech;
import edu.fiuba.algo3.modelo.unidades.Unidad;
import edu.fiuba.algo3.modelo.unidades.Vek.Vek;
import javafx.beans.binding.DoubleBinding;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class VistaCasilla extends StackPane {

    private static final int TAMANIO_INICIAL = 72;
    private static final Map<String, Image> cacheImagenes = new HashMap<>();

    public VistaCasilla() {
        this.setPrefSize(TAMANIO_INICIAL, TAMANIO_INICIAL);
        this.setMinSize(0, 0);
        this.setMaxSize(TAMANIO_INICIAL, TAMANIO_INICIAL);
    }

    public void actualizar(Casilla casilla, boolean seleccionada, boolean amenazada, boolean emergencia, boolean alcanzable, boolean objetivoValido) {
        this.getChildren().clear();

        String nombreTerreno = casilla.getTerreno().getClass().getSimpleName().toLowerCase();
        Image imgTerreno = cargarImagen(nombreTerreno + ".png");
        if (imgTerreno != null) {
            this.getChildren().add(crearImageView(imgTerreno, 1.0));
        } else {
            Rectangle fondo = crearRectanguloAjustable(0, colorTerreno(casilla));
            fondo.setStroke(Color.rgb(40, 45, 50));
            this.getChildren().add(fondo);
        }

        if (emergencia) {
            Rectangle alerta = crearRectanguloAjustable(4, Color.rgb(255, 200, 0, 0.35));
            alerta.setStroke(Color.GOLD);
            alerta.setStrokeWidth(2);
            this.getChildren().add(alerta);
        }
        if (amenazada) {
            Rectangle peligro = crearRectanguloAjustable(4, Color.rgb(220, 30, 30, 0.35));
            peligro.setStroke(Color.ORANGERED);
            peligro.setStrokeWidth(2);
            this.getChildren().add(peligro);
        }
        if (alcanzable) {
            Rectangle mov = crearRectanguloAjustable(4, Color.rgb(76, 201, 240, 0.30));
            mov.setStroke(Color.web("#4cc9f0"));
            mov.setStrokeWidth(2);
            this.getChildren().add(mov);
        }
        if (objetivoValido) {
            Rectangle obj = crearRectanguloAjustable(4, Color.rgb(128, 237, 153, 0.35));
            obj.setStroke(Color.web("#80ed99"));
            obj.setStrokeWidth(2);
            this.getChildren().add(obj);
        }

        Ocupante ocupante = casilla.getOcupante();
        if (!(ocupante instanceof SinOcupante)) {
            String nombreSprite = resolverNombreSprite(ocupante);
            Image imgOcupante = cargarImagen(nombreSprite + ".png");
            if (imgOcupante != null) {
                this.getChildren().add(crearImageView(imgOcupante, 0.85));
            } else {
                Label etiqueta = new Label(nombreCorto(ocupante));
                etiqueta.setStyle("-fx-font-weight: bold; -fx-text-fill: white; -fx-background-color: "
                        + colorOcupanteHex(ocupante) + "; -fx-padding: 4 6 4 6; -fx-background-radius: 6;");
                this.getChildren().add(etiqueta);
            }
        }

        if (ocupante instanceof Unidad) {
            Unidad unidad = (Unidad) ocupante;
            HBox barraVida = crearBarraVida(unidad);
            StackPane.setAlignment(barraVida, Pos.BOTTOM_CENTER);
            this.getChildren().add(barraVida);

            if (unidad.estaContaminada()) {
                Label iconoAcido = new Label("ACIDO");
                iconoAcido.setStyle("-fx-font-size: 9px; -fx-font-weight: bold; -fx-background-color: #76ff03; -fx-text-fill: black; -fx-padding: 1 3 1 3;");
                StackPane.setAlignment(iconoAcido, Pos.TOP_RIGHT);
                this.getChildren().add(iconoAcido);
            }
        }

        if (seleccionada) {
            Rectangle borde = crearRectanguloAjustable(3, Color.TRANSPARENT);
            borde.setStroke(Color.CYAN);
            borde.setStrokeWidth(3);
            this.getChildren().add(borde);
        }
    }

    private HBox crearBarraVida(Unidad unidad) {
        HBox barra = new HBox(2);
        barra.setAlignment(Pos.CENTER);
        barra.setStyle("-fx-padding: 0 0 3 0;");
        for (int i = 0; i < unidad.getVidaMax(); i++) {
            Color color = (i < unidad.getVidaActual())
                    ? (unidad instanceof Mech ? Color.LIMEGREEN : Color.CRIMSON)
                    : Color.DARKSLATEGRAY;
            Rectangle punto = new Rectangle();
            punto.widthProperty().bind(this.widthProperty().multiply(0.16));
            punto.heightProperty().bind(this.heightProperty().multiply(0.07));
            punto.setFill(color);
            punto.setStroke(Color.BLACK);
            barra.getChildren().add(punto);
        }
        return barra;
    }

    private Rectangle crearRectanguloAjustable(double margen, Color relleno) {
        Rectangle rect = new Rectangle();
        DoubleBinding ancho = this.widthProperty().subtract(margen);
        DoubleBinding alto = this.heightProperty().subtract(margen);
        rect.widthProperty().bind(ancho);
        rect.heightProperty().bind(alto);
        rect.setFill(relleno);
        return rect;
    }

    private ImageView crearImageView(Image img, double escala) {
        ImageView iv = new ImageView(img);
        iv.fitWidthProperty().bind(this.widthProperty().multiply(escala));
        iv.fitHeightProperty().bind(this.heightProperty().multiply(escala));
        iv.setPreserveRatio(true);
        return iv;
    }

    private String resolverNombreSprite(Ocupante ocupante) {
        if (ocupante instanceof Mech) {
            Mech mech = (Mech) ocupante;
            if (mech.getArma() instanceof DisparoCanion) return "mech_canion";
            if (mech.getArma() instanceof Arco) return "mech_artilleria";
            return "mech_combate";
        }
        if (ocupante instanceof Vek) {
            return "vek_" + ocupante.getClass().getSimpleName().toLowerCase();
        }
        return ocupante.getClass().getSimpleName().toLowerCase();
    }

    private String nombreCorto(Ocupante ocupante) {
        if (ocupante instanceof Mech) {
            Mech mech = (Mech) ocupante;
            if (mech.getArma() instanceof DisparoCanion) return "M-CAÑON";
            if (mech.getArma() instanceof Arco) return "M-ARTIL";
            return "M-COMB";
        }
        if (ocupante instanceof Edificio) return "EDIF";
        if (ocupante instanceof Montania) return "MONT";
        return ocupante.getClass().getSimpleName().substring(0, 4).toUpperCase();
    }

    private Color colorTerreno(Casilla casilla) {
        if (casilla.getTerreno() instanceof Agua) return Color.web("#1e6b8c");
        if (casilla.getTerreno() instanceof Acido) return Color.web("#5a8f29");
        return Color.web("#6b705c");
    }

    private String colorOcupanteHex(Ocupante ocupante) {
        if (ocupante instanceof Mech) return "#2d6a4f";
        if (ocupante instanceof Vek) return "#7b2cbf";
        if (ocupante instanceof Edificio) return "#e09f3e";
        return "#495057";
    }

    private Image cargarImagen(String nombreArchivo) {
        if (cacheImagenes.containsKey(nombreArchivo)) {
            return cacheImagenes.get(nombreArchivo);
        }
        URL recurso = getClass().getResource("/imagenes/" + nombreArchivo);
        Image img = (recurso != null) ? new Image(recurso.toExternalForm()) : null;
        cacheImagenes.put(nombreArchivo, img);
        return img;
    }

}