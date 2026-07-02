package Eccezioni;

/**
 * Eccezione lanciata quando si verifica un errore relativo al supporto vitale
 * per gli alieni a bordo della nave.
 */
public class SupportoVitaleAlieniException extends Exception {

    private static final long serialVersionUID = 1L;

	/**
     * Costruttore della classe {@code SupportoVitaleAlieniException}.
     *
     * @param message il messaggio descrittivo dell'eccezione
     */
    public SupportoVitaleAlieniException(String message) {
        super(message);
    }
}
