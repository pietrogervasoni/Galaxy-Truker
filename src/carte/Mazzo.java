package carte;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import risorse.Crediti;
import risorse.Merci;
import risorse.Meteorite;
import risorse.Risorsa;
import componenti.Colore;
import componenti.Direzione;
import gioco.Giocatore;

/**
 * Classe che rappresenta un mazzo di carte nel gioco.
 * Il mazzo viene inizializzato con una combinazione di carte Stazione, Spazio, Eventi, Pirati, Pianeti, Meteoriti ecc.
 * Le carte vengono mischiate casualmente all'inizio della partita.
 */
public class Mazzo {

    private List<Carta> mazzoCasuale;

    /**
     * Costruttore del mazzo. Inizializza e mescola le carte.
     */
    public Mazzo() {
        inizializzaMazzo();    
    }

    /**
     * Estrae la prima carta dal mazzo (che è stato mescolato casualmente).
     * @return la carta estratta oppure null se il mazzo è vuoto.
     */
    public Carta estraiCarta() {
        if (!mazzoCasuale.isEmpty()) {
            return mazzoCasuale.remove(0);
        } else {
            System.out.println("Non ci sono più carte nel mazzo.");
            return null; 
        }
    }

    /**
     * Inizializza il mazzo con tutte le carte del gioco.
     * Ogni carta viene aggiunta manualmente con le sue risorse associate.
     * Al termine le carte vengono mescolate casualmente.
     */
    private void inizializzaMazzo() {
        mazzoCasuale = new ArrayList<>();

        
       

        // Carte Spazio (senza risorse)
        mazzoCasuale.add(new Spazio("Spazio Aperto 1", new ArrayList<>()));
        mazzoCasuale.add(new Spazio("Spazio Aperto 2", new ArrayList<>()));
        mazzoCasuale.add(new Spazio("Spazio Aperto 3", new ArrayList<>()));
        mazzoCasuale.add(new Spazio("Spazio Aperto 4", new ArrayList<>()));

        // Evento speciale: Polvere di Stella
        mazzoCasuale.add(new Polvere("Polvere di Stella", new ArrayList<>()));

        // Carte Pirati
        List<Risorsa> pirati1 = new ArrayList<>();
        pirati1.add(new Merci(Colore.ROSSO, 4));
        pirati1.add(new Merci(Colore.GIALLO, 2));
        mazzoCasuale.add(new Pirati("Pirati 1", pirati1));

        List<Risorsa> pirati2 = new ArrayList<>();
        pirati2.add(new Merci(Colore.VERDE, 3));
        pirati2.add(new Merci(Colore.GIALLO, 2));
        pirati2.add(new Merci(Colore.ROSSO, 4));
        mazzoCasuale.add(new Pirati("Pirati 2", pirati2));
        
        //Nave abbandonata
     // --- NAVE ABBANDONATA ---
        List<Risorsa> ricompensaNave = new ArrayList<>();
        ricompensaNave.add(new Crediti(Colore.GIALLO, 2));
        ricompensaNave.add(new Crediti(Colore.GIALLO, 2));
        ricompensaNave.add(new Crediti(Colore.GIALLO, 2));
        mazzoCasuale.add(new NaveAbbandonata("Nave Abbandonata", ricompensaNave));

        mazzoCasuale.add(new NaveAbbandonata("Nave Abbandonata", ricompensaNave));
        // Carta Contrabbandieri
        List<Risorsa> contrabbandieri = new ArrayList<>();
        contrabbandieri.add(new Merci(Colore.BLU, 1));
        contrabbandieri.add(new Merci(Colore.VERDE, 3));
        contrabbandieri.add(new Merci(Colore.GIALLO, 2));
        mazzoCasuale.add(new Contrabbandieri("Contrabbandieri", contrabbandieri));

        // Carte Meteoriti con varie configurazioni
        List<Risorsa> meteoriti1 = new ArrayList<>();
        meteoriti1.add(new Meteorite(null, 2, Direzione.NORD, 3));
        meteoriti1.add(new Meteorite(null, 1, Direzione.EST, 1));
        mazzoCasuale.add(new Meteoriti("Pioggia di Meteoriti 1", meteoriti1));

        List<Risorsa> meteoriti2 = new ArrayList<>();
        meteoriti2.add(new Meteorite(null, 1, Direzione.SUD, 4));
        meteoriti2.add(new Meteorite(null, 1, Direzione.OVEST, 2));
        mazzoCasuale.add(new Meteoriti("Pioggia di Meteoriti 2", meteoriti2));

        List<Risorsa> meteoriti3 = new ArrayList<>();
        meteoriti3.add(new Meteorite(null, 1, Direzione.NORD, 2));
        meteoriti3.add(new Meteorite(null, 1, Direzione.EST, 3));
        mazzoCasuale.add(new Meteoriti("Pioggia di Meteoriti 3", meteoriti3));


        // carta Stazione
        List<Risorsa> risorseExtra = new ArrayList<>();
        risorseExtra.add(new Merci(Colore.BLU, 1));
        risorseExtra.add(new Merci(Colore.GIALLO, 2));
        mazzoCasuale.add(new Stazione("Stazione Abbandonata", risorseExtra, 5)); 
        
        List<Risorsa> risorse1 = new ArrayList<>();
        risorse1.add(new Merci(Colore.GIALLO, 2));
        risorse1.add(new Merci(Colore.BLU, 1));
        mazzoCasuale.add(new Stazione("Stazione Abbandonata A", risorse1, 5));
     
        List<Risorsa> risorse2 = new ArrayList<>();
        risorse2.add(new Merci(Colore.VERDE, 3));
        risorse2.add(new Merci(Colore.ROSSO, 4));
        mazzoCasuale.add(new Stazione("Stazione Commerciale B", risorse2, 6));

        // Pianeta 1
        List<Risorsa> risorsePianeta1 = new ArrayList<>();
        risorsePianeta1.add(new Merci(Colore.VERDE, 3));
        risorsePianeta1.add(new Merci(Colore.GIALLO, 2));
        risorsePianeta1.add(new Merci(Colore.BLU, 1));

        List<Merci> merciPianeta1 = new ArrayList<>();
        merciPianeta1.add(new Merci(Colore.VERDE, 3));
        merciPianeta1.add(new Merci(Colore.GIALLO, 2));
        merciPianeta1.add(new Merci(Colore.BLU, 1));

        List<List<Merci>> listaMerciP1 = new ArrayList<>();
        listaMerciP1.add(merciPianeta1);

        mazzoCasuale.add(new Pianeti("Pianeta Verde", risorsePianeta1, listaMerciP1, 1));

        // Pianeta 2
        List<Risorsa> risorsePianeta2 = new ArrayList<>();
        risorsePianeta2.add(new Merci(Colore.GIALLO, 2));
        risorsePianeta2.add(new Merci(Colore.VERDE, 3));
        risorsePianeta2.add(new Merci(Colore.ROSSO, 4));

        List<Merci> merciPianeta2 = new ArrayList<>();
        merciPianeta2.add(new Merci(Colore.GIALLO, 2));
        merciPianeta2.add(new Merci(Colore.VERDE, 3));
        merciPianeta2.add(new Merci(Colore.ROSSO, 4));

        List<List<Merci>> listaMerciP2 = new ArrayList<>();
        listaMerciP2.add(merciPianeta2);

        mazzoCasuale.add(new Pianeti("Pianeta Triplo", risorsePianeta2, listaMerciP2, 2));

        // Pianeta 3 - triplo
        List<Risorsa> risorsePianeta3 = new ArrayList<>();
        risorsePianeta3.add(new Merci(Colore.GIALLO, 2));
        risorsePianeta3.add(new Merci(Colore.BLU, 1));
        risorsePianeta3.add(new Merci(Colore.ROSSO, 4));
        risorsePianeta3.add(new Merci(Colore.ROSSO, 4));

        List<Merci> merciPianeta3a = new ArrayList<>();
        merciPianeta3a.add(new Merci(Colore.GIALLO, 2));
        merciPianeta3a.add(new Merci(Colore.GIALLO, 2));
        merciPianeta3a.add(new Merci(Colore.ROSSO, 4));

        List<Merci> merciPianeta3b = new ArrayList<>();
        merciPianeta3b.add(new Merci(Colore.GIALLO, 2));
        merciPianeta3b.add(new Merci(Colore.VERDE, 3));
        merciPianeta3b.add(new Merci(Colore.ROSSO, 4));

        List<List<Merci>> listaMerciP3 = new ArrayList<>();
        listaMerciP3.add(merciPianeta3a);
        listaMerciP3.add(merciPianeta3b);

        mazzoCasuale.add(new Pianeti("Pianeta Doppio", risorsePianeta3, listaMerciP3, 3));


        // Mischia il mazzo dopo l'inizializzazione
        Collections.shuffle(mazzoCasuale);
    }
}


