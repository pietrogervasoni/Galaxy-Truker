package gioco;

import java.util.Random;

/**
 * Classe che simula il lancio di due dadi a sei facce.
 * I risultati vengono salvati in variabili statiche accessibili tramite metodi getter.
 */
public class Dadi {
    
    /**
     * Valore ottenuto dal primo dado dopo il lancio.
     */
    private static int dado1;

    /**
     * Valore ottenuto dal secondo dado dopo il lancio.
     */
    private static int dado2;

    /**
     * Esegue il lancio di due dadi a sei facce e memorizza i risultati.
     *
     * @return la somma dei due dadi lanciati (valore compreso tra 2 e 12)
     */
    public int roll() {
        Random r = new Random();
        dado1 = r.nextInt(6) + 1;
        dado2 = r.nextInt(6) + 1;

        return dado1 + dado2;
    }

    /**
     * Restituisce il valore ottenuto dal primo dado nell'ultimo lancio.
     *
     * @return il valore del primo dado (1–6)
     */
    public int getDado1() {
        return dado1;
    }

    /**
     * Restituisce il valore ottenuto dal secondo dado nell'ultimo lancio.
     *
     * @return il valore del secondo dado (1–6)
     */
    public int getDado2() {
        return dado2;
    }
}
