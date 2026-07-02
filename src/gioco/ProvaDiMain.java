
package gioco;

import java.util.*;

import carte.Carta;
import carte.Effetto;
import carte.Mazzo;
import componenti.Componente;
import componenti.ScatolaComponenti;
import nave.PlanciaVolo;

/**
 * Classe principale per l'avvio del gioco.
 * <p>
 * Contiene la logica completa per:
 * <ul>
 *   <li>Fase di piazzamento dei componenti</li>
 *   <li>Gestione dei turni dei giocatori</li>
 *   <li>Stampa della plancia e delle legende</li>
 *   <li>Fase delle carte avventura</li>
 *   <li>Calcolo e stampa della classifica finale</li>
 * </ul>
 * È la simulazione interattiva del gioco, con input da terminale per le decisioni del giocatore.
 */

public class ProvaDiMain {
    public static void main(String[] args) {
        Gioco nv = new Gioco(1);
        Scanner scanner = new Scanner(System.in);
        nv.inserimentoGiocatori();

        List<Giocatore> listaGiocatori = nv.getGiocatori();
        PlanciaVolo planciaVolo = nv.getPl();
        ScatolaComponenti scatola = new ScatolaComponenti();
        List<Giocatore> ordineDiFine = new ArrayList<>();
        List<Giocatore> ancoraInGioco = new ArrayList<>(listaGiocatori);

        while (!ancoraInGioco.isEmpty()) {
            //se la scatola é vuota e non ci sono componenti scartati termina la fase di costruzione
            if (scatola.isEmpty() && nv.getComponentiScartati().isEmpty()) {
                System.out.println("\nNon ci sono più componenti disponibili nella scatola né tra quelli scartati");
                System.out.println("Fase di costruzione terminata, inizia la fase delle carte avventura");
                break;
            }

            Iterator<Giocatore> it = ancoraInGioco.iterator();

            while (it.hasNext()) {
                Giocatore g = it.next();
                System.out.println("\n===== Turno di " + g.getNome() + " (Colore: " + g.getColore() + ") =====");

                boolean haPiazzato = false;
                boolean turnoTerminato = false;

                while (!haPiazzato) {
                    System.out.println("\n Plancia corrente + Plancia di volo + Legenda:");
                    g.aggiornaUmaniTotali();
                    stampaPlanciaConLegenda(
                            g.getPlanciaCostruzioneComeArray(),
                            planciaVolo.getStampaPlanciaVolo(),
                            Giocatore.getLegendaComponenti()
                    );

                    Componente compEstratto = scatola.estraiUnComponente();
                    if (compEstratto == null && nv.getComponentiScartati().isEmpty()) {
                        System.out.println("Non ci sono più componenti disponibili.");
                        break;
                    }

                    
                    boolean attivoComponenteCorrente = true;

                    while (attivoComponenteCorrente) {
                        if (compEstratto == null) break;

                        System.out.println("Hai estratto: " + compEstratto.getClass().getSimpleName());
                        ScatolaComponenti.stampaComponenteSingolo(compEstratto);

                        System.out.println("Scrivi un'opzione:");
                        System.out.println(" -> 'ruota' per ruotare il componente");
                        System.out.println(" -> 'fine' per piazzarlo sulla plancia");
                        System.out.println(" -> 'scarta' per scartarlo");
                        System.out.println(" -> 'scartati' per pescare tra quelli scartati");
                        System.out.println(" -> 'finecompletamento' per terminare la costruzione della tua plancia");
                        System.out.print("> ");
                        String scelta = scanner.nextLine().trim().toLowerCase();

                        switch (scelta) {
                            case "ruota":
                                compEstratto.ruotaConnettori();
                                break;
                            case "fine":
                                if (g.piazzaComponente(compEstratto)) {
                                    haPiazzato = true;
                                    attivoComponenteCorrente = false;
                                }
                                break;
                            case "scarta":
                                nv.aggiungiCompScartato(compEstratto, g);
                                compEstratto = scatola.estraiUnComponente();
                                break;
                            case "scartati":
                                if (nv.getComponentiScartati().isEmpty()) {
                                    System.out.println("Nessun componente scartato disponibile.");
                                    break;
                                }
                                List<Componente> disponibili = new ArrayList<>(nv.getComponentiScartati().keySet());
                                for (int i = 0; i < disponibili.size(); i++) {
                                    System.out.println("[" + i + "] " + disponibili.get(i).getClass().getSimpleName());
                                }
                                System.out.print("Scegli un componente (indice) o -1 per annullare: ");
                                try {
                                    int index = Integer.parseInt(scanner.nextLine());
                                    if (index >= 0 && index < disponibili.size()) {
                                        Componente selezionato = disponibili.get(index);
                                        if (nv.puoRipescare(selezionato, g)) {
                                            ScatolaComponenti.stampaComponenteSingolo(selezionato);
                                            if (g.getPlancia().piazzaComponente(selezionato)) {
                                                nv.getComponentiScartati().remove(selezionato);
                                                haPiazzato = true;
                                                attivoComponenteCorrente = false;
                                            } else {
                                                System.out.println("Non è stato possibile piazzare il componente.");
                                            }
                                        } else {
                                            System.out.println("Non puoi ripescare un componente che hai scartato tu.");
                                        }
                                    } else if (index != -1) {
                                        System.out.println("Indice fuori intervallo.");
                                    }
                                } catch (NumberFormatException e) {
                                    System.out.println("Input non valido. Inserisci un numero.");
                                }
                                break;
                            case "finecompletamento":
                                System.out.print("Sei sicuro di voler terminare la costruzione? (si/no): ");
                                String conferma = scanner.nextLine().trim().toLowerCase();
                                if (conferma.equals("si")) {
                                    System.out.println("Hai deciso di terminare la costruzione della tua plancia.");
                                    int ordine = ordineDiFine.size();
                                    ordineDiFine.add(g);
                                    planciaVolo.attivaPlancia();
                                    planciaVolo.aggiungiGiocatoreInOrdine(g.getNome(), ordine);
                                    g.setPlanciaVolo(planciaVolo);

                                    int[] giorniPerOrdine = {5, 3, 2, 1};
                                    int giorni = (ordine < giorniPerOrdine.length) ? giorniPerOrdine[ordine] : 1;
                                    g.setGiorniDiVolo(giorni);
                                    g.setPosizioneSullaPlancia(giorni);
                                    planciaVolo.muoviGiocatore(g.getNome(), 0);

                                    it.remove();
                                    turnoTerminato = true;
                                    haPiazzato = true;
                                    attivoComponenteCorrente = false;
                                }
                                break;
                            default:
                                System.out.println("Comando non valido. Riprova.");
                        }
                    }

                    if (haPiazzato) {
                        g.aggiornaUmaniTotali();
                        stampaPlanciaConLegenda(
                                g.getPlanciaCostruzioneComeArray(),
                                planciaVolo.getStampaPlanciaVolo(),
                                Giocatore.getLegendaComponenti()
                        );
                    }
                }

                if (!turnoTerminato) {
                    System.out.println("Hai finito di piazzare TUTTI i tuoi pezzi? (scrivi 'si' per finire il turno)");
                    String risposta = scanner.nextLine().trim().toLowerCase();
                    if (risposta.equals("si")) {
                        System.out.println(g.getNome() + " ha concluso il proprio turno.");
                        int ordine = ordineDiFine.size();
                        ordineDiFine.add(g);
                        planciaVolo.attivaPlancia();
                        planciaVolo.aggiungiGiocatoreInOrdine(g.getNome(), ordine);
                        g.setPlanciaVolo(planciaVolo);

                        int[] giorniPerOrdine = {5, 3, 2, 1};
                        int giorni = (ordine < giorniPerOrdine.length) ? giorniPerOrdine[ordine] : 1;
                        g.setGiorniDiVolo(giorni);
                        g.setPosizioneSullaPlancia(giorni);
                        planciaVolo.muoviGiocatore(g.getNome(), 0);

                        it.remove();
                    }
                }
            }
        }

        // Stampa ordine di fine costruzione
        System.out.println("\n===== Ordine di fine piazzamento =====");
        int pos = 1;
        for (Giocatore g : ordineDiFine) {
            System.out.println(pos + ". " + g.getNome() + " (Colore: " + g.getColore() + ")");
            pos++;
        }

        System.out.println("\n Plancia di volo finale:");
        for (String riga : planciaVolo.getStampaPlanciaVolo()) {
            System.out.println(riga);
        }

        System.out.println("\n Riassunto risorse dei giocatori:");
        for (Giocatore g : listaGiocatori) {
            g.getEnergieTotPiazzate();
            g.aggiornaUmaniTotali();
            System.out.println(g.toString());
        }

        // ================================
        // ===== FASE 2: AVVENTURE ========
        // ================================
        Mazzo mazzo = new Mazzo();
        System.out.println("\n Inizia la fase delle carte avventura!");

        Carta cartaCorrente;
        while ((cartaCorrente = mazzo.estraiCarta()) != null) {
            System.out.print("\nPremi INVIO per estrarre la prossima carta...");
            try {
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("(Input non disponibile, continuo comunque...)");
            }

            System.out.println("\n Carta estratta: " + cartaCorrente.getNome());
            cartaCorrente.effetto(nv);
            nv.aggiornaPlanciaVoloDaGiorni();

            for (Giocatore g : nv.getGiocatori()) {
                stampaSituazioneGiocatore(g, nv.getPl());
            }
        }

        System.out.println("\nFine avventure. Viaggio completato!");
        System.out.println("\n===== CLASSIFICA FINALE =====");

        List<Giocatore> classificaFinale = new ArrayList<>(nv.getGiocatori());

        classificaFinale.sort(new Comparator<Giocatore>() {
            public int compare(Giocatore g1, Giocatore g2) {
                int giri1 = planciaVolo.getGiro(g1.getNome());
                int giri2 = planciaVolo.getGiro(g2.getNome());
                int pos1 = planciaVolo.getPosizione(g1.getNome());
                int pos2 = planciaVolo.getPosizione(g2.getNome());

                if (giri1 != giri2) {
                    return Integer.compare(giri2, giri1); 
                }
                return Integer.compare(pos2, pos1); 
            }
        });

        int posizione = 1;
        for (Giocatore g : classificaFinale) {
            int posPlancia = planciaVolo.getPosizione(g.getNome());
            int giri = planciaVolo.getGiro(g.getNome());
            int giorniVolo = g.getGiorniDiVolo();

            System.out.printf("%d. %s (posizione: %d, giri: %d, giorni di volo: %d)\n",
                posizione, g.getNome(), posPlancia, giri, giorniVolo);
            posizione++;
        }

        // Vincitore
        Giocatore vincitore = classificaFinale.get(0);
        System.out.println("\nComplimenti " + vincitore.getNome().toUpperCase() + "!");
        System.out.println("Hai vinto la partita posizionandoti più avanti di tutti sulla plancia di volo!");
        System.out.println("Bravo comandante");
    }
    /**
     * Stampa le informazioni attuali di un giocatore:
     * <ul>
     *     <li>Statistiche</li>
     *     <li>Plancia di volo</li>
     *     <li>Plancia di costruzione</li>
     * </ul>
     *
     * @param g il giocatore
     * @param planciaVolo la plancia di volo
     */
    private static void stampaSituazioneGiocatore(Giocatore g, PlanciaVolo planciaVolo) {
        System.out.println("\nSituazione attuale di " + g.getNome() + ":");

        String[] infoGiocatore = g.toString().split("\n");
        String[] planciaVoloGrafica = planciaVolo.getStampaPlanciaVolo();
        String[] planciaCostruzione = g.getPlanciaCostruzioneComeArray();

        int max = infoGiocatore.length;
        if (planciaVoloGrafica.length > max) {
            max = planciaVoloGrafica.length;
        }
        if (planciaCostruzione.length > max) {
            max = planciaCostruzione.length;
        }

        for (int i = 0; i < max; i++) {
            String sinistra = "";
            String centro = "";
            String destra = "";

            if (i < infoGiocatore.length) {
                sinistra = infoGiocatore[i];
            }
            if (i < planciaVoloGrafica.length) {
                centro = planciaVoloGrafica[i];
            }
            if (i < planciaCostruzione.length) {
                destra = planciaCostruzione[i];
            }

            System.out.printf("%-50s     %-60s     %s%n", sinistra, centro, destra);
        }
    }

    /**
     * Stampa affiancata:
     * <ul>
     *     <li>Plancia di costruzione</li>
     *     <li>Plancia di volo</li>
     *     <li>Legenda componenti</li>
     * </ul>
     *
     * @param planciaCostruzione array della plancia del giocatore
     * @param planciaVolo array della plancia di volo
     * @param legenda array della legenda
     */
    private static void stampaPlanciaConLegenda(String[] planciaCostruzione, String[] planciaVolo, String[] legenda) {
        int max = planciaCostruzione.length;
        if (planciaVolo.length > max) {
            max = planciaVolo.length;
        }
        if (legenda.length > max) {
            max = legenda.length;
        }

        for (int i = 0; i < max; i++) {
            String sinistra = "                                                                                "; // 80 spazi
            String centro = "                                                            "; // 60 spazi
            String destra = "";

            if (i < planciaCostruzione.length) {
                sinistra = planciaCostruzione[i];
            }
            if (i < planciaVolo.length) {
                centro = planciaVolo[i];
            }
            if (i < legenda.length) {
                destra = legenda[i];
            }

            System.out.println(sinistra + "     " + centro + "     " + destra);
        }
    }
}

