
package componenti;

/**
 * Rappresenta l'abitazione centrale della nave spaziale
 * Contiene inizialmente 2 umani ed è caratterizzata da un colore specifico.
 * Estende {@link Componente}.
 */
public class AbitazioneCentrale extends Componente {
    
    /** Numero di umani presenti nell'abitazione centrale. Inizialmente è 2. */
    private int umani = 2;
    
    /**
     * Costruisce un'AbitazioneCentrale con i connettori specificati e un colore assegnato.
     *
     * @param connettori Array di interi che rappresentano i connettori nei quattro lati.
     * @param colore     Il colore associato all'abitazione centrale.
     */
    public AbitazioneCentrale(int[] connettori, Colore colore) {
        super(connettori, colore);
    }

    /**
     * Restituisce il numero attuale di umani presenti nell'abitazione centrale.
     *
     * @return Il numero di umani.
     */
    public int getNumUmani() {
        // TODO Auto-generated method stub
        return umani;
    }

}
