package edu.fiuba.algo3.controllers.mapas;

public class FabricaMapaCostero extends FabricaMapa {

    @Override
    public Mapa crearMapa() {
        return new MapaCostero();
    }
}
