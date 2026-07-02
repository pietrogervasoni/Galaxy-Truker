package nave;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import componenti.Componente;
import componenti.Direzione;
import gioco.Giocatore;
import componenti.AbitazioneCentrale;

/**
 * Rappresenta la plancia di gioco di un {@link Giocatore}, su cui è possibile posizionare componenti.
 * Gestisce la logica di inizializzazione, posizionamento e rimozione di componenti.
 */
public class Plancia {

    /**
     * Lista dei componenti attualmente presenti sulla plancia.
     */
    private List<Componente> comAppartenetiaP;

    /**
     * Riferimento a un componente iniziale (se necessario).
     */
    private Componente compIniziale;

    /**
     * Giocatore a cui appartiene questa plancia.
     */
    private Giocatore gioc;

    /**
     * Griglia 5x7 di caselle che costituisce la plancia.
     */
    public Casella[][] griglia = new Casella[5][7];

    /**
     * Costruttore della plancia. Inizializza la griglia e associa il giocatore.
     *
     * @param giocatore il {@link Giocatore} proprietario della plancia
     */
    public Plancia(Giocatore giocatore) {
        this.setGioc(giocatore);
        inizializzaGriglia();
        this.comAppartenetiaP = new ArrayList<>();
    }

    /**
     * Inizializza la griglia impostando tutte le caselle come non utilizzabili,
     * poi imposta le coordinate logiche valide come vuote.
     */
    private void inizializzaGriglia() {
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                griglia[y][x] = new Casella(Spazio.Spazio, x, y);
            }
        }

        int[][] coordinateValide = {
            {5, 7}, {6, 6}, {6, 7}, {6, 8},
            {7, 5}, {7, 6}, {7, 8}, {7, 9}, {7, 7},
            {8, 5}, {8, 6}, {8, 8}, {8, 9}, {8, 7},
            {9, 5}, {9, 6}, {9, 8}, {9, 9}
        };

        for (int[] coord : coordinateValide) {
            int y = coord[0] - 5;
            int x = coord[1] - 4;
            if (y >= 0 && y < 5 && x >= 0 && x < 7) {
                griglia[y][x].setCeSuUnPezzo(Spazio.Vuoto);
            }
        }
    }

    /**
     * Rimuove un {@link Componente} dalla plancia, se presente.
     *
     * @param c il componente da rimuovere
     */
    public void rimuoviComponente(Componente c) {
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];
                if (casella.getComponente() == c) {
                    casella.setComponente(null);
                    casella.setCeSuUnPezzo(Spazio.Vuoto);
                    comAppartenetiaP.remove(c);
                    System.out.println("Componente rimosso dalla posizione (" + (y + 5) + ", " + (x + 4) + ").");
                    return;
                }
            }
        }
        System.out.println("Componente non trovato sulla plancia.");
    }

    /**
     * Permette al giocatore di piazzare un componente, richiedendo coordinate da terminale.
     * Verifica la validità e la compatibilità dei connettori.
     *
     * @param c il componente da piazzare
     * @return {@code true} se il piazzamento è avvenuto con successo, {@code false} altrimenti
     */
    public boolean piazzaComponente(Componente c) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Inserisci coordinata Y (da 5 a 9): ");
            int y;
            try {
                y = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido per Y.");
                continue;
            }

            System.out.print("Inserisci coordinata X (da 4 a 10): ");
            int x;
            try {
                x = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Inserisci un numero valido per X.");
                continue;
            }

            if (y < 5 || y > 9 || x < 4 || x > 10) {
                System.out.println("Coordinate fuori dalla griglia logica. Riprova.");
                continue;
            }

            int gridY = y - 5;
            int gridX = x - 4;
            Casella casella = griglia[gridY][gridX];

            if (casella.isCeSuUnPezzo() != Spazio.Vuoto) {
                System.out.println(" Casella già occupata o non valida. Riprova.");
                continue;
            }

            if (verificaDeiConnettori(x, y, c)) {
                casella.setComponente(c);
                casella.setCeSuUnPezzo(Spazio.Occupato);
                comAppartenetiaP.add(c);

                // Blocca caselle davanti a scudo/motore/cannone
                int[] dx = {-1, 0, 1, 0};
                int[] dy = {0, -1, 0, 1};
                int[] connettori = c.getConnettori();

                for (int dir = 0; dir < 4; dir++) {
                    int tipo = connettori[dir];
                    if (tipo == 6 || tipo == 7 || tipo == 8) {
                        int nx = gridX + dx[dir];
                        int ny = gridY + dy[dir];
                        if (nx >= 0 && nx < 7 && ny >= 0 && ny < 5) {
                            Casella bloccata = griglia[ny][nx];
                            if (bloccata.isCeSuUnPezzo() == Spazio.Vuoto) {
                                bloccata.setCeSuUnPezzo(Spazio.Spazio);
                            }
                        }
                    }
                }

                System.out.println("Il componente è stato aggiunto con successo!");
                System.out.println(this.gioc.toString());
                return true;
            } else {
                System.out.println(" Il componente NON può essere piazzato per via dei connettori.");
                System.out.print("Scrivi 'ruota' per ruotarlo, 'riprova' per reinserire coordinate, oppure 'nuovo' per cambiare pezzo: ");
                String scelta = scanner.nextLine().trim().toLowerCase();

                switch (scelta) {
                    case "ruota":
                        c.ruotaConnettori();
                        System.out.println("Componente ruotato: " + Arrays.toString(c.getConnettori()));
                        break;
                    case "riprova":
                        break;
                    case "nuovo":
                        System.out.println("Nuovo componente richiesto.");
                        return false;
                    default:
                        System.out.println("Comando non valido. Riprova.");
                }
            }
        }
    }

    /**
     * Verifica se due connettori sono compatibili.
     *
     * @param a tipo connettore A
     * @param b tipo connettore B
     * @return {@code true} se i connettori sono compatibili, {@code false} altrimenti
     */
    public boolean sonoCompatibili(int a, int b) {
        if (a >= 6 || b >= 6) return false;
        if (a == 0 || b == 0) return false;
        if (a == b) return true;
        if (a == 3 || b == 3) return true;
        return false;
    }

    /**
     * Verifica se almeno un connettore del componente è compatibile con quelli adiacenti.
     *
     * @param x coordinata logica X
     * @param y coordinata logica Y
     * @param c il {@link Componente} da verificare
     * @return {@code true} se almeno un connettore è compatibile, {@code false} altrimenti
     */
    public boolean verificaDeiConnettori(int x, int y, Componente c) {
        int gridY = y - 5;
        int gridX = x - 4;
        int[] connettori = c.getConnettori();
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, -1, 0, 1};

        for (int dir = 0; dir < 4; dir++) {
            int nx = gridX + dx[dir];
            int ny = gridY + dy[dir];
            if (nx < 0 || nx >= 7 || ny < 0 || ny >= 5) continue;

            Casella adiacente = griglia[ny][nx];
            if (adiacente.isCeSuUnPezzo() != Spazio.Occupato) continue;

            Componente compVicino = adiacente.getComponente();
            if (compVicino == null) continue;

            int[] connVicino = compVicino.getConnettori();
            int mio = connettori[dir];
            int suo = connVicino[(dir + 2) % 4];

            if (mio != 0 && suo != 0 && sonoCompatibili(mio, suo)) {
                return true;
            }
        }

        System.out.println(" Nessun connettore compatibile trovato. Piazzamento non valido.");
        return false;
    }

    /**
     * Restituisce la {@link Casella} in una data posizione della griglia.
     *
     * @param y coordinata Y della griglia
     * @param x coordinata X della griglia
     * @return la casella richiesta
     */
    public Casella getCasella(int y, int x) {
        return griglia[y][x];
    }

    /**
     * Restituisce il componente iniziale, se presente.
     *
     * @return il componente iniziale
     */
    public Componente getCompIniziale() {
        return compIniziale;
    }

    /**
     * Imposta il giocatore associato alla plancia.
     *
     * @param gioc il {@link Giocatore}
     */
    public void setGioc(Giocatore gioc) {
        this.gioc = gioc;
    }

    /**
     * Restituisce la lista dei componenti presenti sulla plancia.
     *
     * @return lista dei componenti
     */
    public List<Componente> getComAppartenetiaP() {
        return new ArrayList<>(this.comAppartenetiaP);
    }

    /**
     * Restituisce la griglia della plancia.
     *
     * @return matrice di {@link Casella}
     */
    public Casella[][] getGriglia() {
        return griglia;
    }

    /**
     * Imposta una nuova griglia per la plancia.
     *
     * @param griglia la nuova matrice di caselle
     */
    public void setGriglia(Casella[][] griglia) {
        this.griglia = griglia;
    }

    /**
     * Imposta la lista dei componenti appartenenti alla plancia.
     *
     * @param comAppartenetiaP lista di {@link Componente}
     */
    public void setComAppartenetiaP(List<Componente> comAppartenetiaP) {
        this.comAppartenetiaP = comAppartenetiaP;
    }

}


