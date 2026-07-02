package carte;

import gioco.Giocatore;
import gioco.Gioco;
import risorse.Merci;
import risorse.Risorsa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Rappresenta la carta Avventura "Contrabbandieri".
 * <p>
 * Quando viene attivata, i giocatori affrontano i contrabbandieri.
 * Se la potenza di fuoco del giocatore è almeno pari a {@value #POTENZA_MINIMA},
 * può commerciare merci e guadagnare giorni di volo.
 * Altrimenti, perde alcune merci.
 * </p>
 * 
 * @author 
 */
public class Contrabbandieri extends Carta {

    /**
     * Potenza minima richiesta per trattare con i contrabbandieri.
     */
    private static final float POTENZA_MINIMA = 4.5f;

    /**
     * Giorni di volo guadagnati se si tratta con i contrabbandieri.
     */
    private static final int GIORNI_GUADAGNATI = 1;

    /**
     * Numero di merci da scartare se la potenza di fuoco è insufficiente.
     */
    private static final int MERCI_DA_SCARTARE = 2;

    /**
     * Costruisce una carta Contrabbandieri con nome e risorse totali.
     * 
     * @param nome       il nome della carta
     * @param risorseTot la lista totale delle risorse associate alla carta
     */
    public Contrabbandieri(String nome, List<Risorsa> risorseTot) {
        super(nome, risorseTot);
    }

    /**
     * Esegue l'effetto della carta Contrabbandieri.
     * <p>
     * Ogni giocatore affronta i contrabbandieri.
     * Se la potenza di fuoco è sufficiente, può commerciare merci dalla carta
     * e guadagnare giorni di volo.
     * Altrimenti, perde un certo numero di merci.
     * </p>
     * 
     * @param gioco l'istanza corrente del gioco
     */
    @Override
    public void effetto(Gioco gioco) {
        System.out.println("\nIncontro con i CONTRABBANDIERI!");
        List<Giocatore> giocatori = gioco.getGiocatorixOrdineDiRotta(gioco.getPl());
        Scanner scanner = gioco.getScanner();

        for (Giocatore g : giocatori) {
            System.out.println("\n" + g.getNome() + " affronta i contrabbandieri.");
            float potenzaFuoco = g.getPotenzaDiFuocoToT();
            System.out.println("Potenza di fuoco: " + potenzaFuoco);

            if (potenzaFuoco >= POTENZA_MINIMA) {
                List<Merci> disponibili = getMerciTot();
                if (disponibili.isEmpty()) {
                    System.out.println("Nessuna merce disponibile da trattare.");
                    continue;
                }

                System.out.println("Merci disponibili per lo scambio:");
                for (Merci m : disponibili) {
                    System.out.println("- " + m);
                }

                System.out.println("Digita le merci che vuoi ottenere (es. rosso verde):");
                String linea = scanner.nextLine().trim().toLowerCase();
                String[] coloriRichiesti = linea.split("\\s+");

                List<Merci> daCaricare = new ArrayList<>();
                for (String colore : coloriRichiesti) {
                    boolean trovata = false;
                    for (int i = 0; i < disponibili.size(); i++) {
                        Merci m = disponibili.get(i);
                        if (m.getColore().name().equalsIgnoreCase(colore)) {
                            List<Merci> testLista = new ArrayList<>();
                            testLista.add(m);
                            if (g.puoAccettareMerci(testLista)) {
                                daCaricare.add(m);
                                trovata = true;
                                break;
                            } else {
                                System.out.println("Spazio insufficiente per: " + colore);
                                trovata = true;
                                break;
                            }
                        }
                    }
                    if (!trovata) {
                        System.out.println("Merce non disponibile: " + colore);
                    }
                }

                for (int i = 0; i < daCaricare.size(); i++) {
                    Merci m = daCaricare.get(i);
                    g.caricaMerceSuStoccaggioCompatibile(m);
                    getMerciTot().remove(m);
                }

                g.setGiorniDiVolo(g.getGiorniDiVolo() + GIORNI_GUADAGNATI);
                gioco.aggiornaPlanciaVoloDaGiorni();
                System.out.println("Merci ottenute. Hai guadagnato " + GIORNI_GUADAGNATI + " giorno di volo!");

            } else {
                List<Merci> tutte = g.getMerciTotGiocatore();
                if (tutte.isEmpty()) {
                    System.out.println("Nessuna merce da perdere.");
                    continue;
                }

                int daScartare = Math.min(MERCI_DA_SCARTARE, tutte.size());
                for (int i = 0; i < daScartare; i++) {
                    Merci rimossa = tutte.get(i);
                    g.rimuoviMerce(rimossa);
                    System.out.println("Merce persa: " + rimossa);
                }
            }
        }
    }


    /**
     * Restituisce una descrizione testuale della carta Contrabbandieri.
     * 
     * @return descrizione della carta e delle sue regole
     */
    @Override
    public String toString() {
        return "Carta Avventura: Contrabbandieri\n" +
                "→ Se potenza di fuoco ≥ " + POTENZA_MINIMA + ", puoi commerciare merci (guadagni 1 giorno di volo).\n" +
                "→ Altrimenti, perdi fino a " + MERCI_DA_SCARTARE + " merci.\n";
    }
}




