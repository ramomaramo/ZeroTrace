package it.unicam.cs.mpgc.rpg131264.model.engine;

/**
 * Risultato di un attacco.
 *
 * @param danno        il danno inflitto al nodo
 * @param aumentoTrace di quanto è salito il trace
 */
public record EsitoAttacco (int danno, int aumentoTrace) {
}
