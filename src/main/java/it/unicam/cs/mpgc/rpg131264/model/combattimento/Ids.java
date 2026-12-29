package it.unicam.cs.mpgc.rpg131264.model.combattimento;

/**
 * Intrusion Detection System: debole alla persistenza,
 * aumenta del 50% il trace degli attacchi.
 */
public final class Ids implements Difesa {

    private static final int PERCENTUALE_TRACE = 150;
    private final Difesa difesaInterna = new DifesaSemplice("IDS", TipoAttacco.PERSISTENZA);

    @Override
    public String nome() {
        return difesaInterna.nome();
    }

    @Override
    public int moltiplicatore(TipoAttacco tipo) {
        return difesaInterna.moltiplicatore(tipo);
    }

    @Override
    public int modificaTrace(int trace){
        return trace * PERCENTUALE_TRACE / 100;
    }
}
