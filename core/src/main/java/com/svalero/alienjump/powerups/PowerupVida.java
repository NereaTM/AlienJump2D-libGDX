package com.svalero.alienjump.powerups;

import com.svalero.alienjump.characters.Jugador;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.util.Constantes;

public class PowerupVida extends Powerup {

    public PowerupVida(float x, float y) {
        super(x, y, Tipo.VIDA);
        frame = GestorRecursos.getTextura(Constantes.POWERUP_VIDA_IMG);
    }
    // Al recogerlo suma una vida al jugador hasta un máximo de 5
    @Override
    public void aplicar(Jugador jugador) {
        if (jugador.vidas < 5) jugador.vidas++;
        GestorAudio.reproducirSFX(GestorAudio.SFX_POWERUP_VIDA);
        recogido = true;
    }
}
