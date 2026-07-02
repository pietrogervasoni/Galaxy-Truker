package risorse;

/**
 * Rappresenta una riserva di energia gestita nel gioco.
 * 
 * Consente di monitorare l'energia disponibile, ricaricarla e consumarla.
 * La quantità di energia non può mai essere negativa.
 */
public class RiservaEnergia {
    
    private int energiaDisponibile;

    /**
     * Costruisce una riserva di energia con un valore iniziale specificato.
     * 
     * @param energiaIniziale la quantità iniziale di energia disponibile; deve essere non negativa
     * @throws IllegalArgumentException se l'energia iniziale è negativa
     */
    public RiservaEnergia(int energiaIniziale) {
        if (energiaIniziale < 0) {
            throw new IllegalArgumentException("L'energia iniziale non può essere negativa.");
        }
        this.energiaDisponibile = energiaIniziale;
    }

    /**
     * Restituisce la quantità di energia attualmente disponibile.
     * 
     * @return energia disponibile
     */
    public int getEnergiaDisponibile() {
        return energiaDisponibile;
    }

    /**
     * Aggiunge energia alla riserva.
     * 
     * @param quantita la quantità di energia da ricaricare; deve essere positiva
     * @throws IllegalArgumentException se la quantità è zero o negativa
     */
    public void ricarica(int quantita) {
        if (quantita <= 0) {
            throw new IllegalArgumentException("La quantità da ricaricare deve essere positiva.");
        }
        energiaDisponibile += quantita;
    }

    /**
     * Consuma una quantità specifica di energia se disponibile.
     * 
     * @param quantita la quantità di energia da consumare; deve essere positiva
     * @return true se l'energia è stata consumata con successo, false se non sufficiente energia disponibile
     * @throws IllegalArgumentException se la quantità è zero o negativa
     */
    public boolean consuma(int quantita) {
        if (quantita <= 0) {
            throw new IllegalArgumentException("La quantità da consumare deve essere positiva.");
        }

        if (energiaDisponibile >= quantita) {
            energiaDisponibile -= quantita;
            return true;
        }

        return false; // Energia insufficiente
    }

    /**
     * Restituisce una rappresentazione testuale dello stato della riserva di energia.
     * 
     * @return stringa che indica l'energia disponibile
     */
    @Override
    public String toString() {
        return "Energia disponibile: " + energiaDisponibile;
    }
}
