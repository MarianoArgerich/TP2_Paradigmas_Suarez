package edu.fiuba.algo3.modelo.unidades.Mech;

import edu.fiuba.algo3.modelo.unidades.Mech.Arma.DisparoCanion;

public class FabricaCanion implements FabricaMech{
    @Override
    public Mech crear() {
        return new Mech(3, 3, new DisparoCanion());
    }
}
