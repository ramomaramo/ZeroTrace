package it.unicam.cs.mpgc.rpg131264.model.giocatore;

import it.unicam.cs.mpgc.rpg131264.model.combattimento.StrumentoHacking;

import java.util.ArrayList;
import java.util.List;

/**
 * Giocatore che attacca la rete: ne conserva statistiche, trace e inventario.
 */
public class Giocatore {
    private static final int POTENZA_INIZIALE = 10;
    private static final int STEALTH_INIZIALE = 3;
    private static final int TRACE_MASSIMO = 100;

    private final String nome;
    private final List<StrumentoHacking> inventario;
    private int potenza;
    private int stealth;
    private int trace;

    /**
     * Crea un giocatore con le statistiche iniziali e trace a zero.
     *
     * @param nome      il nome scelto dal giocatore
     * @param strumenti gli strumenti di partenza
     * @throws IllegalArgumentException se il nome è vuoto o mancano gli strumenti
     */
    public Giocatore(String nome, List<StrumentoHacking> strumenti){
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Il Nome del giocatore è obbligatorio");
        }
        if(strumenti == null || strumenti.isEmpty()){
            throw new IllegalArgumentException("Il giocatore deve avere almeno uno strumento");
        }

        this.nome = nome;
        this.inventario = new ArrayList<>(strumenti);
        this.potenza = POTENZA_INIZIALE;
        this.stealth = STEALTH_INIZIALE;
        this.trace = 0;
    }

    /**
     * Aumenta il trace, senza superare il massimo.
     *
     * @param aumento di quanto cresce il trace, non negativo
     * @throws IllegalArgumentException se l'aumento è negativo
     */
    public void aumentaTrace(int aumento){
        if(aumento < 0){
            throw new IllegalArgumentException("L'aumento del trace non può essere negativo");
        }
        this.trace = Math.min(TRACE_MASSIMO, this.trace + trace);
    }

    /**
     * Indica se il giocatore è stato scoperto.
     *
     * @return {@code true} se il trace ha raggiunto il massimo
     */
    public boolean isScoperto(){
        return trace == TRACE_MASSIMO;
    }

    /**
     * Restituisce gli strumenti posseduti.
     *
     * @return una copia dell'inventario
     */
    public List<StrumentoHacking> getStrumenti(){
        return new ArrayList<>(inventario);
    }

    public String getNome() {
        return nome;
    }

    public int getPotenza() {
        return potenza;
    }

    public int getStealth() {
        return stealth;
    }

    public int getTrace() {
        return trace;
    }
}



