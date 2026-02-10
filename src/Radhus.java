/**
 * Klassen Radhus representerar ett radhus och ärver från Bostad.
 * Validering gör att radhus endast kan skapas inom rimliga intervall.
 */
public class Radhus extends Bostad {

    public Radhus(int pris, int yta, int rum, int sovrum, int badrum, int tomtYta) {
        super(pris, yta, rum, sovrum, badrum, tomtYta);

        if (rum < 4 || rum > 7) throw new IllegalArgumentException("Radhus: rum måste vara 4–7.");
        if (sovrum < 1 || sovrum > 3) throw new IllegalArgumentException("Radhus: sovrum måste vara 1–3.");
        if (badrum < 1 || badrum > 2) throw new IllegalArgumentException("Radhus: badrum måste vara 1–2.");
        if (yta < 150 || yta > 230) throw new IllegalArgumentException("Radhus: yta måste vara 150–230.");
        if (tomtYta < 400 || tomtYta > 1000) throw new IllegalArgumentException("Radhus: tomtYta måste vara 400–1000.");
        if (pris < 2_500_000 || pris > 4_000_000)
            throw new IllegalArgumentException("Radhus: pris måste vara 2 500 000–4 000 000.");
    }
}
