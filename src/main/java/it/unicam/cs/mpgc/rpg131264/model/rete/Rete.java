package it.unicam.cs.mpgc.rpg131264.model.rete;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Rete di nodi collegati tra loro, rappresentata con liste di adiacenza.
 * <p>
 * I collegamenti valgono in entrambe le direzioni.
 */
public class Rete {

    //key --> nodo, value --> i vicini del nodo
    private final Map<Nodo, Set<Nodo>> viciniPerNodo = new HashMap<>();


    /**
     * Aggiunge un nodo, inizialmente senza nodi vicini collegati ad esso.
     *
     * @param nodo il nodo da aggiungere
     * @throws IllegalArgumentException se il nodo manca o è già presente
     */
    public void aggiungiNodo(Nodo nodo){
        if(nodo == null){
            throw new IllegalArgumentException("Il nodo è obbligatorio");
        }
        if(viciniPerNodo.containsKey(nodo)){
            throw new IllegalArgumentException("Nodo già presente: " + nodo.getNome());
        }
        //inizialmente il nodo non ha vicini quindi come value creiamo un nuovo hashset
        viciniPerNodo.put(nodo, new HashSet<>());
    }

    /**
     * Collega due nodi della rete.
     *
     * @param primo   un nodo della rete
     * @param secondo un altro nodo della rete
     * @throws IllegalArgumentException se un nodo non fa parte della rete
     *                                  o i due nodi coincidono
     */
    public void collega(Nodo primo, Nodo secondo){
        controllaPresente(primo);
        controllaPresente(secondo);
        if(primo.equals(secondo)){
            throw new IllegalArgumentException("Un nodo non può essere collegato a se stesso");
        }
        //get(primo) restituisce l'insieme dei vicini di primo
        //add(secondo) aggiunge il secondo nodo a quell'insieme
        viciniPerNodo.get(primo).add(secondo);
        viciniPerNodo.get(secondo).add(primo);
    }

    /**
     * Restituisce i nodi vicini collegati direttamente a un nodo.
     *
     * @param nodo un nodo della rete
     * @return una copia dell'insieme dei vicini
     * @throws IllegalArgumentException se il nodo non fa parte della rete
     */
    public Set<Nodo> vicini(Nodo nodo){
        controllaPresente(nodo);
        return new HashSet<>(viciniPerNodo.get(nodo));
    }

    /**
     * Restituisce i nodi non ancora compromessi e collegati
     * ad almeno un nodo compromesso.
     *
     * @return i nodi che il giocatore può attaccare
     */
    public Set<Nodo> nodiAttaccabili(){
        Set<Nodo> attaccabili = new HashSet<>();
        //ciclo sull'insieme di nodi
        for(Nodo nodo : viciniPerNodo.keySet()){
            //se il nodo è compromesso allora ciclo su tutti i suoi vicini e li aggiungo ai nodi attaccabili
            if(nodo.isCompromesso()){
                for(Nodo vicino : viciniPerNodo.get(nodo)){
                    attaccabili.add(vicino);
                }
            }
        }
        return attaccabili;
    }


    private void controllaPresente(Nodo nodo) {
        if(!viciniPerNodo.containsKey(nodo)){
            throw new IllegalArgumentException("Il nodo non fa parte della rete");
        }
    }


}
