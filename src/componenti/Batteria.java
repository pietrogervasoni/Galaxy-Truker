package componenti;

/**
 * Rappresenta una batteria della nave spaziale 
 * Può essere singola o doppia a seconda del parametro fornito.
 * Estende {@link Componente}.
 */
public class Batteria extends Componente {

    /**
     * Costruisce una batteria con i connettori specificati e un eventuale stato doppio.
     *
     * @param connettori Array di interi che rappresentano i connettori nei quattro lati.
     * @param doppio     Indica se la batteria è un componente doppio.
     */
    public Batteria(int[] connettori, boolean doppio) {
        super(connettori, doppio);
    }

    /**
     * Restituisce una rappresentazione testuale della batteria, indicando se è doppia o singola.
     *
     * @return Una stringa descrittiva della batteria.
     */
    @Override
    public String toString() {
        return "Batteria (" + (doppio ? "doppia" : "singola") + ") - ";
    }
}

