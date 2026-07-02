/**
 * Classe che rappresenta un giocatore nel gioco Galaxy Trucker.
 * Gestisce stato, componenti, plancia di costruzione e di volo, risorse e operazioni di gioco.
 */
package gioco;

import java.util.ArrayList;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import nave.Spazio;
import risorse.Merci;
import componenti.Abitazione;
import componenti.AbitazioneCentrale;
import componenti.Batteria;
import componenti.Cannone;
import componenti.Colore;
import componenti.Componente;
import componenti.Direzione;
import componenti.Motore;
import componenti.Scudo;
import componenti.Stoccaggio;
import Eccezioni.StoccaggioException;
import nave.Casella;
import nave.Plancia;
import nave.PlanciaVolo;

public class Giocatore {
	 /** Nome del giocatore. */
    private String nome;

    /** Colore associato al giocatore. */
    private Colore colore;

    /** Crediti attualmente in possesso del giocatore. */
    public int crediti;

    /** Energia disponibile per attivare motori e cannoni. */
    public int energia;

    /** Posizione corrente del giocatore sulla plancia di volo. */
    public int posizioneSullaPlancia;

    /** Potenza calcolata per le operazioni di fuoco. */
    private float potenza;

    /** Giorni di volo residui. */
    private int giorniDiVolo;

    /** Numero di connettori esposti sulla costruzione. */
    private int connettoriEsposti;

    /** Numero totale di umani a bordo. */
    private int umani;

    /** Plancia di costruzione del giocatore. */
    private Plancia plancia;

    /** Lista di tutti i componenti piazzati dal giocatore. */
    private List<Componente> CompTotGIOCATORE;

    /** Storico delle energie piazzate. */
    private List<Integer> EnergieTot;

    /** Merci raccolte dal giocatore. */
    private List<Merci> merciTorGiocatore;

    /** Modulo di stoccaggio attualmente in uso. */
    private Stoccaggio stoccaggio;

    /** Plancia di volo associata al giocatore. */
    private PlanciaVolo planciaVolo;
    
    /**
     * Costruttore della classe {@code Giocatore}.
     * Inizializza nome, colore, plancia, componenti e abitazione centrale.
     *
     * @param nome   nome del giocatore
     * @param colore colore scelto dal giocatore
     */
    private List<Componente> CompTotGIOCATORE1;
    private List<Integer> EnergieTot1;
    private List<Componente> AbitazioniTot1;
    private List<Merci> merciTorGiocatore1;
    private Stoccaggio stoccaggio1;
    private PlanciaVolo planciaVolo1;
    public Giocatore(String nome, Colore colore) {
        this.setNome(nome);
        this.posizioneSullaPlancia = 0;
        this.connettoriEsposti = 0;
        this.colore = colore;
        this.umani=2;
        this.giorniDiVolo=0;
        
        this.plancia = new Plancia(this);
        this.CompTotGIOCATORE = new ArrayList<>();
        this.EnergieTot = new ArrayList<>();
        new ArrayList<>();
        this.merciTorGiocatore = new ArrayList<>();
        
     
        AbitazioneCentrale centro = new AbitazioneCentrale(new int[] {3, 3, 3, 3}, this.colore);
        plancia.getGriglia()[2][3].setComponente(centro);
        plancia.getGriglia()[2][3].setCeSuUnPezzo(nave.Spazio.Occupato);

        
        this.CompTotGIOCATORE.add(centro);
        aggiornaUmaniTotali();
        
    }
    /**
     * Fa avanzare il giocatore di un certo numero di spazi sulla plancia di volo.
     * Aggiorna anche la plancia di volo associata.
     *
     * @param spazi numero di spazi da avanzare
     */
   
    public void avanzaSullaPlancia(int spazi) {
        this.posizioneSullaPlancia = (this.posizioneSullaPlancia + spazi + 32) % 32;
        System.out.println(nome + " si sposta a posizione " + posizioneSullaPlancia);

        // Aggiorna posizione anche sulla plancia di volo
        if (planciaVolo != null) {
            planciaVolo.muoviGiocatore(nome, spazi);
        }
    }
    /**
     * Ricalcola il numero totale di umani a bordo in base alle abitazioni piazzate.
     */
    
