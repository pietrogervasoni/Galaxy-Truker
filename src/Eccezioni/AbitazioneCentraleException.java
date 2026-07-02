package Eccezioni;

/**
 * Eccezione personalizzata utilizzata per segnalare errori relativi all'AbitazioneCentrale.
 * Estende {@link Exception}.
 */
public class AbitazioneCentraleException extends Exception {
    
    private static final long serialVersionUID = 1L;

	/**
     * Costruisce una nuova eccezione {@code AbitazioneCentraleException} con il messaggio specificato.
     *
     * @param message Il messaggio descrittivo dell'errore.
     */
    public AbitazioneCentraleException(String message) {
        super(message);
    }
}

