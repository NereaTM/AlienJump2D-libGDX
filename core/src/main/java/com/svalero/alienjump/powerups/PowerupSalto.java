package com.svalero.alienjump.powerups;

import com.svalero.alienjump.characters.Jugador;
import com.svalero.alienjump.managers.GestorAudio;
import com.svalero.alienjump.managers.GestorRecursos;
import com.svalero.alienjump.util.Constantes;

public class PowerupSalto extends Powerup {

    public PowerupSalto(float x, float y) {
        super(x, y, Tipo.SALTO);
        frame = GestorRecursos.getTextura(Constantes.POWERUP_SALTO_IMG);
    }

    @Override
    public void aplicar(Jugador jugador) {
        jugador.activarSaltoPotenciado(Constantes.POWERUP_SALTO_DURACION);
        GestorAudio.reproducirSFX(GestorAudio.SFX_POWERUP_SALTO);
        recogido = true;
    }
}
