package componenti;
 
 import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import componenti.Scudo;
/**
 * La classe ScatolaComponenti rappresenta una collezione di tutti i possibili
 * componenti disponibili nel gioco. Ogni componente (motore, cannone, scudo, ecc.)
 * è inizializzato e mescolato casualmente all'interno di una lista.
 */
 
 public class ScatolaComponenti {
 	private List<Componente> componentiTot;
 	/**
     * Costruttore della scatola componenti. Inizializza e mescola i componenti.
     */
 
 	public ScatolaComponenti() {
 		inizializzazioneComponenti();
 	}
 	 /**
     * Inizializza la lista dei componenti con tutti i tipi disponibili nel gioco.
     * I valori numerici nei connettori sono usati come segue:
     * <ul>
     *     <li>6 = scudo</li>
     *     <li>7 = motore (Y singolo, YY doppio)</li>
     *     <li>8 = cannone (Z singolo, ZZ doppio)</li>
     *     <li>0-3 = livello di connettività</li>
     * </ul>
     * Al termine, la lista viene mescolata casualmente.
     */
 
 	public void inizializzazioneComponenti() {
 	    componentiTot = new ArrayList<>();
 	    
 	    // dove punta il cannone e il motore  non ci sono connettori i numeri 0 1 2 3 sono riservati ai numeri di connettori da stampare 
 	    // con 6 indico lo scudo ///
 	    // con 7 indico la presenza si un motore in quella direzione Y singolo YY doppio
 	    // con 8 indico la presenza di un cannone in quella direzione Z singolo ZZ doppio
 	    
 	   // Motori
 	   componentiTot.add(new Motore(new int[] {1, 7, 1, 2}, false, Direzione.NORD));
 	   componentiTot.add(new Motore(new int[] {3, 1, 7, 1}, false, Direzione.EST));
 	   componentiTot.add(new Motore(new int[] {7, 1, 1, 1}, true, Direzione.OVEST));
 	   componentiTot.add(new Motore(new int[] {1, 7, 0, 2}, false, Direzione.NORD));
 	   componentiTot.add(new Motore(new int[] {3, 1, 7, 1}, false, Direzione.EST));
 	   componentiTot.add(new Motore(new int[] {7, 2, 1, 1}, true, Direzione.OVEST));
 	   componentiTot.add(new Motore(new int[] {1, 1, 1, 7}, true, Direzione.SUD));
 	   componentiTot.add(new Motore(new int[] {2, 7, 1, 3}, false, Direzione.NORD));
 	   componentiTot.add(new Motore(new int[] {2, 1, 7, 1}, true, Direzione.EST));
 	   componentiTot.add(new Motore(new int[] {0, 2, 7, 1}, false, Direzione.EST));
 	   componentiTot.add(new Motore(new int[] {1, 0, 2, 7}, true, Direzione.SUD));
 	   componentiTot.add(new Motore(new int[] {2, 1, 7, 1}, false, Direzione.EST));
 	   componentiTot.add(new Motore(new int[] {2, 7, 1, 2}, false, Direzione.NORD));
 	   componentiTot.add(new Motore(new int[] {1, 7, 1, 2}, false, Direzione.NORD));
	   componentiTot.add(new Motore(new int[] {3, 1, 7, 1}, false, Direzione.EST));
	   componentiTot.add(new Motore(new int[] {7, 1, 1, 1}, true, Direzione.OVEST));
	   componentiTot.add(new Motore(new int[] {1, 7, 0, 2}, false, Direzione.NORD));
	   componentiTot.add(new Motore(new int[] {3, 1, 7, 1}, false, Direzione.EST));
	   componentiTot.add(new Motore(new int[] {7, 2, 1, 1}, true, Direzione.OVEST));
	   componentiTot.add(new Motore(new int[] {1, 1, 1, 7}, true, Direzione.SUD));
	   componentiTot.add(new Motore(new int[] {2, 7, 1, 3}, false, Direzione.NORD));
	   componentiTot.add(new Motore(new int[] {2, 1, 7, 1}, true, Direzione.EST));
	   componentiTot.add(new Motore(new int[] {0, 2, 7, 1}, false, Direzione.EST));
	   componentiTot.add(new Motore(new int[] {1, 0, 2, 7}, true, Direzione.SUD));
	   componentiTot.add(new Motore(new int[] {2, 1, 7, 1}, false, Direzione.EST));
	   componentiTot.add(new Motore(new int[] {2, 7, 1, 2}, false, Direzione.NORD));

 	   // Abitazioni
 	   componentiTot.add(new Abitazione(new int[] {1, 2, 2, 0}, false));
 	   componentiTot.add(new Abitazione(new int[] {1, 1, 1, 1}, false));
 	   componentiTot.add(new Abitazione(new int[] {1, 2, 2, 0}, false));
 	   componentiTot.add(new Abitazione(new int[] {1, 1, 1, 1}, false));
 	   componentiTot.add(new Abitazione(new int[] {2, 2, 1, 1}, false));
 	   componentiTot.add(new Abitazione(new int[] {0, 1, 2, 1}, false));
 	   componentiTot.add(new Abitazione(new int[] {2, 2, 1, 1}, false));
 	   componentiTot.add(new Abitazione(new int[] {1, 0, 1, 2}, false));
 	   componentiTot.add(new Abitazione(new int[] {1, 2, 2, 0}, false));
	   componentiTot.add(new Abitazione(new int[] {1, 1, 1, 1}, false));
	   componentiTot.add(new Abitazione(new int[] {1, 2, 2, 0}, false));
	   componentiTot.add(new Abitazione(new int[] {1, 1, 1, 1}, false));
	   componentiTot.add(new Abitazione(new int[] {2, 2, 1, 1}, false));
	   componentiTot.add(new Abitazione(new int[] {0, 1, 2, 1}, false));
	   componentiTot.add(new Abitazione(new int[] {2, 2, 1, 1}, false));
	   componentiTot.add(new Abitazione(new int[] {1, 0, 1, 2}, false));

 	   // Cannoni
 	   componentiTot.add(new Cannone(new int[] {1, 8, 1, 3}, true, Direzione.NORD));
 	   componentiTot.add(new Cannone(new int[] {8, 2, 2, 3}, false, Direzione.OVEST));
 	   componentiTot.add(new Cannone(new int[] {1, 8, 0, 3}, true, Direzione.NORD));
 	   componentiTot.add(new Cannone(new int[] {8, 2, 1, 1}, false, Direzione.OVEST));
 	   componentiTot.add(new Cannone(new int[] {2, 1, 8, 1}, false, Direzione.EST));
 	   componentiTot.add(new Cannone(new int[] {1, 1, 3, 8}, true, Direzione.SUD));
 	   componentiTot.add(new Cannone(new int[] {0, 2, 8, 1}, false, Direzione.EST));
 	   componentiTot.add(new Cannone(new int[] {1, 1, 1, 8}, true, Direzione.SUD));
 	   componentiTot.add(new Cannone(new int[] {8, 2, 3, 0}, false, Direzione.OVEST));
 	   componentiTot.add(new Cannone(new int[] {1, 8, 2, 0}, true, Direzione.NORD));
 	   componentiTot.add(new Cannone(new int[] {1, 8, 1, 3}, true, Direzione.NORD));
	   componentiTot.add(new Cannone(new int[] {8, 2, 2, 3}, false, Direzione.OVEST));
	   componentiTot.add(new Cannone(new int[] {1, 8, 0, 3}, true, Direzione.NORD));
	   componentiTot.add(new Cannone(new int[] {8, 2, 1, 1}, false, Direzione.OVEST));
	   componentiTot.add(new Cannone(new int[] {2, 1, 8, 1}, false, Direzione.EST));
	   componentiTot.add(new Cannone(new int[] {1, 1, 3, 8}, true, Direzione.SUD));
	   componentiTot.add(new Cannone(new int[] {0, 2, 8, 1}, false, Direzione.EST));
	   componentiTot.add(new Cannone(new int[] {1, 1, 1, 8}, true, Direzione.SUD));
	   componentiTot.add(new Cannone(new int[] {8, 2, 3, 0}, false, Direzione.OVEST));
	   componentiTot.add(new Cannone(new int[] {1, 8, 2, 0}, true, Direzione.NORD));

 	   // Scudi
 	   componentiTot.add(new Scudo(new int[] {6, 6, 0, 3}, false));
 	   componentiTot.add(new Scudo(new int[] {1, 2, 6, 6}, false));
 	   componentiTot.add(new Scudo(new int[] {6, 6, 1, 1}, false));
 	   componentiTot.add(new Scudo(new int[] {2, 2, 6, 6}, false));
 	   componentiTot.add(new Scudo(new int[] {6, 6, 1, 1}, false));
 	   componentiTot.add(new Scudo(new int[] {2, 6, 6, 0}, false));
 	   componentiTot.add(new Scudo(new int[] {1, 0, 6, 6}, false));
 	   componentiTot.add(new Scudo(new int[] {6, 6, 2, 2}, false));
 	   componentiTot.add(new Scudo(new int[] {6, 6, 0, 3}, false));
	   componentiTot.add(new Scudo(new int[] {1, 2, 6, 6}, false));
	   componentiTot.add(new Scudo(new int[] {6, 6, 1, 1}, false));
	   componentiTot.add(new Scudo(new int[] {2, 2, 6, 6}, false));
	   componentiTot.add(new Scudo(new int[] {6, 6, 1, 1}, false));
	   componentiTot.add(new Scudo(new int[] {2, 6, 6, 0}, false));
	   componentiTot.add(new Scudo(new int[] {1, 0, 6, 6}, false));
	   componentiTot.add(new Scudo(new int[] {6, 6, 2, 2}, false));
 	   
 	   // Connettori
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
	   componentiTot.add(new Connettore(new int[] {3, 3, 3, 3}, false));
 	   
 	   // Batterie
 	   componentiTot.add(new Batteria(new int[] {1, 3, 2, 0}, false));
 	   componentiTot.add(new Batteria(new int[] {1, 1, 2, 3}, false));
 	   componentiTot.add(new Batteria(new int[] {0, 2, 0, 3}, true));
 	   componentiTot.add(new Batteria(new int[] {1, 3, 2, 0}, false));
 	   componentiTot.add(new Batteria(new int[] {1, 1, 2, 3}, false));
 	   componentiTot.add(new Batteria(new int[] {0, 2, 0, 3}, true));
 	   componentiTot.add(new Batteria(new int[] {2, 1, 1, 3}, false));
 	   componentiTot.add(new Batteria(new int[] {1, 2, 3, 0}, false));
 	   componentiTot.add(new Batteria(new int[] {2, 1, 0, 3}, true));
 	   componentiTot.add(new Batteria(new int[] {1, 3, 2, 0}, false));
	   componentiTot.add(new Batteria(new int[] {1, 1, 2, 3}, false));
	   componentiTot.add(new Batteria(new int[] {0, 2, 0, 3}, true));
	   componentiTot.add(new Batteria(new int[] {1, 3, 2, 0}, true));
	   componentiTot.add(new Batteria(new int[] {1, 1, 2, 3}, false));
	   componentiTot.add(new Batteria(new int[] {0, 2, 0, 3}, true));
	   componentiTot.add(new Batteria(new int[] {2, 1, 1, 3}, false));
	   componentiTot.add(new Batteria(new int[] {1, 2, 3, 0}, false));
	   componentiTot.add(new Batteria(new int[] {2, 1, 0, 3}, true));

 	   // Stoccaggio
 	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 2, 2, 0}, false));
 	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {1, 1, 1, 1}, false));
 	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 2, 2, 0}, false));
 	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {1, 1, 1, 1}, false));
 	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {2, 2, 0, 1}, false));
 	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 0, 2, 2}, false));
 	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 2, 0, 2}, false));
 	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {0, 1, 2, 2}, false));
 	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 2, 2, 0}, false));
	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {1, 1, 1, 1}, false));
	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 2, 2, 0}, false));
	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {1, 1, 1, 1}, false));
	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {2, 2, 0, 1}, false));
	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 0, 2, 2}, false));
	   componentiTot.add(new Stoccaggio(Colore.ROSSO, new int[] {1, 2, 0, 2}, false));
	   componentiTot.add(new Stoccaggio(Colore.BLU, new int[] {0, 1, 2, 2}, false));
 	    
 	    Collections.shuffle(componentiTot); // mescola casualmente i pezzi
 	}
 	/**
     * Stampa a console tutti i componenti presenti nella scatola.
     */
 	public void stampaCtot() {
 		for(Componente a: componentiTot) {
 			System.out.println(a.toString());
 		}
 	}
 	/**
     * Estrae e rimuove un componente dalla scatola.
     * @return il primo componente disponibile oppure null se la scatola è vuota.
     */
 	
 	public Componente estraiUnComponente() {
 	    if (!componentiTot.isEmpty()) {
 	        return componentiTot.remove(0); // Questo dovra diventare aggiungi alla lista componenti scartati
 	    }
 	    if (!componentiTot.isEmpty()) {
 	        Componente temp = componentiTot.get(0);
 	        return temp; 
 	    } else {
 	        return null;
 	    }
 	}
 	/**
     * Stampa a console una rappresentazione visuale di un singolo componente.
     * @param c il componente da stampare
     */
 	
 	public static void stampaComponenteSingolo(Componente c) {
 	    int[] connettori = c.getConnettori();
 	    char[][] chars = new char[5][6]; // 5 righe × 6 colonne

 	    // Inizializza griglia vuota
 	    for (int i = 0; i < 5; i++)
 	        for (int j = 0; j < 6; j++)
 	            chars[i][j] = ' ';

 	    String simboloFinale = null;
 	    char simbolo;

 	    if (c instanceof componenti.Abitazione || c instanceof componenti.AbitazioneCentrale) {
 	        simbolo = 'H';
 	    } else if (c instanceof componenti.Cannone) {
 	        simbolo = 'C';
 	    } else if (c instanceof componenti.Motore) {
 	        simbolo = 'M';
 	    } else if (c instanceof componenti.Scudo) {
 	        simbolo = 'S';
 	    } else if (c instanceof componenti.Batteria) {
 	        simbolo = 'B';
 	    } else if (c instanceof componenti.Connettore) {
 	        simbolo = 'X';
 	    } else if (c instanceof componenti.Stoccaggio) {
 	        Stoccaggio s = (Stoccaggio) c;
 	        Colore coloreStoccaggio = s.getColoreStoccaggio();
 	        if (coloreStoccaggio == Colore.ROSSO) {
 	            simboloFinale = "TR";
 	        } else if (coloreStoccaggio == Colore.BLU) {
 	            simboloFinale = "TB";
 	        } else {
 	            simboloFinale = "T ";
 	        }
 	        simbolo = 'T'; 
 	    } else {
 	        simbolo = '?';
 	    }

 	    if (simboloFinale == null) {
 	        if (c.isDoppio()) {
 	            simboloFinale = simbolo + "2";
 	        } else {
 	            simboloFinale = simbolo + " ";
 	        }
 	    }

 	    chars[2][2] = simboloFinale.charAt(0);
 	    chars[2][3] = simboloFinale.charAt(1);

 	    for (int dir = 0; dir < 4; dir++) {
 	        int conn = connettori[dir];
 	        switch (dir) {
 	            case 0: // Ovest
 	                if (conn == 6) {
 	                    chars[1][0] = chars[2][0] = chars[3][0] = '/';
 	                } else if (conn == 7) {
 	                    chars[1][0] = chars[2][0] = chars[3][0] = 'Y';
 	                } else if (conn == 8) {
 	                    chars[1][0] = chars[2][0] = chars[3][0] = 'Z';
 	                } else {
 	                    if (conn >= 1) chars[2][0] = '@';
 	                    if (conn >= 2) chars[1][0] = '@';
 	                    if (conn >= 3) chars[3][0] = '@';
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
 	                    if (conn >= 1) chars[0][2] = '@';
 	                    if (conn >= 2) chars[0][1] = '@';
 	                    if (conn >= 3) chars[0][4] = '@';
 	                }
 	                break;
 	            case 2: // Est
 	                if (conn == 6) {
 	                    chars[1][5] = chars[2][5] = chars[3][5] = '/';
 	                } else if (conn == 7) {
 	                    chars[1][5] = chars[2][5] = chars[3][5] = 'Y';
 	                } else if (conn == 8) {
 	                    chars[1][5] = chars[2][5] = chars[3][5] = 'Z';
 	                } else {
 	                    if (conn >= 1) chars[2][5] = '@';
 	                    if (conn >= 2) chars[1][5] = '@';
 	                    if (conn >= 3) chars[3][5] = '@';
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
 	                    if (conn >= 1) chars[4][2] = '@';
 	                    if (conn >= 2) chars[4][1] = '@';
 	                    if (conn >= 3) chars[4][4] = '@';
 	                }
 	                break;
 	        }
 	    }

 	    // Stampa finale
 	    for (int i = 0; i < 5; i++) {
 	        for (int j = 0; j < 6; j++) {
 	            System.out.print(chars[i][j]);
 	        }
 	        System.out.println();
 	    }
 	}

 	/**
     * Elimina il primo componente dalla lista.
     */
 	
 	public void eliminaComponente() {
 		componentiTot.remove(0);
 	}

	public boolean isEmpty() {
    	return componentiTot.isEmpty();
	}

 }
	