package it.unicam.cs.mpgc.rpg131264.model.combattimento;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BlueTeamAdattivoTest {
    
    @Test
    void ripetereUnAttaccoNeRiduceLEfficacia() {
        StrategiaDifensiva blueTeam = new BlueTeamAdattivo();

        blueTeam.registra(TipoAttacco.SOCIALE);
        blueTeam.registra(TipoAttacco.SOCIALE);

        assertEquals(60, blueTeam.efficacia(TipoAttacco.SOCIALE));
    }
}
