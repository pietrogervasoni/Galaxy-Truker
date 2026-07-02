package componenti;

import gioco.Giocatore;

/**
 * Rappresenta un motore della nave, che può essere singolo o doppio.
 * I motori hanno una potenza, una direzione e possono richiedere energia per funzionare.
 */
public class Motore extends Componente {
    
    /** Potenza del motore (1 per motori singoli, 2 per motori doppi). */
    private int potenza;

    /** Direzione verso cui è orientato il motore. */
    private Direzione direzione;

    /** Energia necessaria per attivare il motore (0 se singolo, 1 se doppio). */
    private int energiaNecessaria; // 0 = non necessita energia, 1 = necessita 1 energia

    /**
     * Costruttore del motore.
     *
     * @param connettori Array di connettori del componente.
     * @param doppio     Indica se il motore è doppio.
     * @param direzione  Direzione verso cui è orientato il motore.
     */
    public Motore(int[] connettori, boolean doppio, Direzione direzione) {
        super(connettori, doppio);
        this.direzione = direzione;

        if (doppio) {
            this.potenza = 2;
            this.energiaNecessaria = 1;
        } else {
            this.potenza = 1;
            this.energiaNecessaria = 0;
        }
    }

    /**
     * Restituisce l’energia necessaria per attivare il motore.
     *
     * @return Energia necessaria (0 o 1).
     */
    public int getEnergiaNecessaria() {
        return energiaNecessaria;
    }

    /**
     * Restituisce la direzione del motore.
     *
     * @return Direzione del motore.
     */
    public Direzione getDirezione() {
        return direzione;
    }

    /**
     * Imposta la direzione del motore.
     *
     * @param direzione Direzione da assegnare.
     */
    public void setDirezione(Direzione direzione) {
        this.direzione = direzione;
    }

    /**
     * Calcola la potenza del motore tenendo conto dell’energia disponibile del giocatore.
     * I motori doppi richiedono energia per funzionare, i singoli no.
     *
     * @param giocatore Il giocatore che controlla il motore.
     * @return Potenza attiva del motore (0 se non attivabile).
     */
    public int getPotenzaMotore(Giocatore giocatore) {
        if (energiaNecessaria == 0) {
            return potenza; // motore singolo, sempre attivo
        }

        if (giocatore.getEnergia() >= energiaNecessaria) {
            giocatore.consumareEnergia(); // consuma 1 energia
            return potenza;
        }

        return 0; // motore doppio ma senza energia = non attivo
    }

    /**
     * Restituisce una rappresentazione testuale del motore.
     *
     * @return Stringa descrittiva del motore.
     */
    @Override
    public String toString() {
        return "Motore [potenza=" + potenza + ", energiaNecessaria=" + energiaNecessaria + ", direzione=" + direzione + "]";
    }
}
