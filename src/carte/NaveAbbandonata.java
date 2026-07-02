package carte;

import java.util.List;
import java.util.Scanner;

import componenti.Colore;
import gioco.Giocatore;
import gioco.Gioco;
import risorse.Risorsa;

/**
 * Rappresenta la carta "Nave Abbandonata" nel gioco.
 * <p>
 * Questa carta permette ai giocatori, a turno, di decidere se esplorare una nave abbandonata,
 * affrontando un rischio: devono sacrificare umani e giorni di volo, ma in cambio guadagnano crediti.
 * </p>
 * <p>
 * Implementa l'interfaccia {@link Effetto} che definisce il metodo effetto per attivare l'azione della carta.
 * </p>
 */
public class NaveAbbandonata extends Carta implements Effetto {

    /**
     * Costruisce una nuova carta Nave Abbandonata con nome e risorse associate.
     * 
     * @param nome il nome della carta
     * @param risorseTot la lista delle risorse totali associate alla carta
     */
    public NaveAbbandonata(String nome, List<Risorsa> risorseTot) {
        super(nome, risorseTot);
    }

    /**
     * Esegue l'effetto della carta sul gioco.
     * <p>
     * Per ogni giocatore nell'ordine di rotta, chiede se vuole esplorare la nave abbandonata.
     * Se accetta, deve avere almeno 2 umani, che vengono rimossi, perde 1 giorno di volo,
     * e guadagna 3 crediti.
     * </p>
     * 
     * @param gioco l'istanza del gioco su cui applicare l'effetto
     */
    @Override
    public void effetto(Gioco gioco) {
        System.out.println("\n Carta estratta: NAVE ABBANDONATA - Opportunità rischiosa");

        Scanner sc = gioco.getScanner();

        for (Giocatore g : gioco.getGiocatorixOrdineDiRotta(gioco.getPl())) {
            System.out.print("\n" + g.getNome() + ", vuoi esplorare la nave abbandonata? (si/no): ");
            String risposta = sc.nextLine().trim().toLowerCase();

            if (!risposta.equals("si")) {
                System.out.println( g.getNome() + " ha deciso di non atterrare.");
                continue;
            }

            if (g.getUmani() < 2) {
                System.out.println("Non hai abbastanza umani per esplorare (ne servono almeno 2).");
                continue;
            }

            g.removeUmani(2);
            g.perdiGiorniDiVolo(1);
            g.setCrediti(g.getCrediti() + 3); // Aggiunta dei 3 crediti al campo intero

            System.out.println(g.getNome() + " ha perso 2 umani, ha perso 1 giorno di volo e ha guadagnato 3 crediti.");
            System.out.println(g);
        }
    }
}
