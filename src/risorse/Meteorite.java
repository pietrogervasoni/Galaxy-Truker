package risorse;

import componenti.Colore;
import componenti.Direzione;

/**
 * Rappresenta un Meteorite come risorsa del gioco.
 * 
 * Un meteorite ha un colore, un valore, una direzione di movimento
 * e una grandezza. Estende la classe Risorsa, aggiungendo informazioni
 * specifiche relative al meteorite.
 */
public class Meteorite extends Risorsa {
    
    private Direzione direzione;
    private int grandezza;
    
    /**
     * Costruisce un meteorite con colore, valore, direzione e grandezza specificati.
     * 
     * @param colore il colore associato al meteorite
     * @param valore il valore numerico del meteorite
     * @param direzione la direzione del meteorite
     * @param grandezza la grandezza del meteorite
     */
    public Meteorite(Colore colore, int valore, Direzione direzione, int grandezza) {
        super(colore, valore);
        this.setDirezione(direzione);
        this.setGrandezza(grandezza);
    }

    /**
     * Restituisce la direzione del meteorite.
     * 
     * @return la direzione
     */
    public Direzione getDirezione() {
        return direzione;
    }

    /**
     * Imposta la direzione del meteorite.
     * 
     * @param direzione la nuova direzione
     */
    public void setDirezione(Direzione direzione) {
        this.direzione = direzione;
    }

    /**
     * Restituisce la grandezza del meteorite.
     * 
     * @return la grandezza
     */
    public int getGrandezza() {
        return grandezza;
    }

    /**
     * Imposta la grandezza del meteorite.
     * 
     * @param grandezza la nuova grandezza
     */
    public void setGrandezza(int grandezza) {
        this.grandezza = grandezza;
    }
}