    public void aggiornaUmaniTotali() {
        int counter = 0;
        for (Componente c : CompTotGIOCATORE) {
            if (c instanceof AbitazioneCentrale) {
                counter += 2;
            } else if (c instanceof Abitazione) {
                counter += ((Abitazione) c).getNumUmani(); // che è già 2 di default
            }
        }
        this.umani = counter;
    }
    /**
     * Tenta di piazzare un componente sulla plancia di costruzione.
     * Se riuscito, aggiorna liste interne e umani.
     *
     * @param componente componente da piazzare
     * @return true se il piazzamento è avvenuto, false altrimenti
     */

    public boolean piazzaComponente(Componente componente) {
        if (plancia.piazzaComponente(componente)) {
            CompTotGIOCATORE.add(componente);
            aggiornaUmaniTotali();
            return true;
        }
        return false;
    }
    /**
     * Stampa a scopo di debug il numero di umani attualmente a bordo.
     */
    public void stampaUmaniDebug() {
        System.out.println("[DEBUG] " + nome + " ha attualmente " + umani + " umani a bordo.");
    }
    /**
     * Calcola e aggiorna il totale di energia basato sulle batterie piazzate.
     */
    public void getEnergieTotPiazzate() {
        int counter = 0;
        for (Componente c : CompTotGIOCATORE) {
            if (c instanceof Batteria) {
                counter += c.isDoppio() ? 2 : 1;
            }
        }
        this.energia = counter;
    }
    /**
     * Calcola e aggiorna il numero di umani piazzati (solo Abitazione) senza contare centrale.
     */

