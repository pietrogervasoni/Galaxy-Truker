package carte;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import gioco.Giocatore;
import gioco.Gioco;
import risorse.Crediti;
import risorse.Merci;
import risorse.Meteorite;
import risorse.Risorsa;

/**
 * Classe astratta che rappresenta una carta generica nel gioco.
 * Ogni carta ha un nome, un insieme di risorse associate, e può definire un effetto specifico.
 */
public abstract class Carta {

    private String nome;
    private List<Risorsa> risorseTot;   // Tutte le risorse associate alla carta (Merci, Crediti, Meteoriti, ecc.)
    private List<Merci> merciTot;       // Sottoinsieme di risorse di tipo Merci
    private List<Crediti> creditiTot;   // Sottoinsieme di risorse di tipo Crediti

    /**
     * Costruttore base per una carta.
     * 
     * @param nome        Il nome della carta.
     * @param risorseTot2 Le risorse totali associate alla carta.
     */
    public Carta(String nome, List<Risorsa> risorseTot2) {
        this.nome = nome;
        this.setRisorseTot(new ArrayList<>(risorseTot2));
    }

    /**
     * Metodo di utilità che estrae tutte le risorse di tipo Merci dalla lista generale
     * e le assegna al campo `merciTot`.
     * Deve essere chiamato esplicitamente dopo l'inizializzazione, se necessario.
     */
    public void merciTotCarta() {
        this.merciTot = new ArrayList<>();
        for (Risorsa r : this.getRisorseTot()) {
            if (r instanceof Merci) {
                this.merciTot.add((Merci) r);
            }
        }
    }

    /**
     * Restituisce il nome della carta.
     * 
     * @return Nome della carta.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Imposta il nome della carta.
     * 
     * @param nome Nuovo nome della carta.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Metodo astratto che deve essere implementato da ogni sottoclasse.
     * Definisce l'effetto specifico della carta quando viene attivata.
     * 
     * @param gioco Il contesto del gioco corrente.
     */
    public abstract void effetto(Gioco gioco);

    /**
     * Restituisce una rappresentazione testuale semplice della carta.
     */
    @Override
    public String toString() {
        return "Carta [nome=" + nome + "]";
    }

    /**
     * Restituisce la lista completa delle risorse associate alla carta.
     * 
     * @return Lista copia di risorse.
     */
    public List<Risorsa> getRisorseTot() {
        return new ArrayList<>(this.risorseTot);
    }

    /**
     * Imposta la lista delle risorse totali associate alla carta.
     * 
     * @param risorseTot Lista di risorse.
     */
    public void setRisorseTot(List<Risorsa> risorseTot) {
        this.risorseTot = risorseTot;
    }

    /**
     * Restituisce la lista di merci associate alla carta.
     * 
     * @return Lista di merci (può essere null se non inizializzata con merciTotCarta()).
     */
    public List<Merci> getMerciTot() {
        return merciTot;
    }

    /**
     * Imposta manualmente la lista di merci associate alla carta.
     * 
     * @param merciTot Lista di merci.
     */
    public void setMerciTot(List<Merci> merciTot) {
        this.merciTot = merciTot;
    }

    /**
     * Restituisce la lista di crediti associati alla carta.
     * 
     * @return Lista copia di crediti.
     */
    public List<Crediti> getCreditiTot() {
        return new ArrayList<>(this.creditiTot);
    }

    /**
     * Imposta la lista di crediti associati alla carta.
     * 
     * @param creditiTot Lista di crediti.
     */
    public void setCreditiTot(List<Crediti> creditiTot) {
        this.creditiTot = creditiTot;
    }

	public void effetto(Gioco gioco, Scanner sc) {
	}
}

