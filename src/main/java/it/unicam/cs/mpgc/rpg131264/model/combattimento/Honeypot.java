package it.unicam.cs.mpgc.rpg131264.model.combattimento;

/**
 * Server esca: non ha debolezze e chi lo attacca
 * subisce una forte penalità sul trace.
 */
public final class Honeypot implements Difesa {

    private static final int PENALITA_TRACE = 30;


    @Override
    public String nome() {
        return "Honeypot";
    }

    @Override
    public int moltiplicatore(TipoAttacco tipo) {
        return MOLTIPLICATORE_NORMALE;
    }

    @Override
    public int modificaTrace(int trace){
        return trace + PENALITA_TRACE;
    }
}
