package it.unicam.cs.mpgc.rpg131264.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DifesaTest {

    @Test
    void honeypotAggiungeTrentaAlTrace(){
        Difesa honeypot = new Honeypot();
        int risultato = honeypot.modificaTrace(6);
        assertEquals(36, risultato);
    }

    @Test
    void idsAggiunge50percentoAlTrace(){
        Difesa ids = new Ids();
        int risultato = ids.modificaTrace(9);
        assertEquals(13, risultato);
    }

    @Test
    void firewallMoltiplica2ControAttaccoSociale(){
        Difesa firewall = new DifesaSemplice("Firewall", TipoAttacco.SOCIALE);
        int risultato = firewall.moltiplicatore(TipoAttacco.SOCIALE);
        assertEquals(2, risultato);
    }

    @Test
    void firewallMoltiplica1ControAttaccoCredenziali(){
        Difesa firewall = new DifesaSemplice("Firewall", TipoAttacco.SOCIALE);
        int risultato = firewall.moltiplicatore(TipoAttacco.CREDENZIALI);
        assertEquals(1, risultato);
    }
}
