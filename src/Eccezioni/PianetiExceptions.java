package Eccezioni;

/**
 * Eccezione lanciata quando si verifica un errore durante la gestione dei pianeti
 * nel corso del gioco.
 */
public class PianetiExceptions extends Exception {

    private static final long serialVersionUID = 1L;

	/**
     * Costruttore della classe {@code PianetiExceptions}.
     *
     * @param message il messaggio descrittivo dell'eccezione
     */
    public PianetiExceptions(String message) {
        super(message);
    }
}
