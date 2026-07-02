package risorse;
import componenti.Colore;

/**
 * Rappresenta la risorsa di tipo Crediti.
 * 
 * I crediti sono una delle risorse utilizzate nel gioco, identificati
 * da un colore e un valore. Estendono la classe base Risorsa.
 * 
 * Ogni credito ha un colore associato (per identificare il giocatore o il tipo)
 * e un valore numerico che indica la quantità.
 */
public class Crediti extends Risorsa {

    /**
     * Costruisce un oggetto Crediti con un colore e un valore specificato.
     *
     * @param colore il colore associato alla risorsa
     * @param valore il valore (quantità) dei crediti
     */
    public Crediti(Colore colore, int valore) {
        super(colore, valore);
    }
}

