package risorse;

import componenti.Colore;

/**
 * Rappresenta la risorsa di tipo Merci.
 * 
 * Le merci sono una tipologia di risorsa del gioco, caratterizzate
 * da un colore e un valore numerico. Estendono la classe astratta Risorsa.
 * 
 * Ogni istanza di Merci rappresenta una quantità trasportabile legata
 * a un determinato colore, spesso associato al giocatore o a un tipo specifico.
 */
public class Merci extends Risorsa {

    /**
     * Costruisce un oggetto Merci con un colore e un valore specificato.
     *
     * @param colore il colore associato alla merce
     * @param valore il valore (quantità) della merce
     */
    public Merci(Colore colore, int valore) {
        super(colore, valore);
    }
}
