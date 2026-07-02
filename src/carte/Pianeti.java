package carte;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import componenti.Colore;
import gioco.Giocatore;
import gioco.Gioco;
import risorse.Merci;
import risorse.Risorsa;

/**
 * Rappresenta una carta che contiene più pianeti con merci da esplorare.
 * Ogni pianeta ha merci disponibili e un numero di giorni di volo necessari per raggiungerlo.
 * Il giocatore può decidere se atterrare su uno o più pianeti per raccogliere merci.
 */
public class Pianeti extends Carta {

    private List<Pianeta> pianeti;

    /**
     * Costruisce una carta Pianeti con il nome, risorse totali, liste di merci per ogni pianeta
     * e i giorni di volo necessari per raggiungerlo.
     * 
     * @param nome nome della carta
     * @param risorseTot lista delle risorse totali della carta
     * @param listeMerci liste di merci per ogni pianeta
     * @param giorniPersi giorni di volo persi per ogni pianeta
     */
    public Pianeti(String nome, List<Risorsa> risorseTot, List<List<Merci>> listeMerci, int giorniPersi) {
        super(nome, risorseTot);
        this.pianeti = new ArrayList<>();
        for (List<Merci> merci : listeMerci) {
            pianeti.add(new Pianeta(merci, giorniPersi));
        }
    }

    /**
     * Metodo che esegue l'effetto della carta: stampa i pianeti e gestisce
     * l'atterraggio dei giocatori sui pianeti con merci disponibili.
     * 
     * @param gioco istanza del gioco corrente
     */
    @Override
    public void effetto(Gioco gioco) {
        System.out.println(this.toString());
        Scanner sc = gioco.getScanner();
        for (Giocatore g : gioco.getGiocatorixOrdineDiRotta(gioco.getPl())) {
            gestisciAtterraggio(g, sc);
        }
    }

    /**
     * Gestisce l'interazione con un singolo giocatore per l'atterraggio sui pianeti,
     * la scelta delle merci da raccogliere e l'aggiornamento dello stato del gioco.
     * 
     * @param g giocatore corrente
     * @param sc scanner per input da console
     */
    private void gestisciAtterraggio(Giocatore g, Scanner sc) {
        while (true) {
            List<Integer> pianetiDisponibili = new ArrayList<>();
            for (int i = 0; i < pianeti.size(); i++) {
                if (!pianeti.get(i).getListaMerci().isEmpty()) {
                    pianetiDisponibili.add(i);
                }
            }

            if (pianetiDisponibili.isEmpty()) {
                System.out.println("Nessun pianeta con merci disponibili.");
                return;
            }

            System.out.println("\nPianeti con merci ancora disponibili:");
            for (int i : pianetiDisponibili) {
                stampaPianetaGrafico(pianeti.get(i), i);
            }

            System.out.println("Legenda colori: G = GIALLO | R = ROSSO | V = VERDE | B = BLU");
            System.out.print(" " + g.getNome() + ", vuoi atterrare su un pianeta per prendere merci? (si/no): ");
            String risposta = sc.nextLine().trim().toLowerCase();
            if (!risposta.equals("si")) {
                System.out.println(" " + g.getNome() + " ha deciso di non atterrare.");
                return;
            }

            int scelta = -1;
            while (true) {
                System.out.print("Scegli il numero del pianeta su cui vuoi atterrare: ");
                try {
                    scelta = Integer.parseInt(sc.nextLine().trim());
                    if (pianetiDisponibili.contains(scelta)) break;
                    System.out.println("Scelta non valida.");
                } catch (Exception e) {
                    System.out.println("Errore input: " + e.getMessage());
                }
            }

            Pianeta selezionato = pianeti.get(scelta);
            System.out.println("Hai scelto il seguente pianeta:");
            stampaPianetaGrafico(selezionato, scelta);

            List<Merci> merciDisponibili = selezionato.getListaMerci();
            if (merciDisponibili.isEmpty()) {
                System.out.println("Questo pianeta non ha più merci.");
                continue;
            }

            System.out.println("Merci disponibili: ");
            for (Merci m : merciDisponibili) {
                System.out.println("- " + m.getColore() + " (valore: " + m.getValore() + ")");
            }

            System.out.print("Digita le merci che vuoi prendere (es. rosso giallo blu): ");
            String linea = sc.nextLine().toLowerCase();
            String[] parole = linea.split("\\s+");

            List<Colore> coloriRichiesti = new ArrayList<>();
            for (String parola : parole) {
                for (Colore colore : Colore.values()) {
                    if (parola.contains(colore.name().toLowerCase())) {
                        coloriRichiesti.add(colore);
                        break;
                    }
                }
            }

            List<Merci> daCaricare = new ArrayList<>();
            for (Colore c : coloriRichiesti) {
                boolean trovata = false;
                for (Merci m : merciDisponibili) {
                    if (m.getColore() == c && !daCaricare.contains(m)) {
                        if (g.puoAccettareMerci(List.of(m))) {
                            daCaricare.add(m);
                            trovata = true;
                            break;
                        } else {
                            System.out.println("Nessuno stoccaggio compatibile per " + c);
                            trovata = true;
                            break;
                        }
                    }
                }
                if (!trovata) {
                    System.out.println("Merce " + c + " non trovata sul pianeta.");
                }
            }

            for (Merci m : daCaricare) {
                g.caricaMerceSuStoccaggioCompatibile(m);
                selezionato.rimuoviMerce(m);
            }

            g.perdiGiorniDiVolo(selezionato.getGiorniDiVolo());
            System.out.println("Merci caricate. Giorni di volo persi: " + selezionato.getGiorniDiVolo());

            if (merciDisponibili.isEmpty()) {
                selezionato.occupa();
            }

            System.out.print("Vuoi atterrare su un altro pianeta? (si/no): ");
            String ancora = sc.nextLine().trim().toLowerCase();
            if (!ancora.equals("si")) return;
        }
    }

    /**
     * Stampa una rappresentazione grafica semplificata del pianeta,
     * indicando le merci disponibili, i giorni di volo e lo stato di occupazione.
     * 
     * @param p il pianeta da stampare
     * @param indice l'indice identificativo del pianeta nella lista
     */
    private static void stampaPianetaGrafico(Pianeta p, int indice) {
        System.out.println("╔════════════ Pianeta [" + indice + "] ════════════╗");
        System.out.print("║ Merci: ");
        for (Merci m : p.getListaMerci()) {
            String iniziale = m.getColore().toString().substring(0, 1);
            System.out.print("[ " + iniziale + " ] ");
        }
        System.out.println("║");
        System.out.println("║ Giorni di volo persi: " + p.getGiorniDiVolo());
        System.out.println("║ Stato: " + (p.isOccupato() ? "Occupato" : "Disponibile"));
        System.out.println("╚════════════════════════════════════════╝");
    }

}
