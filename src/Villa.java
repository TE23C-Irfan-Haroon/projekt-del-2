/**
 * Klassen Villa representerar en villa och ärver från Bostad.
 * Här finns validering (begränsningar) som gör att objektet aldrig kan skapas med ogiltiga värden.
 */
public class Villa extends Bostad {

    public Villa(int pris, int yta, int rum, int sovrum, int badrum, int tomtYta) {
        super(pris, yta, rum, sovrum, badrum, tomtYta);

        if (rum < 4 || rum > 7) throw new IllegalArgumentException("Villa: rum måste vara 4–7.");
        if (sovrum < 1 || sovrum > 3) throw new IllegalArgumentException("Villa: sovrum måste vara 1–3.");
        if (badrum < 1 || badrum > 2) throw new IllegalArgumentException("Villa: badrum måste vara 1–2.");
        if (yta < 150 || yta > 230) throw new IllegalArgumentException("Villa: yta måste vara 150–230.");
        if (tomtYta < 400 || tomtYta > 1000) throw new IllegalArgumentException("Villa: tomtYta måste vara 400–1000.");
        if (pris < 3_500_000 || pris > 5_000_000)
            throw new IllegalArgumentException("Villa: pris måste vara 3 500 000–5 000 000.");
    }
}
