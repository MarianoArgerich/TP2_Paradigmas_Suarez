package edu.fiuba.algo3.modelo.unidades.Mech;

import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Punio;

public class FabricaCombate implements  FabricaMech{
    @Override
    public Mech crear() {
        return new Mech(3, 3, new Punio());
    }
}
