/**
 * Rappresenta una carta evento che simula un incontro con i pirati.
 * <p>
 * Ogni giocatore affronta i pirati in ordine di rotta. Se un giocatore ha una potenza
 * di fuoco totale maggiore o uguale a {@code POTENZA_MINIMA}, respinge l'attacco e ottiene una
 * ricompensa in crediti, ma perde giorni di volo. Solo il primo che riesce a respingerli
 * ottiene il premio. Gli altri (o tutti se nessuno riesce) subiscono 3 cannonate casuali.
 * </p>
 */
package carte;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

import componenti.Direzione;
import gioco.Giocatore;
import gioco.Gioco;
import nave.Casella;
import nave.Plancia;
import nave.Spazio;
import risorse.Risorsa;

public class Pirati extends Carta {

    /** Potenza minima richiesta per respingere i pirati. */
    private final float POTENZA_MINIMA = 5;

    /** Crediti ottenuti in caso di successo. */
    private final int RICOMPENSA = 4;

    /** Giorni di volo persi in caso di successo. */
    private final int GIORNI_PERSI = 1;

    /**
     * Costruttore della carta Pirati.
     *
     * @param nome        il nome della carta
     * @param risorseTot  lista delle risorse associate alla carta
     */
    public Pirati(String nome, List<Risorsa> risorseTot) {
        super(nome, risorseTot);
    }

    /**
     * Applica l'effetto della carta Pirati: ogni giocatore affronta i pirati.
     * <p>
     * Se un giocatore ha una potenza di fuoco totale sufficiente, ottiene una ricompensa
     * e perde giorni di volo. In caso contrario, subisce tre cannonate casuali sulla sua plancia.
     * Solo il primo giocatore che riesce ad avere successo ottiene la ricompensa.
     * </p>
     *
     * @param gioco il contesto di gioco su cui applicare l'effetto
     */
    @Override
    public void effetto(Gioco gioco) {
        System.out.println("\n Incontro con i PIRATI!");

        List<Giocatore> ordine = gioco.getGiocatorixOrdineDiRotta(gioco.getPl());
        Scanner scanner = gioco.getScanner();
        Random rand = new Random();

        for (Giocatore g : ordine) {
            System.out.println("\nNave di " + g.getNome() + " affronta i pirati.");
            float potenzaBase = g.getPotenzaDiFuocoToT();
            System.out.println("Potenza base: " + potenzaBase + ", Energia disponibile: " + g.getEnergia());

            if (potenzaBase >= POTENZA_MINIMA) {
                g.setCrediti(g.getCrediti() + RICOMPENSA);
                g.perdiGiorniDiVolo(GIORNI_PERSI);
                System.out.println(g.getNome() + " ha respinto i pirati!");
                System.out.println("Ha guadagnato " + RICOMPENSA + " crediti e perso " + GIORNI_PERSI + " giorno di volo.");
                gioco.aggiornaPlanciaVoloDaGiorni();
                return;
            } else {
                System.out.println("❌ Potenza insufficiente. I pirati colpiscono la nave!");
                for (int i = 0; i < 3; i++) {
                    int x = rand.nextInt(7);
                    Direzione dir = Direzione.NORD;
                    int grandezza = 1 + rand.nextInt(2);
                    System.out.println("Cannonata " + (i + 1) + ": direzione " + dir + ", colonna " + x + ", grandezza " + grandezza);
                    applicaColpo(g, x, grandezza, dir);
                }
            }
        }

        System.out.println("\n I pirati sono fuggiti dopo l'attacco.");
    }

    /**
     * Applica un colpo alla plancia del giocatore, colpendo una colonna specifica
     * con una determinata grandezza e direzione.
     * Se una casella contiene un componente, questo viene rimosso.
     *
     * @param g         il giocatore colpito
     * @param colonna   la colonna bersaglio (0–6)
     * @param grandezza la grandezza del colpo (1 o 2)
     * @param direzione la direzione da cui arriva il colpo (es. NORD)
     */
    private void applicaColpo(Giocatore g, int colonna, int grandezza, Direzione direzione) {
        Plancia plancia = g.getPlancia();
        Casella[][] griglia = plancia.getGriglia();
        int x = colonna;
        int y = (direzione == Direzione.NORD) ? 0 : (direzione == Direzione.SUD ? 4 : 2);

        if (x < 0 || x >= 7 || y < 0 || y >= 5) return;

        Casella bersaglio = griglia[y][x];
        if (bersaglio.isCeSuUnPezzo() != Spazio.Occupato) {
            System.out.println(" Nessun componente colpito.");
            return;
        }

        if (bersaglio.getComponente() != null) {
            plancia.rimuoviComponente(bersaglio.getComponente());
            System.out.println("Componente distrutto in [" + (y + 5) + "," + (x + 4) + "]");
        }
    }

    /**
     * Restituisce una rappresentazione testuale della carta Pirati.
     * Include dettagli sul funzionamento, condizioni di vittoria,
     * ricompense e penalità, oltre all’elenco delle risorse associate.
     *
     * @return descrizione della carta Pirati
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Carta Avventura: PIRATI\n");
        sb.append("Effetto: i giocatori affrontano un attacco pirata.\n");
        sb.append("Obiettivo: respingere i pirati con una potenza di fuoco ≥ ").append(POTENZA_MINIMA).append(".\n");
        sb.append("Meccanica:\n");
        sb.append(" - Se un giocatore ha potenza sufficiente, guadagna ").append(RICOMPENSA).append(" crediti\n");
        sb.append("   ma perde ").append(GIORNI_PERSI).append(" giorno di volo.\n");
        sb.append(" - Solo il primo giocatore che ci riesce ottiene il premio.\n");
        sb.append(" - Se nessuno ha sufficiente potenza, ogni giocatore subisce 3 cannonate a caso.\n");
        sb.append("Dati carta:\n");
        sb.append(" - Potenza minima richiesta: ").append(POTENZA_MINIMA).append("\n");
        sb.append(" - Ricompensa in crediti: ").append(RICOMPENSA).append("\n");
        sb.append(" - Giorni di volo persi in caso di vittoria: ").append(GIORNI_PERSI).append("\n");

        sb.append(" Risorse associate alla carta:\n");
        if (getRisorseTot().isEmpty()) {
            sb.append(" - Nessuna risorsa associata.\n");
        } else {
            for (Risorsa r : getRisorseTot()) {
                sb.append(" - ").append(r.toString()).append("\n");
            }
        }

        return sb.toString();
    }
}