/**
 * Klassen Bestallning representerar en beställning kopplad till en kund och en byggnad.
 * En beställning innehåller:
 * - id (unika ID för beställningen)
 * - kundnamn (vem som beställer)
 * - byggnad (en Byggnad eller en subklass, t.ex. Villa)
 */
public class Bestallning {
    private final int id;
    private final String kundnamn;
    private final Byggnad byggnad;

    /**
     * Skapar en ny beställning.
     * @param id beställnings-ID (måste vara > 0)
     * @param kundnamn kundens namn (får inte vara tomt)
     * @param byggnad byggnaden som beställs (får inte vara null)
     * @throws IllegalArgumentException om någon indata är ogiltig
     */
    public Bestallning(int id, String kundnamn, Byggnad byggnad) {
        if (id <= 0) throw new IllegalArgumentException("Beställnings-ID måste vara > 0.");
        if (kundnamn == null || kundnamn.isBlank()) throw new IllegalArgumentException("Kundnamn får inte vara tomt.");
        if (byggnad == null) throw new IllegalArgumentException("Byggnad får inte vara null.");
        this.id = id;
        this.kundnamn = kundnamn;
        this.byggnad = byggnad;
    }

    public int getId() { return id; }
    public String getKundnamn() { return kundnamn; }
    public Byggnad getByggnad() { return byggnad; }

    /**
     * Returnerar priset på beställningen.
     * Pris hämtas från byggnaden (polymorfi: oavsett om det är Villa/Garage/etc).
     * @return pris i kronor
     */
    public int getPris() {
        return byggnad.getPris();
    }

    @Override
    public String toString() {
        return "Bestallning{id=" + id + ", kundnamn='" + kundnamn + "', byggnad=" + byggnad + "}";
    }
}
