package it.unicam.cs.mpgc.rpg131264.model.combattimento;

/**
 * Comportamento del Blue Team di fronte agli attacchi del giocatore.
 */
public interface StrategiaDifensiva {
    /**
     * @param tipo la categoria dell'attacco
     * @return quanto è efficace l'attacco, in percentuale
     */
    int efficacia(TipoAttacco tipo);

    /**
     * Memorizza un attacco eseguito.
     *
     * @param tipo la categoria dell'attacco
     */
    void registra(TipoAttacco tipo);
}
