package componenti;

import gioco.Giocatore;

/**
 * Rappresenta un cannone della nave spaziale 
 * Il cannone può essere singolo o doppio e ha una direzione di puntamento.
 * Estende {@link Componente}.
 */
public class Cannone extends Componente {
    
    /** Direzione in cui il cannone è orientato. */
    private Direzione direzione;

    /**
     * Costruisce un cannone con i connettori specificati, lo stato doppio e una direzione assegnata.
     *
     * @param connettori Array di interi che rappresentano i connettori nei quattro lati.
     * @param doppio     Indica se il cannone è un componente doppio.
     * @param direzione  La direzione in cui il cannone è orientato.
     */
    public Cannone(int[] connettori, boolean doppio, Direzione direzione) {
        super(connettori, doppio);
        this.setDirezione(direzione);
    }

    /**
     * Calcola la potenza di fuoco del cannone in base al tipo (singolo o doppio), 
     * alla direzione e alla disponibilità di energia del giocatore.
     * I cannoni doppi consumano energia e infliggono più danni.
     *
     * @param giocatore Il giocatore che possiede il cannone.
     * @return La potenza di fuoco calcolata.
     */
    public float getPotenzaDiFuoco(Giocatore giocatore) {
        float potenza = 0;

        boolean doppio = this.isDoppio();
        Direzione dir = this.getDirezione();
        boolean haEnergia = giocatore.getEnergia() > 0;

        if (doppio && haEnergia) {
            if (dir == Direzione.NORD) {
                giocatore.consumareEnergia();
                potenza += 2;
            } else if (dir == Direzione.OVEST || dir == Direzione.EST || dir == Direzione.SUD) {
                giocatore.consumareEnergia();
                potenza += 1;
            }
        } else if (!doppio) {
            if (dir == Direzione.NORD) {
                potenza += 1;
            } else if (dir == Direzione.OVEST || dir == Direzione.EST || dir == Direzione.SUD) {
                potenza += 0.5;
            }
        }

        return potenza;
    }

    /**
     * Restituisce la direzione in cui è orientato il cannone.
     *
     * @return La direzione del cannone.
     */
    public Direzione getDirezione() {
        return direzione;
    }

    /**
     * Imposta la direzione del cannone.
     *
     * @param direzione La nuova direzione da assegnare al cannone.
     */
    public void setDirezione(Direzione direzione) {
        this.direzione = direzione;
    }

    /**
     * Restituisce una rappresentazione testuale del cannone, indicando la direzione
     * e se si tratta di un cannone doppio.
     *
     * @return Una stringa descrittiva del cannone.
     */
    @Override
    public String toString() {
        return "Cannone [" + direzione + (isDoppio() ? ", doppio" : "") + "]";
    }
}
