package edu.fiuba.algo3.controllers;

import javafx.scene.media.AudioClip;

import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class ReproductorSonido {
    private static final Map<String, AudioClip> cache = new HashMap<>();

    public static void reproducir(String nombreArchivo) {
        try {
            AudioClip clip = cache.computeIfAbsent(nombreArchivo, nombre -> {
                URL recurso = ReproductorSonido.class.getResource("/sonidos/" + nombre);
                return recurso != null ? new AudioClip(recurso.toExternalForm()) : null;
            });
            if (clip != null) {
                clip.play();
            }
        } catch (Exception ignored) {

        }
    }
}
