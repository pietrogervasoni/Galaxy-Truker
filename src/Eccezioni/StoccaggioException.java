package Eccezioni;

/**
 * Eccezione lanciata quando si verifica un errore durante l'operazione
 * di stoccaggio delle merci, ad esempio se lo spazio è pieno o se il colore non è compatibile.
 */
public class StoccaggioException extends Exception {

    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	/**
     * Costruttore della classe {@code StoccaggioException}.
     *
     * @param message il messaggio descrittivo dell'eccezione
     */
    public StoccaggioException(String message) {
        super(message);
    }
}
