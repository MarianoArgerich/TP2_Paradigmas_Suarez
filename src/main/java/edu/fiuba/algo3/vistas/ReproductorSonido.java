package edu.fiuba.algo3.vistas;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.net.URL;


public class ReproductorSonido {

    private AudioClip sonidoDeDisparo;
    private AudioClip sonidoMuerte;
    private AudioClip sonidoVictoria;
    private AudioClip sonidoDerrota;
    private MediaPlayer musicaJuego;
    private MediaPlayer musicaMenu;

    public ReproductorSonido() {
        this.sonidoDeDisparo = cargarEfecto("/sonidos/SOUNDSHOOT.wav");
        this.sonidoMuerte = cargarEfecto("/sonidos/SOUNDFAHH.wav");
        this.sonidoVictoria = cargarEfecto("/sonidos/SOUNDVICTORIA.wav");
        this.sonidoDerrota = cargarEfecto("/sonidos/SOUNDDERROTA.wav");
        this.musicaJuego = cargarMusica("/sonidos/SOUNDTRACKJUEGO.wav");
        this.musicaMenu = cargarMusica("/sonidos/SOUNDTRACKINICIO.wav");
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

    public void detenerMusica(){
        if (this.musicaMenu != null) {
            this.musicaMenu.stop();
        }
        if (this.musicaJuego != null) {
            this.musicaJuego.stop();
        }
    }

    public void muerte(){
        this.sonidoMuerte.play();
    }

    public void reproducirMusicaMenu() {
        detenerMusica();
        if (this.musicaMenu != null) {
            this.musicaMenu.play();
        }
    }

    public void reproducirMusicaJuego() {
        detenerMusica();
        if (this.musicaJuego != null) {
            this.musicaJuego.play();
        }
    }

    public void reproducirVictoria() {
        this.sonidoVictoria.play();
    }

    public void reproducirDerrota() {
        this.sonidoDerrota.play();
    }

}