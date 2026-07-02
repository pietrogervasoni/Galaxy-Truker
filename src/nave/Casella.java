package nave;

import componenti.Componente;

/**
 * Rappresenta una singola casella della plancia o della nave.
 * Ogni casella può contenere un {@link Componente} e ha una posizione (x, y).
 * Inoltre, tiene traccia dello stato dello spazio tramite l'enumerazione {@link Spazio}.
 */
public class Casella {

    /**
     * Indica lo stato dello spazio della casella (es. se è occupata da un pezzo, se è bloccata, ecc.).
     */
    private Spazio ceSuUnPezzo;

    /**
     * Il componente posizionato su questa casella, se presente.
     */
    private Componente componente;

    /**
     * Coordinata X della casella nella griglia.
     */
    private int x;

    /**
     * Coordinata Y della casella nella griglia.
     */
    private int y;

    /**
     * Costruttore della casella.
     *
     * @param ceSuUnPezzo stato dello spazio associato alla casella
     * @param x           coordinata X della casella
     * @param y           coordinata Y della casella
     */
    public Casella(Spazio ceSuUnPezzo, int x, int y) {
        this.ceSuUnPezzo = ceSuUnPezzo;
        this.componente = null;
        this.x = x;
        this.y = y;
    }

    /**
     * Restituisce lo stato dello spazio della casella.
     *
     * @return lo stato come {@link Spazio}
     */
    public Spazio isCeSuUnPezzo() {
        return ceSuUnPezzo;
    }

    /**
     * Imposta lo stato dello spazio della casella.
     *
     * @param ceSuUnPezzo il nuovo stato come {@link Spazio}
     */
    public void setCeSuUnPezzo(Spazio ceSuUnPezzo) {
        this.ceSuUnPezzo = ceSuUnPezzo;
    }

    /**
     * Restituisce il componente attualmente posizionato sulla casella.
     *
     * @return il {@link Componente} presente, oppure {@code null} se la casella è vuota
     */
    public Componente getComponente() {
        return componente;
    }

    /**
     * Imposta un nuovo componente sulla casella.
     *
     * @param componente il {@link Componente} da posizionare
     */
    public void setComponente(Componente componente) {
        this.componente = componente;
    }

    /**
     * Restituisce la coordinata X della casella.
     *
     * @return la coordinata X
     */
    public int getX() {
        return x;
    }

    /**
     * Imposta la coordinata X della casella.
     *
     * @param x la nuova coordinata X
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Restituisce la coordinata Y della casella.
     *
     * @return la coordinata Y
     */
    public int getY() {
        return y;
    }

    /**
     * Imposta la coordinata Y della casella.
     *
     * @param y la nuova coordinata Y
     */
    public void setY(int y) {
        this.y = y;
    }

}


