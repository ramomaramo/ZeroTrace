package it.unicam.cs.mpgc.rpg131264.model;

/**
 * Difesa del Blue Team senza effetti speciali.
 * <p>
 * Si distingue solo per nome e debolezza: rappresenta firewall e antivirus.
 *
 * @param nome      il nome mostrato al giocatore
 * @param debolezza il tipo di attacco a cui la difesa è vulnerabile
 */
public record DifesaSemplice(String nome, TipoAttacco debolezza) implements Difesa {

    private static final int MOLTIPLICATORE_DEBOLEZZA = 2;
    private static final int MOLTIPLICATORE_NORMALE = 1;

    /**
     * Controlla i valori prima che vengano assegnati ai campi.
     *
     * @throws IllegalArgumentException se il nome è vuoto o la debolezza manca
     */
    public DifesaSemplice {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome della difesa è obbligatorio");
        }
        if (debolezza == null) {
            throw new IllegalArgumentException("La debolezza è obbligatoria");
        }
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public int moltiplicatore(TipoAttacco tipo) {
        if (tipo == debolezza) {
            return MOLTIPLICATORE_DEBOLEZZA;
        }
        return MOLTIPLICATORE_NORMALE;
    }
}