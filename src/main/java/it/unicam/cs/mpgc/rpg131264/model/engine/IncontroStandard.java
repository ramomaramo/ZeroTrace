package it.unicam.cs.mpgc.rpg131264.model.engine;

import it.unicam.cs.mpgc.rpg131264.model.combattimento.BlueTeamAdattivo;
import it.unicam.cs.mpgc.rpg131264.model.combattimento.Difesa;
import it.unicam.cs.mpgc.rpg131264.model.combattimento.StrategiaDifensiva;
import it.unicam.cs.mpgc.rpg131264.model.combattimento.StrumentoHacking;
import it.unicam.cs.mpgc.rpg131264.model.giocatore.Giocatore;
import it.unicam.cs.mpgc.rpg131264.model.rete.Nodo;

/**
 * Incontro basato sul calcolo numerico di danno e trace.
 */

public class IncontroStandard implements Incontro{
    private static final int PERCENTUALE = 100;
    // Ogni attacco lascia una traccia
    private static final int TRACE_MINIMO = 1;

    private final StrategiaDifensiva blueTeam;

    /**
     * @param blueTeam la strategia che il Blue Team usa contro gli attacchi
     * @throws IllegalArgumentException se la strategia manca
     */
    public IncontroStandard(StrategiaDifensiva blueTeam) {
        if (blueTeam == null) {
            throw new IllegalArgumentException("Il Blue Team è obbligatorio");
        }
        this.blueTeam = blueTeam;
    }

    @Override
    public EsitoAttacco esegui(Giocatore giocatore, Nodo nodo, StrumentoHacking strumento) {
        if(nodo.isCompromesso()){
            throw new IllegalArgumentException("Il nodo è già compromesso, non può essere attaccato ulteriormente...");
        }
        Difesa difesa = nodo.getDifesa();
        int danno = calcolaDanno(giocatore, difesa, strumento);
        int aumentoTrace = calcolaTrace(giocatore, difesa, strumento);

        blueTeam.registra(strumento.tipo());
        nodo.subisciDanno(danno);
        giocatore.aumentaTrace(aumentoTrace);
        return new EsitoAttacco(danno, aumentoTrace);
    }

    private int calcolaDanno(Giocatore giocatore, Difesa difesa, StrumentoHacking strumentoHacking){
        int dannoBase = giocatore.getPotenza() + strumentoHacking.potenza();
        return dannoBase * difesa.moltiplicatore(strumentoHacking.tipo())
                * blueTeam.efficacia(strumentoHacking.tipo()) / PERCENTUALE;
    }
    private int calcolaTrace(Giocatore giocatore, Difesa difesa, StrumentoHacking strumentoHacking){
        int rumore = Math.max(TRACE_MINIMO, strumentoHacking.rumore() - giocatore.getStealth());
        return difesa.modificaTrace(rumore);

    }
}
