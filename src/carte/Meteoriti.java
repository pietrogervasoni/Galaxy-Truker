package carte;

import java.util.List;
import java.util.Random;

import componenti.Cannone;
import componenti.Componente;
import componenti.Scudo;
import gioco.Giocatore;
import gioco.Gioco;
import nave.Casella;
import nave.Plancia;
import risorse.Meteorite;
import risorse.Risorsa;
import componenti.Direzione;
import nave.Spazio;

/**
 * Carta "Meteoriti", rappresenta una pioggia di meteoriti che colpisce le navi
 * dei giocatori. Ogni meteorite può distruggere componenti, a meno che non vengano
 * bloccati da scudi o cannoni, a seconda della dimensione e direzione.
 */
public class Meteoriti extends Carta {

    /**
     * Generatore casuale usato per scegliere le colonne da colpire.
     */
    private Random random;

    /**
     * Costruttore della carta Meteoriti.
     *
     * @param nome        Il nome della carta.
     * @param meteoriti5  Lista di risorse, che devono essere meteoriti.
     */
    public Meteoriti(String nome, List<Risorsa> meteoriti5) {
        super(nome, meteoriti5);
        this.random = new Random();
    }

    /**
     * Applica l'effetto di un singolo meteorite su un giocatore.
     * Valuta la posizione del colpo, la dimensione del meteorite e
     * la direzione da cui proviene. Rimuove il componente se non protetto.
     *
     * @param g          Il giocatore bersaglio.
     * @param colonna    La colonna della plancia da colpire.
     * @param grandezza  La dimensione del meteorite (1 = piccolo, 2 = grande).
     * @param direzione  La direzione da cui arriva il meteorite.
     */
    private void applicaEffettoMeteorite(Giocatore g, int colonna, int grandezza, Direzione direzione) {
        Plancia plancia = g.getPlancia();
        Casella[][] griglia = plancia.getGriglia();

        int x = colonna;
        int y;

        if (direzione == Direzione.NORD) {
            y = 0;
        } else if (direzione == Direzione.SUD) {
            y = 4;
        } else {
            y = 2;
        }

        if (x < 0 || x >= 7 || y < 0 || y >= 5) {
            System.out.println("Colpo fuori dalla plancia [" + x + "," + y + "]");
            return;
        }

        Casella bersaglio = griglia[y][x];

        if (bersaglio.isCeSuUnPezzo() != Spazio.Occupato) {
            System.out.println(" Nessun componente colpito in [" + (y + 5) + "," + (x + 4) + "]. Pericolo scampato.");
            return;
        }

        Componente comp = bersaglio.getComponente();

        if (comp == null) {
            System.out.println("Casella vuota in [" + (y + 5) + "," + (x + 4) + "]. Meteorite non ha colpito nulla.");
            return;
        }

        if (grandezza == 2) { // Meteorite grande
            if (comp instanceof Cannone) {
                Cannone cannone = (Cannone) comp;
                if (cannone.getDirezione() == direzione) {
                    System.out.println(" Il cannone ha distrutto il meteorite grande!");
                    return;
                }
            }

            // Se è uno stoccaggio, perdi le merci
            if (comp instanceof componenti.Stoccaggio) {
                componenti.Stoccaggio stoccaggio = (componenti.Stoccaggio) comp;
                for (risorse.Merci m : stoccaggio.getMerciPresenti()) {
                    if (m != null) {
                        System.out.println("Merce persa nello stoccaggio: " + m.getColore());
                    }
                }
            }

            plancia.rimuoviComponente(comp);
            System.out.println("Meteorite grande ha distrutto " + comp.getClass().getSimpleName() +
                    " in [" + (y + 5) + "," + (x + 4) + "]");
        }

        if (grandezza == 1) { // Meteorite piccolo
            if (comp instanceof Scudo) {
                Scudo scudo = (Scudo) comp;
                if (scudo.protegge(direzione, g)) {
                    System.out.println("Scudo ha bloccato il meteorite piccolo!");
                    return;
                }
            }

            // Se è uno stoccaggio, perdi le merci
            if (comp instanceof componenti.Stoccaggio) {
                componenti.Stoccaggio stoccaggio = (componenti.Stoccaggio) comp;
                for (risorse.Merci m : stoccaggio.getMerciPresenti()) {
                    if (m != null) {
                        System.out.println("Merce persa nello stoccaggio: " + m.getColore());
                    }
                }
            }

            plancia.rimuoviComponente(comp);
            System.out.println("Meteorite piccolo ha distrutto " + comp.getClass().getSimpleName() +
                    " in [" + (y + 5) + "," + (x + 4) + "]");
        }
    }


    /**
     * Applica l'effetto della carta su tutti i giocatori, secondo l'ordine di rotta.
     * Ogni meteorite viene generato casualmente e applicato alla nave del giocatore.
     *
     * @param gioco Il gioco corrente.
     */
    @Override
    public void effetto(Gioco gioco) {

        List<Giocatore> provvisoria = gioco.getGiocatorixOrdineDiRotta(gioco.getPl());
        System.out.println("Inizia la pioggia di meteoriti!");

        List<Risorsa> prov = getRisorseTot();
        for (Giocatore g : provvisoria) {
            System.out.println("Nave di " + g.getNome());

            for (Risorsa r : prov) {
                if (r instanceof Meteorite) {
                    Meteorite m = (Meteorite) r;

                    int colonna = random.nextInt(7); // tra 0 e 6
                    System.out.println("Meteorite (dim=" + m.getGrandezza() + ") da " + m.getDirezione() +
                            " colpisce colonna " + colonna);

                    applicaEffettoMeteorite(g, colonna, m.getGrandezza(), m.getDirezione());
                }
            }
        }

    }

    /**
     * Restituisce una descrizione testuale della carta Meteoriti, elencando
     * i meteoriti che colpiranno le navi e le loro caratteristiche.
     *
     * @return Una stringa con la descrizione della carta.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Carta Avventura: ").append(getNome()).append("\n");
        sb.append("Una pioggia di meteoriti è in arrivo!\n");
        sb.append("I seguenti meteoriti colpiranno le navi:\n");

        int count = 1;
        for (Risorsa r : getRisorseTot()) {
            if (r instanceof Meteorite) {
                Meteorite m = (Meteorite) r;
                String tipo = (m.getGrandezza() == 2) ? "grande" : "piccolo";
                sb.append("  ").append(count++).append(". Meteorite ").append(tipo)
                  .append(" da ").append(m.getDirezione()).append("\n");
            }
        }

        return sb.toString();
    }
}
