package it.unicam.cs.mpgc.rpg131264.model.combattimento;

/**
 * Strumento con cui il giocatore attacca un nodo della rete.
 * <p>
 * È immutabile: le sue caratteristiche non cambiano durante la partita.
 *
 * @param nome    il nome mostrato al giocatore
 * @param tipo    la categoria dell'attacco, da cui dipende l'efficacia sulle difese
 * @param potenza il contributo al danno inflitto, maggiore di zero
 * @param rumore  di quanto l'uso aumenta il rischio di essere rilevati, da zero in su
 */
public record StrumentoHacking(String nome, TipoAttacco tipo, int potenza, int rumore) {

    /**
     * Controlla i valori prima che vengano assegnati ai campi.
     *
     * @throws IllegalArgumentException se il nome è vuoto, il tipo manca
     *                                  o un valore numerico non è valido
     */
    public StrumentoHacking {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome dello strumento è obbligatorio");
        }
        if (tipo == null) {
            throw new IllegalArgumentException("Il tipo di attacco è obbligatorio");
        }
        if (potenza <= 0) {
            throw new IllegalArgumentException("La potenza deve essere maggiore di zero");
        }
        if (rumore < 0) {
            throw new IllegalArgumentException("Il rumore non può essere negativo");
        }
    }
}