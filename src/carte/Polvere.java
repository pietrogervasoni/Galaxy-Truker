package carte;

import gioco.Giocatore;
import gioco.Gioco;
import nave.PlanciaVolo;
import risorse.Risorsa;

import java.util.Collections;
import java.util.List;

/**
 * Rappresenta una carta evento chiamata "Polvere di Stelle".
 * <p>
 * Quando viene attivata, questa carta fa perdere giorni di volo ai giocatori
 * in base al numero di connettori esposti. I giocatori vengono mossi indietro
 * sulla plancia per ogni connettore esposto, in ordine inverso di posizione
 * (dal giocatore più indietro al più avanti).
 * </p>
 */
public class Polvere extends Carta {

    /**
     * Costruttore della classe Polvere.
     *
     * @param nome        Il nome della carta.
     * @param risorseTot  Le risorse associate alla carta.
     */
    public Polvere(String nome, List<Risorsa> risorseTot) {
        super(nome, risorseTot);
        // TODO Auto-generated constructor stub
    }

    /**
     * Applica l'effetto della carta "Polvere di Stelle".
     * <p>
     * Ogni giocatore perde un numero di giorni di volo pari al numero di connettori esposti.
     * Viene anche spostato indietro sulla plancia di volo di un'unità per ogni connettore esposto.
     * L'effetto viene applicato in ordine inverso rispetto alla posizione sulla plancia,
     * iniziando dal giocatore più indietro.
     * </p>
     *
     * @param gioco Il contesto di gioco corrente.
     */
    @Override
    public void effetto(Gioco gioco) {
        // Ottieni la lista dei giocatori attuali in ordine
        List<Giocatore> giocatori = gioco.getGiocatorixOrdineDiRotta(gioco.getPl());
        Collections.reverse(giocatori); // dal più indietro al più avanti

        for (Giocatore g : giocatori) {
            int connettoriEsposti = g.contaConnettoriEsposti();
            g.perdiGiorniDiVolo(connettoriEsposti);

            for (int i = 0; i < connettoriEsposti; i++) {
                gioco.getPl().muoviGiocatore(g.getNome(), -1);
            }
        }
        System.out.println("Effetto Polvere di Stelle applicato.");
    }

    /**
     * Restituisce una descrizione testuale della carta "Polvere di Stelle",
     * includendo l'effetto applicato ai giocatori.
     *
     * @return Descrizione della carta.
     */
    @Override
    public String toString() {
        return "Carta Evento: " + getNome() + "\n" +
               "Effetto: Ogni giocatore perde tanti giorni di volo quanti sono i suoi connettori esposti.\n" +
               "I giocatori vengono mossi indietro sulla plancia di volo per ogni connettore esposto.\n" +
               "L'effetto si applica in ordine inverso di posizione (dal più indietro al più avanti).";
    }
}

