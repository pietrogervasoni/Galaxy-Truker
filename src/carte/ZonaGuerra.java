package carte;

import java.util.List;
import java.util.Scanner;

import componenti.Cannone;
import componenti.Componente;
import componenti.Direzione;
import componenti.Scudo;
import gioco.Dadi;
import gioco.Giocatore;
import gioco.Gioco;
import nave.Casella;
import nave.Plancia;
import risorse.Risorsa;
import nave.Spazio;

/**
 * Rappresenta la carta "Zona di Guerra", che penalizza i giocatori
 * in base a specifici criteri (meno equipaggio, potenza motrice, fuoco).
 */
public class ZonaGuerra extends Carta implements Effetto {

    /**
     * Costruttore della carta ZonaGuerra.
     *
     * @param nome        Nome della carta.
     * @param risorseTot  Lista delle risorse associate alla carta.
     */
    public ZonaGuerra(String nome, List<Risorsa> risorseTot) {
        super(nome, risorseTot);
    }

    /**
     * Applica l'effetto della carta: penalizza i giocatori con le peggiori caratteristiche.
     */
    @Override
    public void effetto(Gioco gioco) {
        System.out.println("Carta: Zona di guerra attivata!");

        Dadi dado = new Dadi();

        // Penalità per il giocatore con meno equipaggio
        Giocatore menoUmani = menoUmani(gioco);
        System.out.println("❌ Il giocatore " + menoUmani.getNome() + " ha meno equipaggio: perde 3 giorni di volo.");
        menoUmani.perdiGiorniDiVolo(3);

        // Penalità per il giocatore con meno potenza motrice
        Giocatore menoMotore = menoPotenzaMotrice(gioco);
        System.out.println("❌ Il giocatore " + menoMotore.getNome() + " ha meno potenza motrice: perde 2 membri dell'equipaggio.");
        menoMotore.removeUmani(2);

        // Penalità per il giocatore con meno potenza di fuoco: subisce due cannonate
        Giocatore menoFuoco = menoPotenzaFuoco(gioco);
        System.out.println("❌ Il giocatore " + menoFuoco.getNome() + " ha meno potenza di fuoco: subisce due colpi di cannone.");
        applicaEffettoMeteorite(menoFuoco, dado.roll(), 1, Direzione.SUD); // colpo piccolo
        applicaEffettoMeteorite(menoFuoco, dado.roll(), 2, Direzione.SUD); // colpo grande
    }

    /**
     * Trova il giocatore con meno membri dell'equipaggio.
     */
    private Giocatore menoUmani(Gioco gioco) {
        Giocatore peggiore = gioco.getGiocatori().get(0);
        for (Giocatore g : gioco.getGiocatori()) {
            if (g.getUmani() < peggiore.getUmani() || 
                (g.getUmani() == peggiore.getUmani() && g.getGiorniDiVolo() < peggiore.getGiorniDiVolo())) {
                peggiore = g;
            }
        }
        return peggiore;
    }

    /**
     * Trova il giocatore con meno potenza motrice.
     */
    private Giocatore menoPotenzaMotrice(Gioco gioco) {
        Giocatore peggiore = gioco.getGiocatori().get(0);
        for (Giocatore g : gioco.getGiocatori()) {
            float potenza = g.calcolaPotenzaMotoreConEnergia();
            float minPotenza = peggiore.calcolaPotenzaMotoreConEnergia();
            if (potenza < minPotenza || 
                (potenza == minPotenza && g.getGiorniDiVolo() < peggiore.getGiorniDiVolo())) {
                peggiore = g;
            }
        }
        return peggiore;
    }

    /**
     * Trova il giocatore con meno potenza di fuoco.
     */
    private Giocatore menoPotenzaFuoco(Gioco gioco) {
        Giocatore peggiore = gioco.getGiocatori().get(0);
        for (Giocatore g : gioco.getGiocatori()) {
            float potenza = g.calcolaPotenzaFuocoConEnergia();
            float minPotenza = peggiore.calcolaPotenzaFuocoConEnergia();
            if (potenza < minPotenza || 
                (potenza == minPotenza && g.getGiorniDiVolo() < peggiore.getGiorniDiVolo())) {
                peggiore = g;
            }
        }
        return peggiore;
    }

    /**
     * Applica un colpo (meteorite o cannonata) alla plancia di un giocatore.
     *
     * @param g          Giocatore bersagliato.
     * @param colonna    Colonna in cui il colpo colpisce.
     * @param grandezza  Dimensione del colpo (1 = piccolo, 2 = grande).
     * @param direzione  Direzione da cui proviene il colpo.
     */
    private void applicaEffettoMeteorite(Giocatore g, int colonna, int grandezza, Direzione direzione) {
        Plancia plancia = g.getPlancia();
        Casella[][] griglia = plancia.getGriglia();

        int x = colonna;
        int y = (direzione == Direzione.NORD) ? 0 :
                (direzione == Direzione.SUD) ? 4 : 2;

        if (x < 0 || x >= 7 || y < 0 || y >= 5) {
            System.out.println(" Colpo fuori dalla plancia [" + x + "," + y + "]");
            return;
        }

        Casella bersaglio = griglia[y][x];
        if (bersaglio.isCeSuUnPezzo() != Spazio.Occupato) {
            System.out.println("Nessun componente colpito in [" + (y + 5) + "," + (x + 4) + "].");
            return;
        }

        Componente comp = bersaglio.getComponente();
        if (comp == null) {
            System.out.println("Casella vuota in [" + (y + 5) + "," + (x + 4) + "]. Nessun danno.");
            return;
        }

        // Colpo grande
        if (grandezza == 2) {
            if (comp instanceof Cannone cannone && cannone.getDirezione() == direzione) {
                System.out.println("Il cannone ha distrutto il meteorite grande!");
                return;
            }
            plancia.rimuoviComponente(comp);
            System.out.println("💥 Cannonata grande ha distrutto " + comp.getClass().getSimpleName() +
                    " in [" + (y + 5) + "," + (x + 4) + "]");
        }

        // Colpo piccolo
        if (grandezza == 1) {
            if (comp instanceof Scudo scudo && scudo.protegge(direzione, g)) {
                System.out.println("Scudo ha bloccato il meteorite piccolo!");
                return;
            }
            plancia.rimuoviComponente(comp);
            System.out.println(" Cannonata piccola ha distrutto " + comp.getClass().getSimpleName() +
                    " in [" + (y + 5) + "," + (x + 4) + "]");
        }
    }
}

