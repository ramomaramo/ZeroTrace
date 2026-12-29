package it.unicam.cs.mpgc.rpg131264.model.combattimento;

import java.util.HashMap;
import java.util.Map;

/**
 * Blue Team che si rinforza contro i tipi di attacco ripetuti.
 * <p>
 * Ogni ripetizione toglie il 20% di efficacia, fino a un minimo del 40%.
 * Usare un altro tipo fa recuperare un 20%.
 */
public class BlueTeamAdattivo implements StrategiaDifensiva{

    private static final int EFFICACIA_PIENA = 100;
    private static final int RIDUZIONE = 20;
    private static final int LIVELLO_MASSIMO = 3;

    private final Map<TipoAttacco, Integer> memoria = new HashMap<>();

    @Override
    public int efficacia(TipoAttacco tipo) {
        return EFFICACIA_PIENA - RIDUZIONE * livello(tipo);
    }

    @Override
    public void registra(TipoAttacco tipo) {
        for(TipoAttacco corrente : TipoAttacco.values()){
            if (corrente == tipo){
                memoria.put(corrente, Math.min(LIVELLO_MASSIMO, livello(corrente) + 1));
            }else{
                memoria.put(corrente, Math.max(0, livello(corrente) - 1 ));
            }
        }
    }

    private int livello (TipoAttacco tipo){
        //restituisce il valore della chiave ovvero il livello del tipo di attacco.
        //se non è stato associato alcun livello restituisce 0.
        return memoria.getOrDefault(tipo, 0);
    }
}
