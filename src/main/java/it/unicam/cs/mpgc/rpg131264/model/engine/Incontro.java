package it.unicam.cs.mpgc.rpg131264.model.engine;

import it.unicam.cs.mpgc.rpg131264.model.combattimento.StrumentoHacking;
import it.unicam.cs.mpgc.rpg131264.model.giocatore.Giocatore;
import it.unicam.cs.mpgc.rpg131264.model.rete.Nodo;

public interface Incontro {
    EsitoAttacco esegui(Giocatore giocatore, Nodo nodo, StrumentoHacking strumento);
}
