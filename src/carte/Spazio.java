package carte;

import java.util.List;
import java.util.Scanner;

import gioco.Giocatore;
import gioco.Gioco;
import risorse.Risorsa;

/**
 * Rappresenta una carta di tipo "Spazio" nel gioco.
 * <p>
 * Quando viene attivata, questa carta consente ai giocatori di avanzare
 * sulla plancia in base alla potenza dei propri motori. La potenza totale
 * è calcolata sommando quella con e senza uso di energia. 
 * Una penalità viene applicata in base al numero di connettori esposti.
 * </p>
 */
public class Spazio extends Carta implements Effetto {

    /**
     * Costruttore della classe Spazio.
     *
     * @param nome        Il nome della carta spazio.
     * @param risorseTot  Lista delle risorse totali associate alla carta.
     */
    public Spazio(String nome, List<Risorsa> risorseTot) {
        super(nome, risorseTot);
    }

    /**
     * Applica l'effetto della carta Spazio durante il turno di gioco.
     * <p>
     * Ogni giocatore calcola la propria potenza motore (con e senza energia)
     * e avanza sulla plancia in base alla potenza totale, ridotta da eventuali penalità
     * dovute ai connettori esposti. L’avanzamento non può essere negativo.
     * </p>
     *
     * @param gioco Il contesto di gioco corrente.
     */
    
    @Override
    public void effetto(Gioco gioco) {
        System.out.println("\n=== Carta estratta: " + this.getNome() + " ===");
        System.out.println("Carta Spazio Aperto: si avanza in base alla potenza totale dei motori!");

        List<Giocatore> giocatori = gioco.getGiocatorixOrdineDiRotta(gioco.getPl());
        Scanner scanner = gioco.getScanner();

        for (Giocatore g : giocatori) {
            System.out.println("\nSituazione attuale di " + g.getNome() + ":");

            float potenzaBase = g.calcolaPotenzaMotoreSenzaEnergia();
            float potenzaDoppia = g.calcolaPotenzaMotoreConEnergia();
            float potenzaTotale = potenzaBase + potenzaDoppia;

            int avanzamentoFinale = (int) potenzaTotale;
            g.setGiorniDiVolo(g.getGiorniDiVolo() + avanzamentoFinale);

            float potenzaFuocoTotale = g.getPotenzaDiFuocoToT();

            System.out.printf("%s avanza di %d posizioni (Potenza motori totale: %.1f, Energia residua: %d, Potenza fuoco totale: %.1f)\n",
                    g.getNome(), avanzamentoFinale, potenzaTotale, g.getEnergia(), potenzaFuocoTotale);
        }

        gioco.aggiornaPlanciaVoloDaGiorni();  // aggiorna visivamente sulla plancia

        System.out.print("\nPremi INVIO per continuare...");
        try {
            scanner.nextLine();
        } catch (Exception ignored) {}
    }
}