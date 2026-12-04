package edu.fiuba.algo3.controllers.mapas;

public class FabricaMapaCordillera extends FabricaMapa {

    @Override
    public Mapa crearMapa() {
        return new MapaCordillera();
    }
}
