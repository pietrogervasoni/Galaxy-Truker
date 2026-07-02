package componenti;

import java.util.ArrayList;
import java.util.List;

import gioco.Giocatore;

/**
 * La classe {@code Scudo} rappresenta un componente difensivo installabile su un'astronave.
 * <p>
 * Uno scudo può proteggere la nave da un attacco proveniente da una o più direzioni specifiche,
 * indicate nella configurazione dei connettori tramite il valore speciale {@code 6}.
 * Lo scudo può essere attivato utilizzando una quantità di energia del {@link Giocatore}
 * e fornisce protezione solo una volta prima di disattivarsi automaticamente.
 */
public class Scudo extends Componente {

    private boolean attivo;
    private Direzione[] protette;

    /**
     * Costruisce un nuovo {@code Scudo} con i connettori specificati e lo stato "doppio".
     * <p>
     * Le direzioni protette vengono determinate automaticamente dai valori dei connettori.
     *
     * @param connettori array di interi che rappresentano i valori dei connettori in ordine:
     *                   Nord, Est, Sud, Ovest. Il valore {@code 6} indica una direzione protetta.
     * @param doppio     indica se il componente è di tipo doppio.
     */
    public Scudo(int[] connettori, boolean doppio) {
        super(connettori, doppio);
        this.attivo = false;
        this.protette = calcolaDirezioniProtette(connettori);
    }

    /**
     * Calcola le direzioni protette leggendo i valori {@code 6} nei connettori.
     *
     * @param connettori array di valori dei connettori.
     * @return array di {@link Direzione} che indicano da dove lo scudo protegge.
     */
    private Direzione[] calcolaDirezioniProtette(int[] connettori) {
        Direzione[] tutte = Direzione.values();
        List<Direzione> protetteList = new ArrayList<>();

        for (int i = 0; i < 4; i++) {
            if (connettori[i] == 6) {
                protetteList.add(tutte[i]);
            }
        }

        return protetteList.toArray(new Direzione[0]);
    }

    /**
     * Tenta di attivare lo scudo consumando energia dal {@link Giocatore}.
     *
     * @param giocatore il giocatore che possiede l'astronave.
     * @return {@code true} se lo scudo è stato attivato correttamente, {@code false} altrimenti.
     */
    public boolean attivaScudo(Giocatore giocatore) {
        if (giocatore.getEnergia() > 0) {
            giocatore.consumareEnergia();
            this.attivo = true;
            return true;
        }
        return false;
    }

    /**
     * Disattiva manualmente lo scudo.
     */
    public void disattivaScudo() {
        this.attivo = false;
    }

    /**
     * Verifica se lo scudo protegge dalla direzione indicata.
     * Se lo scudo è attivo e copre la direzione specificata, la protezione è concessa
     * e lo scudo si disattiva immediatamente.
     *
     * @param direzione la direzione da cui proviene l’attacco.
     * @param giocatore il giocatore che possiede lo scudo (necessario per verifiche contestuali).
     * @return {@code true} se la direzione è protetta e lo scudo era attivo, {@code false} altrimenti.
     */
    public boolean protegge(Direzione direzione, Giocatore giocatore) {
        if (attivo) {
            for (Direzione d : protette) {
                if (d == direzione) {
                    this.attivo = false; // Protegge una sola volta
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Verifica se lo scudo è attualmente attivo.
     *
     * @return {@code true} se lo scudo è attivo, {@code false} se è disattivato.
     */
    public boolean isAttivo() {
        return attivo;
    }

    /**
     * Restituisce l'elenco delle direzioni da cui lo scudo offre protezione.
     *
     * @return array di {@link Direzione} protette.
     */
    public Direzione[] getProtette() {
        return protette;
    }

    /**
     * Imposta manualmente le direzioni protette.
     *
     * @param protette array aggiornato di {@link Direzione} da proteggere.
     */
    public void setProtette(Direzione[] protette) {
        this.protette = protette;
    }

    /**
     * Attiva lo scudo usando il metodo {@link #attivaScudo(Giocatore)}.
     * Metodo specifico richiesto per la compatibilità con la classe {@link Componente}.
     *
     * @param g il {@link Giocatore} che tenta di attivare il componente.
     * @return sempre {@code true}, anche se l'attivazione fallisce internamente.
     */
    @Override
    public boolean attivaComponente(Giocatore g) {
        this.attivaScudo(g);
        return true;
    }
}
