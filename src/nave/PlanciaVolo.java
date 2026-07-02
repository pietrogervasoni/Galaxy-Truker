package nave;

import java.util.*;

/**
 * Rappresenta la plancia di volo del gioco, una struttura circolare composta da celle
 * numerate da 0 a 17. Gestisce il posizionamento dei giocatori, i loro spostamenti,
 * i giri effettuati e la stampa visuale della plancia.
 */
public class PlanciaVolo {
    private final int DIMENSIONE = 18;
    private Map<String, Integer> posizioneGiocatori; // nome → posizione
    private Map<String, Integer> giriGiocatori;      // nome → numero di giri
    private Map<Integer, List<String>> celle;
    private boolean attiva;

    /**
     * Costruttore della plancia. Inizializza tutte le strutture dati.
     */
    public PlanciaVolo() {
        posizioneGiocatori = new HashMap<>();
        giriGiocatori = new HashMap<>();
        celle = new HashMap<>();
        attiva = false;
    }

    /**
     * Attiva la plancia, permettendo la visualizzazione dei nomi nei metodi di stampa.
     */
    public void attivaPlancia() {
        this.attiva = true;
    }

    /**
     * Verifica se la plancia è attiva.
     * @return true se attiva, false altrimenti.
     */
    public boolean isAttiva() {
        return this.attiva;
    }

    /**
     * Aggiunge un giocatore alla plancia in una posizione iniziale basata sull'ordine.
     * Le posizioni iniziali sono: ordine 0→5, 1→3, 2→2, 3→1.
     * @param nome nome del giocatore.
     * @param ordine ordine di turno (0-based).
     */
    public void aggiungiGiocatoreInOrdine(String nome, int ordine) {
        int[] posizioni = {5, 3, 2, 1};
        if (ordine < posizioni.length) {
            int pos = posizioni[ordine];
            posizioneGiocatori.put(nome, pos);
            giriGiocatori.put(nome, 0);

            List<String> lista = celle.get(pos);
            if (lista == null) {
                lista = new ArrayList<String>();
                celle.put(pos, lista);
            }

            lista.add(nome);
        }
    }

    /**
     * Restituisce l'elenco abbreviato dei nomi dei giocatori presenti in una cella.
     * Include un suffisso in base al numero di giri effettuati.
     * @param idx indice della cella.
     * @return array di massimo 4 stringhe rappresentanti i giocatori nella cella.
     */
    private String[] getNomiInCella(int idx) {
        String[] nomi = {"", "", "", ""};
        if (!attiva) return nomi;

        if (celle.containsKey(idx)) {
            List<String> giocatori = celle.get(idx);
            for (int i = 0; i < giocatori.size() && i < 4; i++) {
                String nome = giocatori.get(i);
                int giri = giriGiocatori.getOrDefault(nome, 0);
                if (nome.length() > 3) {
                    nome = nome.substring(0, 3);
                }
                String suffix = (giri == 0) ? "" : (giri > 0 ? "+" + giri : "" + giri);
                nomi[i] = nome + suffix;
            }
        }
        return nomi;
    }

    /**
     * Muove un giocatore avanti o indietro sulla plancia in base ai giorni specificati.
     * Gestisce automaticamente i giri completati.
     * @param nome nome del giocatore.
     * @param giorni numero di celle da muovere (può essere negativo).
     */
    public void muoviGiocatore(String nome, int giorni) {
        if (!posizioneGiocatori.containsKey(nome)) return;

        int posizioneAttuale = posizioneGiocatori.get(nome);
        int giriAttuali = giriGiocatori.getOrDefault(nome, 0);

        List<String> lista = celle.get(posizioneAttuale);
        if (lista != null) {
            lista.remove(nome);
            if (lista.isEmpty()) {
                celle.remove(posizioneAttuale);
            }
        }

        int nuovaPosizione = ((posizioneAttuale + giorni) % DIMENSIONE + DIMENSIONE) % DIMENSIONE;
        int giriCambiati = (posizioneAttuale + giorni) / DIMENSIONE;

        if ((posizioneAttuale + giorni) < 0 && (posizioneAttuale + giorni) % DIMENSIONE != 0) {
            giriCambiati--; // ulteriore giro indietro se modulo negativo
        }

        giriAttuali += giriCambiati;

        posizioneGiocatori.put(nome, nuovaPosizione);
        giriGiocatori.put(nome, giriAttuali);

        celle.computeIfAbsent(nuovaPosizione, k -> new ArrayList<>()).add(nome);
    }

