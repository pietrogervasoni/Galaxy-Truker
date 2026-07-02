package gioco;

import java.util.*;
import componenti.Colore;
import componenti.Componente;
import nave.PlanciaVolo;
public class Gioco {

	public List<Giocatore> giocatori = new ArrayList<>();
	private int n; // indica a partita siamo;
	private int[] posizioniIniziali;
	private HashMap<Componente, Giocatore> componentiScartati;	
	private PlanciaVolo pl;
	private Scanner scanner = new Scanner(System.in);

	/**
	 * Costruttore della classe Gioco.
	 * Inizializza la partita con valore n, la lista dei giocatori, la mappa dei componenti scartati
	 * e la plancia di volo.
	 *
	 * @param n identificatore o numero progressivo della partita
	 */
	public Gioco(int n) {
		this.setN(n);
		this.giocatori= new ArrayList<>();
		this.componentiScartati=new HashMap<>();
		this.setPl(new PlanciaVolo());
	}

	/**
	 * Permette l'aggiunta di un componente alla HashMap quando viene scartato da un giocatore.
	 *
	 * @param componente il componente scartato
	 * @param giocatore il giocatore che ha scartato il componente
	 */
	public void aggiungiCompScartato(Componente componente, Giocatore giocatore) {
    	componentiScartati.put(componente, giocatore);
	}

	/**
	 * Restituisce una copia della mappa dei componenti scartati.
	 *
	 * @return una HashMap che associa ogni componente scartato al relativo giocatore
	 */
	public HashMap<Componente, Giocatore> getComponentiScartati() {
    	return new HashMap<>(this.componentiScartati);
	}

	/**
	 * Verifica se un giocatore può ripescare un componente.
	 * Restituisce true se il giocatore che lo richiede è diverso da chi l'ha scartato.
	 *
	 * @param componente il componente che si vuole ripescare
	 * @param giocatore il giocatore che vuole ripescare
	 * @return true se può ripescare, false altrimenti
	 */
	public boolean puoRipescare(Componente componente, Giocatore giocatore) {
    	return !giocatore.equals(componentiScartati.get(componente));
	}

	/**
	 * Imposta manualmente la mappa dei componenti scartati.
	 *
	 * @param componentiScartati nuova mappa da impostare
	 */
	public void setComponentiScartati(HashMap<Componente, Giocatore> componentiScartati) {
		this.componentiScartati = componentiScartati;
	}

	/**
	 * Imposta la lista dei giocatori partecipanti.
	 *
	 * @param listaGiocatori lista dei giocatori
	 */
	public void setGiocatori(List<Giocatore> listaGiocatori) {
		giocatori = listaGiocatori;
	}

	/**
	 * Chiede in input il numero dei giocatori, compreso tra 2 e 4.
	 * In caso di input non valido, viene richiesto nuovamente.
	 * Dopo aver determinato il numero, chiede nome e colore per ciascun giocatore.
	 * Il colore scelto da un giocatore non può essere usato da un altro.
	 */
	public void inserimentoGiocatori() {
	    Scanner scanner = new Scanner(System.in);

	    int nGiocatori = 0;
	    while (true) {
	        System.out.println("Inserire il numero di giocatori (da 2 a 4):");
	        String input = scanner.nextLine().trim();

	        try {
	            nGiocatori = Integer.parseInt(input);
	            if (nGiocatori >= 2 && nGiocatori <= 4) {
	                break;
	            } else {
	                System.out.println(" Numero non valido. Inserisci un numero tra 2 e 4.");
	            }
	        } catch (NumberFormatException e) {
	            System.out.println("Input non valido. Inserisci un numero intero.");
	        }
	    }

	    Set<Colore> coloriScelti = new HashSet<>();

	    for (int i = 0; i < nGiocatori; i++) {
	        String nome;
	        do {
	            System.out.print("\nInserisci il nome del giocatore " + (i + 1) + ": ");
	            nome = scanner.nextLine().trim().replaceAll("\\s+", " ");
	            if (nome.isEmpty()) {
	                System.out.println("Il nome non può essere vuoto.");
	            }
	        } while (nome.isEmpty());

	        Colore colore = null;
	        boolean coloreValido = false;

	        while (!coloreValido) {
	            System.out.println("Colori disponibili:");
	            for (Colore c : Colore.values()) {
	                if (!coloriScelti.contains(c)) {
	                    System.out.println("- " + c);
	                }
	            }

	            System.out.print("Scegli il colore per " + nome + ": ");
	            String inputColore = scanner.nextLine().trim().replaceAll("\\s+", "").toUpperCase();

	            try {
	                colore = Colore.valueOf(inputColore);
	                if (coloriScelti.contains(colore)) {
	                    System.out.println("Colore già scelto da un altro giocatore. Riprova.");
	                } else {
	                    coloreValido = true;
	                }
	            } catch (IllegalArgumentException e) {
	                System.out.println("Colore non valido. Inserisci uno dei nomi esatti mostrati.");
	            }
	        }

	        coloriScelti.add(colore);
	        Giocatore g = new Giocatore(nome, colore);
	        giocatori.add(g);
	    }
	}

