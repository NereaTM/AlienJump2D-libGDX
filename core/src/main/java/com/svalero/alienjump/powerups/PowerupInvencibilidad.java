package com.svalero.alienjump.powerups;

import com.svalero.alienjump.characters.Jugador;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.util.Constantes;

public class PowerupInvencibilidad extends Powerup {

    public PowerupInvencibilidad(float x, float y) {
        super(x, y, Tipo.INVENCIBILIDAD);
        frame = GestorRecursos.getTextura(Constantes.POWERUP_INV_IMG);
    }

    @Override
    public void aplicar(Jugador jugador) {
        jugador.activarInvencibilidad(Constantes.POWERUP_INV_DURACION);
        GestorAudio.reproducirSFX(GestorAudio.SFX_POWERUP_INV);
        recogido = true;
    }
}