    /**
     * Rimuove un giocatore dalla plancia, eliminando la sua posizione e i suoi giri.
     * @param nome nome del giocatore da rimuovere.
     */
    public void rimuoviGiocatore(String nome) {
        Integer pos = posizioneGiocatori.remove(nome);
        giriGiocatori.remove(nome);
        if (pos != null && celle.containsKey(pos)) {
            List<String> lista = celle.get(pos);
            lista.remove(nome);
            if (lista.isEmpty()) {
                celle.remove(pos);
            }
        }
    }

    /**
     * Restituisce una rappresentazione testuale della plancia di volo, in forma di griglia.
     * Ogni cella mostra il numero e i giocatori presenti (abbreviati).
     * @return array di stringhe rappresentanti le righe da stampare.
     */
    public String[] getStampaPlanciaVolo() {
        final int CELLE_PER_RIGA = 6;
        final int RIGHE = 3;

        List<String> righe = new ArrayList<>();

        for (int r = 0; r < RIGHE; r++) {
            StringBuilder top = new StringBuilder("  +");
            for (int i = 0; i < CELLE_PER_RIGA; i++) {
                top.append("-------+");
            }
            righe.add(top.toString());

            StringBuilder numeri = new StringBuilder("  |");
            for (int c = 0; c < CELLE_PER_RIGA; c++) {
                int idx = r * CELLE_PER_RIGA + c;
                numeri.append(String.format("  %02d   |", idx));
            }
            righe.add(numeri.toString());

            StringBuilder nomi1 = new StringBuilder("  |");
            for (int c = 0; c < CELLE_PER_RIGA; c++) {
                int idx = r * CELLE_PER_RIGA + c;
                String[] nomi = getNomiInCella(idx);
                nomi1.append(String.format(" %-3s%-2s |", abbrevia(nomi[0]), abbrevia(nomi[1])));
            }
            righe.add(nomi1.toString());

            StringBuilder nomi2 = new StringBuilder("  |");
            for (int c = 0; c < CELLE_PER_RIGA; c++) {
                int idx = r * CELLE_PER_RIGA + c;
                String[] nomi = getNomiInCella(idx);
                nomi2.append(String.format(" %-3s%-2s |", abbrevia(nomi[2]), abbrevia(nomi[3])));
            }
            righe.add(nomi2.toString());
        }

        StringBuilder bottom = new StringBuilder("  +");
        for (int i = 0; i < CELLE_PER_RIGA; i++) {
            bottom.append("-------+");
        }
        righe.add(bottom.toString());

        return righe.toArray(new String[0]);
    }

    /**
     * Abbrevia un nome a massimo 5 caratteri per motivi di formattazione.
     * @param nome stringa da abbreviare.
     * @return abbreviazione della stringa.
     */
    private String abbrevia(String nome) {
        if (nome == null) return "";
        if (nome.length() <= 5) return nome;
        return nome.substring(0, 5);
    }

    /**
     * Aggiunge un giocatore in una posizione specifica sulla plancia, normalizzando
     * l'indice con modulo rispetto alla dimensione.
     * @param nome nome del giocatore.
     * @param posizione posizione desiderata.
     */
    public void aggiungiGiocatoreInPosizione(String nome, int posizione) {
        posizione = (posizione + DIMENSIONE) % DIMENSIONE;
        posizioneGiocatori.put(nome, posizione);
        giriGiocatori.put(nome, 0);
        celle.computeIfAbsent(posizione, k -> new ArrayList<>()).add(nome);
    }

    /**
     * Restituisce la posizione corrente di un giocatore.
     * @param nome nome del giocatore.
     * @return indice della cella, o -1 se non presente.
     */
    public int getPosizione(String nome) {
        return posizioneGiocatori.getOrDefault(nome, -1);
    }

    /**
     * Restituisce il numero di giri completati da un giocatore.
     * @param nome nome del giocatore.
     * @return numero di giri.
     */
    public int getGiro(String nome) {
        return giriGiocatori.getOrDefault(nome, 0);
    }
}
