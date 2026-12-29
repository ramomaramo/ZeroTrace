package it.unicam.cs.mpgc.rpg131264.model.rete;

import it.unicam.cs.mpgc.rpg131264.model.combattimento.NessunaDifesa;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test sull'integrità e sull'uguaglianza dei nodi.
 */
class NodoTest {

    @Test
    void integritaNonScendeSottoZero() {
        Nodo nodo = new Nodo("A", new NessunaDifesa(), 10);

        nodo.subisciDanno(30);

        assertEquals(0, nodo.getIntegrita());
        assertTrue(nodo.isCompromesso());
    }

    @Test
    void nodiConLoStessoNomeSonoUguali() {
        Nodo primo = new Nodo("A", new NessunaDifesa(), 10);
        Nodo secondo = new Nodo("A", new NessunaDifesa(), 50);

        assertEquals(primo, secondo);
        assertEquals(primo.hashCode(), secondo.hashCode());
    }
}