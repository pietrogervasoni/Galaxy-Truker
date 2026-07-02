package carte;

import java.util.ArrayList;
import java.util.List;

import risorse.Merci;

/**
 * Rappresenta un pianeta nel gioco, contenente merci e informazioni
 * sui giorni di volo necessari per raggiungerlo e sul suo stato di occupazione.
 */
public class Pianeta {
    private List<risorse.Merci> merci;
    private boolean occupato;
    private int giorniDiVolo;

    /**
     * Costruisce un pianeta con una lista di merci e un numero di giorni di volo.
     * 
     * @param merciFornite la lista delle merci presenti sul pianeta
     * @param giorniDiVolo il numero di giorni di volo necessari per raggiungere il pianeta
     */
    public Pianeta(List<risorse.Merci> merciFornite, int giorniDiVolo) {
        this.merci = new ArrayList<>(merciFornite);
        this.giorniDiVolo = giorniDiVolo;
        this.occupato = false;
    }

    /**
     * Restituisce il numero di giorni di volo necessari per raggiungere il pianeta.
     * 
     * @return giorni di volo
     */
    public int getGiorniDiVolo() {
        return giorniDiVolo;
    }

    /**
     * Indica se il pianeta è attualmente occupato.
     * 
     * @return true se occupato, false altrimenti
     */
    public boolean isOccupato() {
        return occupato;
    }

    /**
     * Segna il pianeta come occupato.
     */
    public void occupa() {
        this.occupato = true;
    }

    /**
     * Restituisce una copia della lista delle merci presenti sul pianeta.
     * 
     * @return lista di merci
     */
    public List<Merci> getListaMerci() {
        return new ArrayList<>(merci);
    }
    
    /**
     * Rimuove una specifica merce dalla lista delle merci del pianeta.
     * 
     * @param m la merce da rimuovere
     */
    public void rimuoviMerce(Merci m) {
        merci.remove(m);
    }
    
    /**
     * Restituisce una rappresentazione testuale del pianeta,
     * indicando le merci presenti, i giorni di volo e lo stato di occupazione.
     * 
     * @return descrizione del pianeta
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(" Pianeta con merci: ");
        for (Merci m : merci) {
            sb.append(m.getColore()).append(" ");
        }
        sb.append("| Giorni di volo persi: ").append(giorniDiVolo);
        sb.append(" | ").append(occupato ? "Occupato" : "Disponibile");
        return sb.toString();
    }
}
