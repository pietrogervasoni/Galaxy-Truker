package componenti;

/**
 * Enum che rappresenta i colori usati nel gioco.
 * <p>
 * I colori possono indicare il tipo di merci o categorie diverse come gli alieni.
 * </p>
 * <ul>
 *   <li>{@code ROSSO}: merci pericolose o speciali</li>
 *   <li>{@code VERDE}: merci non pericolose e comuni</li>
 *   <li>{@code GIALLO}: merci non pericolose e comuni</li>
 *   <li>{@code BLU}: merci non pericolose e comuni</li>
 * </ul>
 * <p>
 * La parte relativa agli alieni è prevista ma non ancora implementata.
 * </p>
 */
public enum Colore {
    ROSSO,  // per merci -> pericolose/speciali
    VERDE,  // per merci -> non pericolose/comuni
    GIALLO, // per merci -> non pericolose/comuni
    BLU,    // per merci -> non pericolose/comuni
    // parte per gli alieni
}
