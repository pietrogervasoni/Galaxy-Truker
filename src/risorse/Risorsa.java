package risorse;

import componenti.Colore;

/**
 * Rappresenta una risorsa generica caratterizzata da un colore e un valore numerico.
 * 
 * Il colore identifica il tipo di risorsa mentre il valore ne rappresenta la quantità o il peso.
 */
public class Risorsa {
    
    private Colore colore;
    private int valore;
    
    /**
     * Costruisce una risorsa con un colore e un valore specificati.
     * 
     * @param colore il colore che identifica la risorsa
     * @param valore il valore numerico associato alla risorsa
     */
    public Risorsa(Colore colore, int valore) {
        this.setColore(colore);
        this.setValore(valore);
    }

    /**
     * Restituisce il colore della risorsa.
     * 
     * @return il colore della risorsa
     */
    public Colore getColore() {
        return colore;
    }

    /**
     * Imposta il colore della risorsa.
     * 
     * @param colore il nuovo colore da assegnare
     */
    public void setColore(Colore colore) {
        this.colore = colore;
    }

    /**
     * Restituisce il valore della risorsa.
     * 
     * @return il valore numerico della risorsa
     */
    public int getValore() {
        return valore;
    }

    /**
     * Imposta il valore della risorsa.
     * 
     * @param valore il nuovo valore da assegnare
     */
    public void setValore(int valore) {
        this.valore = valore;
    }
    
}