	/**
	 * Restituisce la lista dei giocatori ordinata per rotta,
	 * in ordine decrescente (quelli più avanti per primi).
	 *
	 * @param plancia la plancia di volo da cui leggere le posizioni
	 * @return lista ordinata dei giocatori
	 */
	public List<Giocatore> getGiocatorixOrdineDiRotta(PlanciaVolo plancia) {
	    List<Giocatore> copia = new ArrayList<>(giocatori); 

	    Collections.sort(copia, new Comparator<Giocatore>() {
	        @Override
	        public int compare(Giocatore g1, Giocatore g2) {
	            int pos1 = plancia.getPosizione(g1.getNome());
	            int pos2 = plancia.getPosizione(g2.getNome());

	            if (pos1 == -1 && pos2 == -1) return 0;
	            if (pos1 == -1) return 1;
	            if (pos2 == -1) return -1;

	            return Integer.compare(pos2, pos1); // decrescente: avanti prima
	        }
	    });

	    return copia;
	}

	/**
	 * Aggiorna la posizione dei giocatori sulla plancia in base ai giorni di volo.
	 */
	public void aggiornaPlanciaVoloDaGiorni() {
	    for (Giocatore g : giocatori) {
	        int posizioneDesiderata = g.getGiorniDiVolo();
	        pl.muoviGiocatore(g.getNome(), posizioneDesiderata - pl.getPosizione(g.getNome()));
	        g.setPosizioneSullaPlancia(posizioneDesiderata); // anche se forse già coerente
	    }
	}

	/**
	 * Restituisce la classifica finale dei giocatori.
	 * Ordinamento basato prima sui giri completati (più alto è meglio),
	 * poi sulla posizione sulla plancia (più avanti è meglio).
	 *
	 * @return lista ordinata dei giocatori in classifica finale
	 */
	public List<Giocatore> getClassificaFinale() {
	    List<Giocatore> classifica = new ArrayList<>(giocatori);

	    Comparator<Giocatore> comparatore = new Comparator<Giocatore>() {
	        @Override
	        public int compare(Giocatore g1, Giocatore g2) {
	            int giri1 = pl.getGiro(g1.getNome());
	            int giri2 = pl.getGiro(g2.getNome());
	            int pos1 = pl.getPosizione(g1.getNome());
	            int pos2 = pl.getPosizione(g2.getNome());

	            if (giri1 != giri2) {
	                return Integer.compare(giri2, giri1); 
	            }

	            return Integer.compare(pos2, pos1); 
	        }
	    };

	    classifica.sort(comparatore);

	    return classifica;
	}

	/**
	 * Restituisce la lista dei giocatori attualmente in partita.
	 *
	 * @return lista dei giocatori
	 */
	public List<Giocatore> getGiocatori() {
		return new ArrayList<>(this.giocatori);
	}

	/**
	 * Restituisce il numero identificativo della partita.
	 *
	 * @return valore di n
	 */
	public int getN() {
		return n;
	}

	/**
	 * Imposta il numero identificativo della partita.
	 *
	 * @param n nuovo valore di n
	 */
	public void setN(int n) {
		this.n = n;
	}

	/**
	 * Restituisce le posizioni iniziali dei giocatori.
	 *
	 * @return array delle posizioni iniziali
	 */
	public int[] getPosizioniIniziali() {
		return posizioniIniziali;
	}

	/**
	 * Imposta le posizioni iniziali dei giocatori.
	 *
	 * @param posizioniIniziali array delle nuove posizioni iniziali
	 */
	public void setPosizioniIniziali(int[] posizioniIniziali) {
		this.posizioniIniziali = posizioniIniziali;
	}

	/**
	 * Restituisce la plancia di volo della partita.
	 *
	 * @return plancia di volo
	 */
	public PlanciaVolo getPl() {
		return pl;
	}

	/**
	 * Imposta la plancia di volo della partita.
	 *
	 * @param pl nuova plancia di volo
	 */
	public void setPl(PlanciaVolo pl) {
		this.pl = pl;
	}

	/**
	 * Restituisce l’istanza dello scanner per input da tastiera.
	 *
	 * @return oggetto Scanner
	 */
	public Scanner getScanner() {
	    return this.scanner;
	}

	/**
	 * Imposta manualmente un nuovo Scanner (non implementato).
	 *
	 * @param scanner2 nuovo oggetto Scanner
	 */
	public void setScanner(Scanner scanner2) {
		// TODO Auto-generated method stub
	}

}

