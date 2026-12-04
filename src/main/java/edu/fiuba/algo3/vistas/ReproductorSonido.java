package edu.fiuba.algo3.vistas;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;


public class ReproductorSonido {

    private AudioClip sonidoDeDisparo;
    private AudioClip sonidoMuerte;
    private MediaPlayer musicaDeFondo;

    public ReproductorSonido() {
        this.sonidoDeDisparo = cargarEfecto("/sonidos/DISPARO.wav");
        this.sonidoMuerte = cargarEfecto("/sonidos/MUERTE.wav");
        this.musicaDeFondo = cargarMusica("/sonidos/DISPARO.wav");
    }

    private AudioClip cargarEfecto(String ruta) {
        URL recurso = getClass().getResource(ruta);
        if (recurso == null) {
            throw new RuntimeException("No se pudo cargar el recurso de sonido: " + ruta);
        }
        return new AudioClip(recurso.toExternalForm());
    }

    private MediaPlayer cargarMusica(String ruta) {
        URL recurso = getClass().getResource(ruta);
        if (recurso == null) {
            return null;
        }

        try {
            Media media = new Media(recurso.toExternalForm());
            MediaPlayer reproductor = new MediaPlayer(media);
            reproductor.setCycleCount(MediaPlayer.INDEFINITE);
            reproductor.setVolume(0.5);
            return reproductor;
        } catch (RuntimeException e) {
            System.err.println("No se pudo cargar la música de fondo (" + ruta + "): " + e.getMessage());
            return null;
        }
    }

    public void reproducirDisparo(){
        this.sonidoDeDisparo.play();
    }

    public void reproducirMusica(){
        if (this.musicaDeFondo != null) {
            this.musicaDeFondo.play();
        }
    }

    public void detenerMusica(){
        if (this.musicaDeFondo != null) {
            this.musicaDeFondo.stop();
        }
    }

    public void muerte(){
        this.sonidoMuerte.play();
    }

}