    public void getUmaniTotPiazzate() {
    	int counter=0;
    	for(Componente c: CompTotGIOCATORE) {
    		if(c instanceof Abitazione) {
    			if(c.isDoppio() == true) {
    				counter+=2;
    			}else if(c.isDoppio() == false) {
    				counter+=1;
    			}
    		}
    	}
    	this.umani=counter;	
    }
    /**
     * Calcola la potenza dei motori considerando l'energia disponibile.
     * Domanda all'utente se attivare motori doppi e consuma energia.
     *
     * @return potenza totale generata dai motori
     */
    public float calcolaPotenzaMotoreConEnergia() {
        float potenza = 0;
        Casella[][] griglia = this.plancia.getGriglia();
        Scanner scanner = new Scanner(System.in); // NON CHIUDERE

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];
                if (casella.isCeSuUnPezzo() == Spazio.Occupato) {
                    Componente c = casella.getComponente();
                    if (c instanceof Motore) {
                        Motore motore = (Motore) c;
                        Direzione direzione = motore.getDirezione();

                        float fattoreDirezione;
                        switch (direzione) {
                            case SUD:
                                fattoreDirezione = 1.0f;
                                break;
                            case EST:
                            case OVEST:
                                fattoreDirezione = 0.5f;
                                break;
                            default:
                                fattoreDirezione = 0.0f;
                                break;
                        }

                        if (motore.isDoppio()) {
                            System.out.println(nome + ": Hai un motore doppio che punta a " + direzione + ". Vuoi spendere 1 energia per attivarlo? (si/no)");
                            String risposta = scanner.nextLine().trim().toLowerCase();

                            if (risposta.equals("si") && energia > 0) {
                                consumareEnergia();
                                potenza += 2 * fattoreDirezione;
                                System.out.println("Motore doppio attivato! Potenza +" + (2 * fattoreDirezione));
                            } else {
                                System.out.println("Motore doppio non attivato. Potenza +0");
                            }
                        } else {
                            potenza += 1 * fattoreDirezione;
                        }
                    }
                }
            }
        }
        return potenza; 
    }
    /**
     * Calcola la potenza dei motori senza utilizzare energia.
     *
     * @return potenza totale generata dai motori
     */
    public float calcolaPotenzaMotoreSenzaEnergia() {
        float potenza = 0;
        Casella[][] griglia = this.plancia.getGriglia();

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];
                if (casella.isCeSuUnPezzo() == Spazio.Occupato) {
                    Componente c = casella.getComponente();
                    if (c instanceof Motore) {
                        Motore motore = (Motore) c;
                        Direzione direzione = motore.getDirezione();

                        float fattoreDirezione;

                        switch (direzione) {
                            case SUD:
                                fattoreDirezione = 1.0f;
                                break;
                            case EST:
                            case OVEST:
                                fattoreDirezione = 0.5f;
                                break;
                            default:
                                fattoreDirezione = 0.0f;
                                break;
                        }

                        if (motore.isDoppio()) {
                            potenza += 0;
                        } else {
                            potenza += 1 * fattoreDirezione;
                        }
                    }
                }
            }
        }

        return potenza;
    }

    /**
     * Calcola la potenza di fuoco dei cannoni considerando l'energia disponibile.
     * Chiede all'utente se vuole spendere energia per attivare i cannoni doppi.
     *
     * @return potenza totale di fuoco generata dai cannoni con energia
     */
    public float calcolaPotenzaFuocoConEnergia() {
        float potenza = 0;
        Casella[][] griglia = this.plancia.getGriglia();
        Scanner scanner = new Scanner(System.in);
        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];
                if (casella.isCeSuUnPezzo() == Spazio.Occupato) {
                    Componente c = casella.getComponente();
                    if (c instanceof Cannone) {
                        Cannone cannone = (Cannone) c;
                        Direzione direzione = cannone.getDirezione();

                        float fattoreDirezione;
                        switch (direzione) {
                            case NORD:
                                fattoreDirezione = 1.0f;
                                break;
                            case EST:
                            case OVEST:
                                fattoreDirezione = 0.5f;
                                break;
                            default:
                                fattoreDirezione = 0.0f;
                                break;
                        }

                        if (cannone.isDoppio()) {
                            System.out.println(nome + ": Hai un cannone doppio che punta a " + direzione + ". Vuoi spendere 1 energia per attivarlo? (si/no)");
                            String risposta = scanner.nextLine().trim().toLowerCase();

                            if (risposta.equals("si") && energia > 0) {
                                consumareEnergia();
                                potenza += 2 * fattoreDirezione;
                                System.out.println("Cannone doppio attivato! Potenza fuoco +" + (2 * fattoreDirezione));
                            } else {
                                System.out.println("Cannone doppio non attivato. Potenza fuoco +0");
                            }
                        } else {
                            potenza += 1 * fattoreDirezione;
                            System.out.println("Cannone singolo attivo. Potenza fuoco +" + (1 * fattoreDirezione));
                        }
                    }
                }
            }
        }
        scanner.close();
        return potenza;
    }

    /**
     * Calcola la potenza di fuoco dei cannoni senza utilizzare energia.
     * I cannoni doppi non funzionano senza energia.
     *
     * @return potenza totale di fuoco generata dai cannoni senza energia
     */
    public float calcolaPotenzaFuocoSenzaEnergia() {
        float potenza = 0;
        Casella[][] griglia = this.plancia.getGriglia();

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];
                if (casella.isCeSuUnPezzo() == Spazio.Occupato) {
                    Componente c = casella.getComponente();
                    if (c instanceof Cannone) {
                        Cannone cannone = (Cannone) c;
                        Direzione direzione = cannone.getDirezione();

                        float fattoreDirezione;
                        switch (direzione) {
                            case NORD:
                                fattoreDirezione = 1.0f;
                                break;
                            case EST:
                            case OVEST:
                                fattoreDirezione = 0.5f;
                                break;
                            default:
                                fattoreDirezione = 0.0f;
                                break;
                        }

                        if (cannone.isDoppio()) {
                            // Senza energia, non funziona
                            System.out.println("Cannone doppio non attivo (serve energia). Potenza fuoco +0");
                        } else {
                            potenza += 1 * fattoreDirezione;
                            System.out.println("Cannone singolo attivo. Potenza fuoco +" + (1 * fattoreDirezione));
                        }
                    }
                }
            }
        }

        return potenza;
    }

    /**
     * Consuma una unità di energia se disponibile.
     * Decrementa il campo energia di 1 se energia > 0.
     */
    public void consumareEnergia() {
        if (energia > 0) {
            energia--;
        }
    }

    /**
     * Conta il numero di connettori esposti nella plancia.
     * Un connettore è esposto se:
     * - è su un lato di un componente senza componente adiacente
     * - oppure i connettori adiacenti non sono compatibili
     *
     * @return numero totale di connettori esposti nella plancia
     */
    public int contaConnettoriEsposti() {
        int esposti = 0;
        Casella[][] griglia = this.plancia.getGriglia();

        // Direzioni: sinistra, sopra, destra, sotto
        int[] dx = {-1, 0, 1, 0};
        int[] dy = {0, -1, 0, 1};

        for (int y = 0; y < 5; y++) {
            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];

                if (casella.isCeSuUnPezzo() == Spazio.Occupato) {
                    Componente componente = casella.getComponente();
                    int[] mieiConnettori = componente.getConnettori();

                    for (int dir = 0; dir < 4; dir++) {
                        int mio = mieiConnettori[dir];

                        if (mio == 0) continue; // se non ho connettore, non può essere esposto

                        int nx = x + dx[dir];
                        int ny = y + dy[dir];

                        // fuori griglia = esposto
                        if (nx < 0 || nx >= 7 || ny < 0 || ny >= 5) {
                            esposti++;
                            continue;
                        }

                        Casella vicina = griglia[ny][nx];

                        if (vicina.isCeSuUnPezzo() != Spazio.Occupato) {
                            esposti++; // non c'è componente vicino → esposto
                            continue;
                        }

                        Componente compVicino = vicina.getComponente();
                        if (compVicino == null) {
                            esposti++; // sicurezza extra
                            continue;
                        }

                        int[] suoiConnettori = compVicino.getConnettori();
                        int suo = suoiConnettori[(dir + 2) % 4]; // lato opposto del vicino

                        // Se non sono compatibili → è esposto
                        if (!this.plancia.sonoCompatibili(mio, suo)) {
                            esposti++;
                        }
                    }
                }
            }
        }

        this.connettoriEsposti = esposti;
        return esposti;
    }

    /**
     * Riduce i giorni di volo del giocatore.
     * Aggiorna la plancia di volo se presente.
     *
     * @param giorni numero di giorni di volo da perdere
     */
    public void perdiGiorniDiVolo(int giorni) {
        this.giorniDiVolo = Math.max(0, this.giorniDiVolo - giorni);
        System.out.println(nome + " ha perso " + giorni + " giorni di volo. Giorni rimanenti: " + giorniDiVolo);

        if (this.planciaVolo != null) {
            this.planciaVolo.muoviGiocatore(this.nome, -giorni);
        }
    }

    /**
     * Restituisce la legenda delle componenti della plancia.
     *
     * @return array di stringhe contenente la legenda dei componenti
     */
    public static String[] getLegendaComponenti() {
        return new String[] {
            "",
            "Legenda componenti plancia:",
            " H2  = Abitazione",
            " C  = Cannone",
            " C2 = Cannone doppio",
            " M  = Motore",
            " M2 = Motore doppio",
            " S  = Scudo",
            " B  = Batteria",
            " B2 = Batteria doppia",
            " T  = Stoccaggio, R=ROSSO B=BLUE",
            " X  = Connettore",
            " Nota: il numero 2 indica un componente 'doppio', ",
            "con effetto raddoppiato o che consuma risorse extra."
        };
    }

    /**
     * Restituisce la carta corrente associata al giocatore.
     *
     * @return array di stringhe contenente la carta corrente; di default null
     */
    public String[] getCartaCorrente() {
        return null;
    }

    /**
     * Stampa la plancia di costruzione, la plancia di volo e la carta in formato testuale
     * affiancandoli in console.
     *
     * @param planciaVolo array di stringhe rappresentante la plancia di volo
     */
    public void stampaPlanciaConCarta(String[] planciaVolo) {
        String[] planciaCostruzione = this.getPlanciaCostruzioneComeArray();
        String[] carta = generaCorniceCarta(11, 11);

        int offsetY = 8; // Riga dalla quale parte la stampa della carta accanto alla plancia
        int maxRighe = Math.max(planciaCostruzione.length, Math.max(planciaVolo.length, offsetY + carta.length));

        for (int i = 0; i < maxRighe; i++) {
            String sinistra = i < planciaCostruzione.length ? planciaCostruzione[i] : " ".repeat(80);
            String centro = i < planciaVolo.length ? planciaVolo[i] : " ".repeat(60);
            String destra;

            if (i >= offsetY && i < offsetY + carta.length) {
                destra = carta[i - offsetY];
            } else {
                destra = "";
            }

            System.out.println(sinistra + "     " + centro + "     " + destra);
        }
    }

    /**
     * Metodo ausiliario per generare la cornice della carta con bordo.
     * Non utilizzato attualmente.
     *
     * @param larghezza larghezza della cornice
     * @param altezza altezza della cornice
     * @return array di stringhe che rappresenta la cornice della carta
     */
    private String[] generaCorniceCarta(int larghezza, int altezza) {
        String[] carta = new String[altezza];

        for (int i = 0; i < altezza; i++) {
            if (i == 0 || i == altezza - 1) {
                carta[i] = "+" + "-".repeat(larghezza - 2) + "+";
            } else {
                carta[i] = "|" + " ".repeat(larghezza - 2) + "|";
            }
        }

        return carta;
    }
    /**
     * Restituisce una rappresentazione testuale della plancia di costruzione
     * come un array di stringhe, dove ogni stringa rappresenta una riga della plancia.
     * La plancia viene visualizzata con simboli e connessioni per ogni casella,
     * indicandone lo stato (vuoto, occupato, o non disponibile) e i componenti presenti.
     * 
     * La prima e l'ultima riga sono intestazioni con numeri per facilitare la lettura.
     * Ogni casella occupata è rappresentata con un blocco di 5 righe e 6 colonne di caratteri,
     * che mostrano il simbolo del componente e le connessioni verso nord, sud, est e ovest.
     * 
     * @return un array di stringhe che rappresentano la plancia di costruzione formattata
     */
    
    public String[] getPlanciaCostruzioneComeArray() {
        List<String> righe = new ArrayList<>();
        righe.add("        4        5        6      7        8        9       10");

        Casella[][] griglia = this.plancia.getGriglia();

        for (int y = 0; y < 5; y++) {
            int yLogico = y + 5;
            StringBuilder[] blocchi = new StringBuilder[5];
            for (int i = 0; i < 5; i++) blocchi[i] = new StringBuilder();

            for (int x = 0; x < 7; x++) {
                Casella casella = griglia[y][x];
                Spazio stato = casella.isCeSuUnPezzo();
                String[] blocco;

                if (stato == Spazio.Spazio) {
                    blocco = new String[]{"XXXXXX", "XXXXXX", "XXXXXX", "XXXXXX", "XXXXXX"};
                } else if (stato == Spazio.Vuoto) {
                    blocco = new String[]{"      ", "      ", "      ", "      ", "      "};
                } else if (stato == Spazio.Occupato) {
                    Componente componente = casella.getComponente();
                    int[] c = componente.getConnettori();
                    char[][] chars = new char[5][6];
                    for (int i = 0; i < 5; i++) Arrays.fill(chars[i], ' ');

                    // Simbolo centrale
                    char simbolo = ' ';
                    String simboloFinale = null; // DICHIARAZIONE AGGIUNTA

                    if (componente instanceof componenti.Abitazione || componente instanceof componenti.AbitazioneCentrale) {
                        simbolo = 'H';
                    } else if (componente instanceof componenti.Cannone) {
                        simbolo = 'C';
                    } else if (componente instanceof componenti.Motore) {
                        simbolo = 'M';
                    } else if (componente instanceof componenti.Scudo) {
                        simbolo = 'S';
                    } else if (componente instanceof componenti.Batteria) {
                        simbolo = 'B';
                    } else if (componente instanceof componenti.Connettore) {
                        simbolo = 'X';
                    } else if (componente instanceof componenti.Stoccaggio) {
                        Stoccaggio s = (Stoccaggio) componente;
                        Colore coloreStoccaggio = s.getColoreStoccaggio();
                        if (coloreStoccaggio == Colore.ROSSO) {
                            simboloFinale = "TR";
                        } else if (coloreStoccaggio == Colore.BLU) {
                            simboloFinale = "TB";
                        } else {
                            simboloFinale = "T ";
                        }
                    }

                    
                    if (simboloFinale == null) {
                        if (componente.isDoppio()) {
                            simboloFinale = simbolo + "2";
                        } else {
                            simboloFinale = simbolo + " ";
                        }
                    }

                   
                    chars[2][2] = simboloFinale.charAt(0);
                    chars[2][3] = simboloFinale.charAt(1);

                    for (int dir = 0; dir < 4; dir++) {
                        int conn = c[dir];

                        switch (dir) {
                            case 0: // Ovest
                                if (conn == 6) {
                                    chars[1][0] = chars[2][0] = chars[3][0] = '/';
                                } else if (conn == 7) {
                                    chars[1][0] = chars[2][0] = chars[3][0] = 'Y';
                                } else if (conn == 8) {
                                    chars[1][0] = chars[2][0] = chars[3][0] = 'Z';
                                } else {
                                    if (conn >= 1) chars[2][0] = '@'; // centro
                                    if (conn >= 2) chars[1][0] = '@'; // sopra
                                    if (conn >= 3) chars[3][0] = '@'; // sotto
                                }
                                break;

                            case 1: // Nord
                                if (conn == 6) {
                                    chars[0][2] = chars[0][3] = '/';
                                } else if (conn == 7) {
                                    chars[0][2] = chars[0][3] = 'Y';
                                } else if (conn == 8) {
                                    chars[0][2] = chars[0][3] = 'Z';
                                } else {
                                    if (conn >= 1) chars[0][2] = '@'; // sinistra
                                    if (conn >= 2) chars[0][3] = '@'; // destra
                                }
                                break;

                            case 2: // Est
                                if (conn == 6) {
                                    chars[1][5] = chars[2][5] = chars[3][5] = '/';
                                } else if (conn == 7) {
                                    chars[1][5] = chars[2][5] = chars[3][5] = 'X';
                                } else if (conn == 8) {
                                    chars[1][5] = chars[2][5] = chars[3][5] = 'Z';
                                } else {
                                    if (conn >= 1) chars[2][5] = '@'; // centro
                                    if (conn >= 2) chars[1][5] = '@'; // sopra
                                    if (conn >= 3) chars[3][5] = '@'; // sotto
                                }
                                break;

                            case 3: // Sud
                                if (conn == 6) {
                                    chars[4][2] = chars[4][3] = '/';
                                } else if (conn == 7) {
                                    chars[4][2] = chars[4][3] = 'Y';
                                } else if (conn == 8) {
                                    chars[4][2] = chars[4][3] = 'Z';
                                } else {
                                    if (conn >= 1) chars[4][2] = '@'; // sinistra
                                    if (conn >= 2) chars[4][3] = '@'; // destra
                                }
                                break;
                        }
                    }

                    blocco = new String[5];
                    for (int i = 0; i < 5; i++) blocco[i] = new String(chars[i]);
                } else {
                    blocco = new String[]{"      ", "      ", "      ", "      ", "      "};
                }

                for (int i = 0; i < 5; i++) blocchi[i].append(" ").append(blocco[i]).append(" ");
            }

            for (int i = 0; i < 5; i++) {
                String prefix = (i == 2) ? String.format(" %2d |", yLogico) : "    |";
                righe.add(prefix + blocchi[i] + "|");
            }

            StringBuilder separatore = new StringBuilder("    +");
            for (int x = 0; x < 7; x++) separatore.append("--------");
            separatore.append("+");
            righe.add(separatore.toString());
        }

        righe.add("        4        5        6      7        8        9       10");
        return righe.toArray(new String[0]);
    }
    /**
     * Incrementa il numero di umani presenti a bordo aggiungendone uno.
     * 
     * @param a l'Abitazione da cui si presume venga aggiunto l'umano (parametro non utilizzato nel metodo)
     * @throws Exception se si verifica un errore nell'aggiornamento del numero di umani
     */
    
    public void addUmani(Abitazione a) throws Exception {
    	setUmani(this.umani+1);
    }
    /**
     * Rimuove un umano dal conteggio degli umani a bordo,
     * senza scendere sotto zero.
     */
    public void removeUmani() {
        if (this.umani <= 0) return;
        setUmani(this.umani-1);
    }
    /**
     * Rimuove un numero specificato di umani dal conteggio degli umani a bordo,
     * senza scendere sotto zero.
     * 
     * @param umani il numero di umani da rimuovere
     */
    //overload della funzione removeUmani per toglierne piu` di uno
    public void removeUmani(int umani) {
        if (this.umani <= 0) return;
        setUmani(this.umani-umani);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("┌──────────── STATO GIOCATORE ────────────┐\n");
        sb.append("Giocatore: ").append(nome).append("\n");
        sb.append("Colore: ").append(colore).append("\n");
        sb.append("Crediti: ").append(crediti).append("\n");
        sb.append("Energia disponibile: ").append(energia).append("\n");
        sb.append("Umani a bordo: ").append(umani).append("\n");

        sb.append("Merci: ");
        if (merciTorGiocatore.isEmpty()) {
            sb.append("nessuna\n");
        } else {
            for (Merci m : merciTorGiocatore) {
                sb.append(m.getColore()).append(" (").append(m.getValore()).append(") ");
            }
            sb.append("\n");
        }

        float potenzaFuocoSenzaEnergia = calcolaPotenzaFuocoSenzaEnergia();
        float potenzaMotoriSenzaEnergia = calcolaPotenzaMotoreSenzaEnergia();

        sb.append("Potenza di fuoco (senza energia): ").append(potenzaFuocoSenzaEnergia).append("\n");
        sb.append("Potenza motori (senza energia): ").append(potenzaMotoriSenzaEnergia).append("\n");

        sb.append("└────────────────────────────────────────┘");
        return sb.toString();
    }

    public float getPotenzaDiFuocoToT() {
        float totale = 0;
        List<Componente> provvisoria = plancia.getComAppartenetiaP();
        for (Componente c : provvisoria) {
            if (c instanceof Cannone) {
                totale += ((Cannone) c).getPotenzaDiFuoco(this);
            }
        }
        return totale;
    }
    
    public void caricaMerci(List<Merci> merciDaCaricare) {
        for (Merci merce : merciDaCaricare) {
            try {
                stoccaggio.addMerci(merce); 
            } catch (StoccaggioException e) {
                System.out.println("Errore nel caricare la merce " + merce.getColore() + ": " + e.getMessage());
            }
        }
    }
    //================stoccaggio=============================================================
    /**
     * Conta il numero totale di spazi liberi presenti negli stoccaggi di colore ROSSO
     * appartenenti al giocatore.
     *
     * @return il numero di spazi liberi negli stoccaggi rossi
     */ 
    public int contaSpaziLiberiStoccaggiRossi() {
        int spaziLiberi = 0;
        for (Componente c : CompTotGIOCATORE) {
            if (c instanceof Stoccaggio) {
                Stoccaggio s = (Stoccaggio) c;
                if (s.getColoreStoccaggio() == Colore.ROSSO) {
                    spaziLiberi += s.getSpaziLiberi();
                }
            }
        }
        return spaziLiberi;
    }
    /**
     * Conta il numero totale di spazi liberi presenti negli stoccaggi di colore BLU
     * appartenenti al giocatore.
     *
     * @return il numero di spazi liberi negli stoccaggi blu
     */
    
    public int contaSpaziLiberiStoccaggiBlu() {
        int spaziLiberi = 0;
        for (Componente c : CompTotGIOCATORE) {
            if (c instanceof Stoccaggio) {
                Stoccaggio s = (Stoccaggio) c;
                if (s.getColoreStoccaggio() == Colore.BLU) {
                    spaziLiberi += s.getSpaziLiberi();
                }
            }
        }
        return spaziLiberi;
    }
    /**
     * Stampa a video il numero di spazi liberi nei vari stoccaggi,
     * suddivisi per colore (ROSSO e BLU).
     * <p>
     * Utilizza i metodi {@code contaSpaziLiberiStoccaggiRossi()} e
     * {@code contaSpaziLiberiStoccaggiBlu()} per ottenere i dati.
     */
    
    public void stampaSpaziLiberiStoccaggi() {
        int rossi = contaSpaziLiberiStoccaggiRossi();
        int blu = contaSpaziLiberiStoccaggiBlu();

        System.out.println("Spazi liberi negli stoccaggi ROSSI: " + rossi);
        System.out.println("Spazi liberi negli stoccaggi BLU: " + blu);
    }
    /**
     * Tenta di caricare una merce su uno stoccaggio compatibile del giocatore.
     * <p>
     * La compatibilità dipende dal colore dello stoccaggio:
     * - Gli stoccaggi ROSSI accettano tutte le merci.
     * - Gli stoccaggi BLU accettano solo merci che non siano ROSSE.
     * <p>
     * Se uno stoccaggio compatibile con spazio disponibile viene trovato,
     * la merce viene caricata e aggiunta alla lista {@code merciTorGiocatore}.
     * In caso di errore di caricamento, viene stampato un messaggio con il motivo.
     *
     * @param merce la merce da caricare su uno stoccaggio compatibile
     */

    public void caricaMerceSuStoccaggioCompatibile(Merci merce) {
        for (Componente c : CompTotGIOCATORE) {
            if (c instanceof Stoccaggio) {
                Stoccaggio s = (Stoccaggio) c;

                try {
                    if (s.getColoreStoccaggio() == Colore.ROSSO || 
                       (s.getColoreStoccaggio() == Colore.BLU && merce.getColore() != Colore.ROSSO)) {

                        if (s.getSpaziLiberi() > 0) {
                            s.addMerci(merce);  
                            merciTorGiocatore.add(merce); 
                            System.out.println(" Merce " + merce.getColore() + " caricata con successo.");
                            return; 
                        }
                    }

                } catch (StoccaggioException e) {
                    System.out.println("Errore nel caricamento merce " + merce.getColore() + ": " + e.getMessage());
                }
            }
        }

        System.out.println(" Nessuno stoccaggio compatibile disponibile per la merce " + merce.getColore());
    }
    /**
     * Aggiunge una lista di merci al giocatore, caricandole su stoccaggi compatibili.
     * <p>
     * Per ogni merce nella lista, viene invocato il metodo
     * {@code caricaMerceSuStoccaggioCompatibile(Merci)}.
     *
     * @param ricompensa la lista di merci da aggiungere
     */
    
    public void aggiungiMerce(List<Merci> ricompensa) {
        for (Merci m : ricompensa) {
            caricaMerceSuStoccaggioCompatibile(m); // usa già il metodo sopra
        }
    }
    /**
     * Verifica se tutte le merci specificate possono essere accettate dal giocatore,
     * in base agli stoccaggi attualmente disponibili.
     * <p>
     * Una merce può essere accettata se esiste almeno uno stoccaggio compatibile
     * (colore corretto e almeno uno spazio libero).
     * <p>
     * Se anche una sola merce non trova uno stoccaggio compatibile,
     * il metodo restituisce {@code false}.
     *
     * @param merci la lista di merci da verificare
     * @return {@code true} se tutte le merci possono essere accettate, altrimenti {@code false}
     */
    
    public boolean puoAccettareMerci(List<Merci> merci) {
        for (Merci merce : merci) {
            boolean accettata = false;
            for (Componente c : CompTotGIOCATORE) {
                if (c instanceof Stoccaggio) {
                    Stoccaggio s = (Stoccaggio) c;
                    if ((s.getColoreStoccaggio() == Colore.ROSSO ||
                        (s.getColoreStoccaggio() == Colore.BLU && merce.getColore() != Colore.ROSSO)) &&
                        s.getSpaziLiberi() > 0) {
                        accettata = true;
                        break;
                    }
                }
            }
            if (!accettata) return false; // anche una sola merce non accettabile = fallisce tutto
        }
        return true;
    }
    
    /**
     * Rimuove una merce dallo stoccaggio del giocatore, se presente.
     * Rimuove anche dalla lista `merciTorGiocatore`.
     *
     * @param merce la merce da rimuovere
     */
    public void rimuoviMerce(Merci merce) {
        for (Componente c : CompTotGIOCATORE) {
            if (c instanceof Stoccaggio) {
                Stoccaggio s = (Stoccaggio) c;
                if (s.rimuoviMerci(merce)) {  // Rimuove anche dalla struttura interna dello stoccaggio
                    merciTorGiocatore.remove(merce);  // Rimuove dalla lista del giocatore
                    System.out.println("❌ Merce " + merce.getColore() + " rimossa.");
                    return;
                }
            }
        }
        System.out.println(" Merce " + merce.getColore() + " non trovata negli stoccaggi.");
    }
    
    //=======================================================================================  
   
    public int getConnettoriEsposti() {
        return connettoriEsposti;
    }

    public void setConnettoriEsposti(int connettoriEsposti) {
        this.connettoriEsposti = connettoriEsposti;
    }

    public int getCrediti() {
        return crediti;
    }

    public void setCrediti(int crediti) {
        this.crediti = crediti;
    }

    public int getEnergia() {
        return energia;
    }

    public void setEnergia(int energia) {
        this.energia = energia;
    }
    
    public int getPosizioneSullaPlancia() {
        return posizioneSullaPlancia;
    }

    public void setPosizioneSullaPlancia(int posizioneSullaPlancia) {
        this.posizioneSullaPlancia = posizioneSullaPlancia;
    }

    public Colore getColore() {
        return colore;
    }

    public void setColore(Colore colore) {
        this.colore = colore;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public float calcolaPotenzaFuoco() {
        return potenza;
    }

    public List<Integer> getEnergieTot() {
        return new ArrayList<>(this.EnergieTot);
    }

    public void setEnergieTot(List<Integer> energieTot) {
        this.EnergieTot = energieTot;
    }

    public Plancia getPlancia() {
        return plancia;
    }

    public void setPlancia(Plancia plancia) {
        this.plancia = plancia;
    }

    public List<Componente> getCompTotGIOCATORE() {
        return new ArrayList<>(this.CompTotGIOCATORE);
    }

    public void setCompTotGIOCATORE(List<Componente> compTotGIOCATORE) {
        this.CompTotGIOCATORE = compTotGIOCATORE;
    }


	public void setPotenzaMotore(int i) {
		// TODO Auto-generated method stub
		
	}

	public List<Merci> getMerciTotGiocatore() {
		return new ArrayList<>(this.merciTorGiocatore);
	}

	public void setMerciTotGiocatore(List<Merci> merciTorGiocatore) {
		this.merciTorGiocatore = merciTorGiocatore;
	}

	public int getUmani() {
		return umani;
	}

	public void setUmani(int umani) {
		this.umani = umani;
	}
    
	public void setPlanciaVolo(PlanciaVolo planciaVolo) {
	    this.planciaVolo = planciaVolo;
	}
	
    public int getGiorniDiVolo() {
        return giorniDiVolo;
    }

    public void setGiorniDiVolo(int giorniDiVolo) {
        this.giorniDiVolo = giorniDiVolo;
    }



}

