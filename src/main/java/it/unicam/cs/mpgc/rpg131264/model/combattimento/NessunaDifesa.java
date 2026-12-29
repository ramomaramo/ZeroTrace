package it.unicam.cs.mpgc.rpg131264.model.combattimento;

/**
 * Difesa dei nodi non protetti, come il Punto d'accesso.
 * <p>
 * Evita di usare "null" per indicare l'assenza di una difesa.
 */

public final class NessunaDifesa implements Difesa{


    @Override
    public String nome() {
        return "Nessuna";
    }

    @Override
    public int moltiplicatore(TipoAttacco tipo) {
        return MOLTIPLICATORE_NORMALE;
    }
}
