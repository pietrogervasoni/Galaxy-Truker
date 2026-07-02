package componenti;

/**
 * Rappresenta una componente abitativa della nave spaziale
 * Ogni Abitazione contiene inizialmente 2 umani.
 * Estende {@link Componente}.
 */
public class Abitazione extends Componente {
    
    /** Numero di umani presenti nell'abitazione. Inizialmente è 2. */
    private int numUmani = 2;
    
    /**
     * Costruisce un'Abitazione con i connettori specificati e un eventuale stato doppio.
     *
     * @param connettori Array di interi che rappresentano i connettori nei quattro lati.
     * @param doppio     Indica se l'abitazione è un componente doppio.
     */
    public Abitazione(int[] connettori, boolean doppio) {
        super(connettori, doppio);
    }
    
    /**
     * Restituisce il numero attuale di umani presenti nell'abitazione.
     *
     * @return Il numero di umani.
     */
    public int getNumUmani() {
        return numUmani;
    }

    /**
     * Imposta un nuovo numero di umani nell'abitazione.
     *
     * @param numUmani Il nuovo numero di umani da assegnare.
     * @return Il numero di umani appena impostato.
     */
    public int setNumUmani(int numUmani) {
        this.numUmani = numUmani;
        return numUmani;
    }

    /**
     * Restituisce una rappresentazione testuale dell'abitazione.
     *
     * @return La stringa "Abitazione;".
     */
    @Override
    public String toString() {
        return "Abitazione;";
    }
}
