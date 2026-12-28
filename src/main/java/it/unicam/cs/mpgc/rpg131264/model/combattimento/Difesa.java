package it.unicam.cs.mpgc.rpg131264.model.combattimento;

/**
 * Difesa che protegge un nodo della rete
 * <p>
 * Il combattimento usa solo questa interfaccia: si possono aggiungere
 * nuove difese senza modificarlo
 */
public interface Difesa {
     static final int MOLTIPLICATORE_DEBOLEZZA = 2;
     static final int MOLTIPLICATORE_NORMALE = 1;

    /**
     * Restituisce il nome della difesa
     *
     * @return il nome mostrato al giocatore
     */
    String nome();

    /**
     * Indica quanto un tipo di attacco è efficace contro questa difesa
     *
     * @param tipo la categoria dell'attacco
     * @return il fattore per cui moltiplicare il danno: 2 se la difesa
     *         è debole a quel tipo, 1 altrimenti
     */
    int moltiplicatore(TipoAttacco tipo);

    /**
     * Applica l'eventuale effetto speciale della difesa sul trace.
     * <p>
     * Di base il valore resta invariato
     *
     * @param trace l'aumento di trace causato dall'attacco
     * @return l'aumento di trace dopo l'effetto della difesa
     */
    default int modificaTrace(int trace) {
        return trace;
    }
}