package carte;

import gioco.Giocatore;
import gioco.Gioco;
import risorse.Merci;
import risorse.Risorsa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import componenti.Colore;

/**
 * Rappresenta la carta Stazione nel gioco.
 * <p>
 * La Stazione richiede un equipaggio minimo per attraccare e permette ai giocatori di prelevare
 * fino a due merci disponibili. L'attracco comporta una perdita di giorni di volo.
 * </p>
 * 
 * @author 
 */
public class Stazione extends Carta {

    /**
     * Numero minimo di umani richiesti per attraccare alla stazione.
     */
    private final int equipaggioRichiesto;

    /**
     * Giorni di volo persi al termine dell'attracco.
     */
    private final int giorniDiVoloPersi = 2;

    /**
     * Costruisce una nuova carta Stazione.
     * 
     * @param nome             il nome della carta
     * @param risorseTot       la lista totale delle risorse associate alla carta
     * @param equipaggioRichiesto numero minimo di umani richiesti per attraccare
     */
    public Stazione(String nome, List<Risorsa> risorseTot, int equipaggioRichiesto) {
        super(nome, risorseTot);
        this.equipaggioRichiesto = equipaggioRichiesto;
    }

    /**
     * Metodo che esegue l'effetto della carta Stazione.
     * <p>
     * I giocatori in ordine di rotta possono scegliere se attraccare alla stazione e prelevare merci.
     * L'attracco richiede un minimo di umani e fa perdere giorni di volo.
     * Viene consentito il prelievo massimo di 2 merci per giocatore.
     * </p>
     * 
     * @param gioco l'istanza del gioco corrente
     */
    @Override
    public void effetto(Gioco gioco) {
        List<Giocatore> giocatori = gioco.getGiocatorixOrdineDiRotta(gioco.getPl());
        if (giocatori == null || giocatori.isEmpty()) {
            System.out.println("Nessun giocatore disponibile.");
            return;
        }

        this.merciTotCarta(); // inizializza la lista di merci
        List<Merci> merciDisponibili = new ArrayList<>(getMerciTot());

        if (merciDisponibili.isEmpty()) {
            System.out.println("La stazione non contiene merci da offrire.");
            return;
        }

        System.out.println("\nStazione: " + getNome() +
                "\nRichiede almeno " + equipaggioRichiesto + " umani per attraccare." +
                "\nMassimo 2 merci possono essere prelevate.");

        Scanner scanner = gioco.getScanner();

        for (Giocatore g : giocatori) {
            System.out.println(g.getNome() + ", hai " + g.getUmani() + " umani.");

            if (g.getUmani() < equipaggioRichiesto) {
                System.out.println("❌ Non hai abbastanza umani per attraccare.");
                continue;
            }

            String risposta = "";
            System.out.print("Vuoi attraccare alla stazione? (si/no): ");
            while (true) {
                risposta = scanner.nextLine().trim().toLowerCase();
                if (risposta.equals("si") || risposta.equals("no")) {
                    break;
                }
                System.out.print("❗ Rispondi con 'si' o 'no': ");
            }

            if (!risposta.equals("si")) {
                System.out.println(g.getNome() + " ha deciso di non attraccare.");
                continue;
            }

            System.out.println("Merci disponibili:");
            for (Merci m : merciDisponibili) {
                System.out.println("- " + m.getColore() + " (valore: " + m.getValore() + ")");
            }

            System.out.print("Digita le merci che vuoi prendere (es. rosso giallo): ");
            String linea = scanner.nextLine().trim().toLowerCase();
            String[] coloriRichiesti = linea.split("\\s+");

            if (coloriRichiesti.length == 0 || coloriRichiesti.length > 2) {
                System.out.println("❌ Puoi prendere solo 1 o 2 merci.");
                continue;
            }

            List<Merci> daCaricare = new ArrayList<>();
            for (String colore : coloriRichiesti) {
                Colore c;
                try {
                    c = Colore.valueOf(colore.toUpperCase());
                } catch (IllegalArgumentException e) {
                    System.out.println("❌ '" + colore + "' non è un colore valido.");
                    continue;
                }

                boolean trovata = false;
                for (Merci m : merciDisponibili) {
                    if (m.getColore() == c && !daCaricare.contains(m)) {
                        daCaricare.add(m);
                        trovata = true;
                        break;
                    }
                }
                if (!trovata) {
                    System.out.println("❌ La merce " + colore.toUpperCase() + " non è disponibile.");
                }
            }

            for (Merci m : daCaricare) {
                if (g.puoAccettareMerci(List.of(m))) {
                    g.caricaMerceSuStoccaggioCompatibile(m);
                    merciDisponibili.remove(m);
                } else {
                    System.out.println("❌ Nessuno stoccaggio compatibile per " + m.getColore());
                }
            }

            g.perdiGiorniDiVolo(giorniDiVoloPersi);
            System.out.println("Merci caricate. Hai perso " + giorniDiVoloPersi + " giorni di volo.");
            return; // Solo il primo che attracca può farlo
        }

        System.out.println("Nessun giocatore ha attraccato.");
    }

    /**
     * Restituisce una rappresentazione testuale della carta Stazione,
     * comprensiva di nome, equipaggio richiesto, penalità e merci disponibili.
     *
     * @return descrizione testuale della carta Stazione
     */
    @Override
    public String toString() {
        this.merciTotCarta();
        StringBuilder sb = new StringBuilder();
        sb.append("Carta Stazione: ").append(getNome()).append("\n");
        sb.append("Richiede almeno ").append(equipaggioRichiesto).append(" umani per attraccare.\n");
        sb.append("Penalità: ").append(giorniDiVoloPersi).append(" giorni di volo.\n");
        sb.append("Merci disponibili: ");
        if (getMerciTot().isEmpty()) {
            sb.append("nessuna.");
        } else {
            for (Merci m : getMerciTot()) {
                sb.append(m.getColore()).append(" (valore ").append(m.getValore()).append("), ");
            }
            sb.setLength(sb.length() - 2);
        }
        return sb.toString();
    }
}
