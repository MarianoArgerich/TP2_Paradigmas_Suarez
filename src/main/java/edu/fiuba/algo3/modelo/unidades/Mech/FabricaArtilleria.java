package edu.fiuba.algo3.modelo.unidades.Mech;

import edu.fiuba.algo3.modelo.unidades.Mech.Arma.Arco;

public class FabricaArtilleria implements FabricaMech{
    @Override
    public Mech crear() {
        return new Mech(2, 3, new Arco());
    }
}
