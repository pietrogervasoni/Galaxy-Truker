package nave;

/**
 * Rappresenta lo stato di una casella sulla plancia di gioco.
 * 
 * Questo enum viene usato per distinguere se una casella è:
 * 
 * - Occupato: contiene un componente.
 * - Vuoto: è libera e può ospitare un componente.
 * - Spazio: non è utilizzabile (fuori area o bloccata).
 * 
 * Viene utilizzato nella griglia della plancia per gestire
 * il posizionamento dei componenti durante la fase di costruzione.
 */
public enum Spazio {
	
    Occupato,
    Vuoto,
    Spazio;
}
