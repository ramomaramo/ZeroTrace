package it.unicam.cs.mpgc.rpg131264.model.rete;


import it.unicam.cs.mpgc.rpg131264.model.combattimento.NessunaDifesa;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test sui collegamenti della rete e sui nodi attaccabili.
 * <p>
 * La rete di prova è una catena A - B - C, con solo A compromesso.
 */


public class ReteTest {
    private Rete rete;
    private Nodo a;
    private Nodo b;
    private Nodo c;

    /**
     * Ricrea la rete di prova prima di ogni test.
     */
    @BeforeEach
    void simulazioneRete(){
        rete = new Rete();
        a = new Nodo("A", new NessunaDifesa(), 0);
        b = new Nodo("B", new NessunaDifesa(), 10);
        c = new Nodo("C", new NessunaDifesa(), 10);

        rete.aggiungiNodo(a);
        rete.aggiungiNodo(b);
        rete.aggiungiNodo(c);
        rete.collega(a, b);
        rete.collega(b, c);
    }

    @Test
    void ilCollegamentoValeInEntrambeLeDirezioni(){
        assertTrue(rete.vicini(a).contains(b));
        assertTrue((rete.vicini(b).contains(a)));
    }

    @Test
    void soloIviciniDiUnNodoCompromessoSonoAttaccabili(){
        assertEquals(Set.of(b), rete.nodiAttaccabili());
    }

    @Test
    void modificareLaCopiaNonCambiaLaRete(){
        rete.vicini(a).clear();
        assertTrue(rete.vicini(a).contains(b));
    }
}
