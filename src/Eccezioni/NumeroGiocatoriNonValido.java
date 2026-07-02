package Eccezioni;

/**
 * Eccezione lanciata quando il numero di giocatori specificato non è valido
 * per l'avvio o la gestione della partita.
 */
public class NumeroGiocatoriNonValido extends Exception {

    private static final long serialVersionUID = 1L;

	/**
     * Costruttore della classe {@code NumeroGiocatoriNonValido}.
     *
     * @param msg il messaggio descrittivo dell'eccezione
     */
    public NumeroGiocatoriNonValido(String msg) {
        super(msg);
    }
}
