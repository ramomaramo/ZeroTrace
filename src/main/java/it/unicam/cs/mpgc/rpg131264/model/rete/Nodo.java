package it.unicam.cs.mpgc.rpg131264.model.rete;

import it.unicam.cs.mpgc.rpg131264.model.combattimento.Difesa;

import java.util.Objects;

/**
 * Dispositivo della rete che il giocatore può attaccare.
 * <p>
 * Nome e difesa non cambiano, mentre l'integrità diminuisce con gli attacchi.
 * Quando arriva a zero il nodo è compromesso. Due nodi sono uguali se hanno
 * lo stesso nome.
 */
public class Nodo {
    private final String nome;
    private final Difesa difesa;
    private int integrita;

    /**
     * Crea un nodo della rete.
     *
     * @param nome      il nome del nodo, che lo identifica nella rete
     * @param difesa    la difesa che lo protegge
     * @param integrita la resistenza iniziale; zero indica un nodo già compromesso
     * @throws IllegalArgumentException se il nome è vuoto, la difesa manca
     *                                  o l'integrità è negativa
     */
    public Nodo(String nome, Difesa difesa, int integrita) {
        if(nome == null || nome.isBlank()){
            throw new IllegalArgumentException("Il nome del nodo è obbligatorio!");
        }
        if(difesa == null){
            throw new IllegalArgumentException("Il nodo deve avere una difesa!");
        }
        if(integrita < 0){
            throw new IllegalArgumentException("L'integrità del nodo non può avere un valore negativo!");
        }
        this.nome = nome;
        this.difesa = difesa;
        this.integrita = integrita;
    }

    public String getNome() {
        return nome;
    }

    public Difesa getDifesa() {
        return difesa;
    }

    public int getIntegrita() {
        return integrita;
    }

    /**
     * Riduce l'integrità del nodo, senza scendere sotto zero.
     *
     * @param danno il danno inflitto, non negativo
     * @return l'integrità rimasta
     * @throws IllegalArgumentException se il danno è negativo
     */
    public int subisciDanno(int danno) {
        if (danno < 0) {
            throw new IllegalArgumentException("Il danno causato al nodo non può essere negativo!");
        }
        this.integrita = Math.max(0, this.integrita - danno);
        return this.integrita;
    }

    /**
     * Indica se il nodo è stato violato.
     *
     * @return {@code true} se l'integrità è zero
     */
    public boolean isCompromesso(){
        return this.integrita == 0;
    }

    @Override
    public boolean equals (Object obj){
        if (this == (obj)) return true;
        if(!(obj instanceof Nodo n)) return false;
        return this.nome.equals(n.nome);
    }

    @Override
    public int hashCode() {
        return nome.hashCode();
    }
}
