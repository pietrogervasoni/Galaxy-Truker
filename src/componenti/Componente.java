package componenti;

import java.util.Arrays;
import gioco.Giocatore;
import nave.Plancia;

/**
 * Classe astratta che rappresenta un componente della nave spaziale
 * I componenti possono avere connettori, uno stato, un colore, appartenere a una plancia,
 * ed essere singoli o doppi.
 */
public abstract class Componente {

    /** Stato attivo/inattivo del componente. */
    protected boolean stato;

    /** Connettori del componente nei quattro lati. */
    private int[] connettori;

    /** Plancia di appartenenza del componente. */
    private Plancia pl;

    /** Colore associato al componente (se previsto). */
    private Colore colore;

    /** Indica se il componente è doppio (vale come due unità). */
    protected boolean doppio;

    /*
     * Overloading del costruttore componente per tutti quei componenti
     * che possono essere doppi e che necessitano di una direzione per eventuali valutazioni
     */
    public Componente(int[] connettori, boolean doppio) {
        this.stato = stato;
        this.doppio = doppio;
        // il this.connettori non è davvero utile, perché i connettori non sono parametri modificabili,
        // può essere utile per verifiche e accertamenti
        this.connettori = Arrays.copyOf(connettori, connettori.length);
    }

    /*
     * Overloading del costruttore componente per le abitazioni centrali
     */
    public Componente(int[] connettori, Colore colore2) {
        this.stato = stato;
        this.colore = colore;
        // il this.connettori non è davvero utile, perché i connettori non sono parametri modificabili,
        // può essere utile per verifiche e accertamenti
        this.connettori = Arrays.copyOf(connettori, connettori.length);
    }

    /**
     * Ruota i connettori del componente in senso orario.
     * Se il componente è un motore o un cannone, ruota anche la direzione associata.
     */
    public void ruotaConnettori() {
        int[] originale = this.getConnettori();
        int[] ruotato = new int[4];

        for (int i = 0; i < 4; i++) {
            ruotato[(i + 1) % 4] = originale[i];
        }

        this.setConnettori(ruotato);

        // Se è un motore o un cannone, ruota anche la direzione
        if (this instanceof componenti.Motore motore) {
            componenti.Direzione dir = motore.getDirezione();
            motore.setDirezione(ruotaDirezioneOraria(dir));
        } else if (this instanceof componenti.Cannone cannone) {
            componenti.Direzione dir = cannone.getDirezione();
            cannone.setDirezione(ruotaDirezioneOraria(dir));
        }
    }

    /**
     * Ruota una direzione in senso orario.
     *
     * @param dir Direzione da ruotare.
     * @return Direzione ruotata in senso orario.
     */
    private componenti.Direzione ruotaDirezioneOraria(componenti.Direzione dir) {
        switch (dir) {
            case OVEST:
                return componenti.Direzione.NORD;
            case NORD:
                return componenti.Direzione.EST;
            case EST:
                return componenti.Direzione.SUD;
            case SUD:
                return componenti.Direzione.OVEST;
            default:
                // x aggiornamenti
                throw new IllegalArgumentException("Direzione non valida: " + dir);
        }
    }

    // esempio di collaborazione con l’esterno, le coordinate saranno passate dal risultato del lancio del dado
    // non credo che stampi un metodo che ritorna boolean

    /**
     * Attiva il componente se il giocatore ha energia sufficiente.
     * I componenti doppi consumano due unità di energia, quelli singoli una.
     *
     * @param giocatore Il giocatore che possiede il componente.
     * @return {@code true} se il componente è stato attivato, {@code false} altrimenti.
     */
    public boolean attivaComponente(Giocatore giocatore) {
        if (giocatore.getEnergia() != 0) {
            if (this.isDoppio() == true && giocatore.getEnergia() > 1) {
                giocatore.setEnergia(giocatore.getEnergia() - 2);
                System.out.println("il cannone è stato attivato");
                return true;

            } else if (this.isDoppio() == false) {
                giocatore.setEnergia(giocatore.getEnergia() - 1);
                System.out.println("il cannone è stato attivato");

                return true;
            }
        }
        System.out.println("non ci sono abbbastanza enegie disponibili per attivare il cannone");
        return false;
    }

    /**
     * Imposta lo stato del componente.
     *
     * @param stato Stato da assegnare.
     */
    public void setStato(boolean stato) {
        this.stato = stato;
    }

    /**
     * Restituisce una copia dell’array dei connettori.
     *
     * @return Array dei connettori.
     */
    public int[] getConnettori() {
        return Arrays.copyOf(this.connettori, this.connettori.length);
    }

    /**
     * Imposta i connettori del componente.
     *
     * @param nuoviConnettori Array dei nuovi connettori da assegnare.
     */
    public void setConnettori(int[] nuoviConnettori) {
        this.connettori = Arrays.copyOf(nuoviConnettori, nuoviConnettori.length);
    }

    /**
     * Verifica se il componente è doppio.
     *
     * @return {@code true} se è doppio, {@code false} altrimenti.
     */
    public boolean isDoppio() {
        return doppio;
    }

    /**
     * Imposta se il componente è doppio.
     *
     * @param doppio {@code true} per rendere il componente doppio, {@code false} altrimenti.
     */
    public void setDoppio(boolean doppio) {
        this.doppio = doppio;
    }
}
