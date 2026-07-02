package componenti;

import Eccezioni.StoccaggioException;
import risorse.Merci;
/**
 * Rappresenta un modulo di stoccaggio nel gioco Galaxy Trucker.
 * Lo stoccaggio può contenere fino a due merci e può essere soggetto a vincoli di colore.
 */

public class Stoccaggio extends Componente {
	/**
     * Array che rappresenta le merci attualmente contenute nello stoccaggio.
     * Può contenere al massimo due merci.
     */
	
    private final Merci[] contenuto = new Merci[2];
    
    /**
     * Colore associato a questo stoccaggio. Alcuni colori possono limitare le merci ammissibili.
     */
    
    private final Colore coloreStoccaggio;
    /**
     * Costruttore della classe {@code Stoccaggio}.
     *
     * @param colore      il colore dello stoccaggio, che può influenzare le regole di inserimento merci
     * @param connettori  array di interi che rappresentano i connettori del componente
     * @param doppio      indica se lo stoccaggio è doppio o singolo
     */

    public Stoccaggio(Colore colore, int[] connettori, boolean doppio) {
        super(connettori, doppio);
        this.coloreStoccaggio = colore;
    }
    /**
     * Aggiunge una merce allo stoccaggio.
     *
     * @param m la merce da aggiungere
     * @throws StoccaggioException se lo stoccaggio è pieno oppure se la merce viola le regole di colore
     */

    public void addMerci(Merci m) throws StoccaggioException {
        if (coloreStoccaggio == Colore.BLU && m.getColore() == Colore.ROSSO) {
            throw new StoccaggioException("Uno stoccaggio BLU non può contenere merci ROSSE.");
        }

        for (int i = 0; i < contenuto.length; i++) {
            if (contenuto[i] == null) {
                contenuto[i] = m;
                return;
            }
        }

        throw new StoccaggioException("Lo stoccaggio è pieno.");
    }
    /**
     * Restituisce le merci attualmente presenti nello stoccaggio.
     * Viene restituita una copia difensiva per evitare modifiche esterne.
     *
     * @return un array di merci presenti
     */

    public Merci[] getMerciPresenti() {
        return contenuto.clone(); // copia difensiva
    }
    /**
     * Restituisce il numero di spazi liberi all'interno dello stoccaggio.
     *
     * @return il numero di spazi liberi (0, 1 o 2)
     */

    public int getSpaziLiberi() {
        int liberi = 0;
        for (Merci m : contenuto) {
            if (m == null) liberi++;
        }
        return liberi;
    }
    /**
     * Restituisce il colore dello stoccaggio.
     *
     * @return il colore associato allo stoccaggio
     */

    public Colore getColoreStoccaggio() {
        return coloreStoccaggio;
    }
    
    /**
     * Rimuove una merce specifica dallo stoccaggio, se presente.
     *
     * @param merce la merce da rimuovere
     * @return true se la merce è stata rimossa, false altrimenti
     */
    public boolean rimuoviMerci(Merci merce) {
        for (int i = 0; i < contenuto.length; i++) {
            if (contenuto[i] != null && contenuto[i].equals(merce)) {
                contenuto[i] = null;
                return true;
            }
        }
        return false;
    }
    /**
     * Restituisce una rappresentazione testuale dello stoccaggio, 
     * includendo se è doppio/singolo, colore e numero di merci presenti.
     *
     * @return stringa descrittiva dello stoccaggio
     */
    
    @Override
    public String toString() {
        int pieni = 2 - getSpaziLiberi();
        String tipo;

        if (isDoppio()) {
            tipo = "(doppio)";
        } else {
            tipo = "(singolo)";
        }

        return "Stoccaggio " + tipo +
               " | Colore: " + coloreStoccaggio +
               " | Merci presenti: " + pieni + "/2";
    }
}