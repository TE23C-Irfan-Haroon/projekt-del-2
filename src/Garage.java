/**
 * Klassen Garage representerar ett garage och ärver direkt från Byggnad.
 * Den har garage-specifika egenskaper som bilArea och forradsArea.
 */
public class Garage extends Byggnad {
    private final int bilArea;
    private final int forradsArea;

    public Garage(int pris, int yta, int bilArea, int forradsArea) {
        super(pris, yta);

        if (bilArea < 15 || bilArea > 30) throw new IllegalArgumentException("Garage: bilArea måste vara 15–30.");
        if (forradsArea < 5 || forradsArea > 20) throw new IllegalArgumentException("Garage: forradsArea måste vara 5–20.");
        if (pris < 500_000 || pris > 1_000_000) throw new IllegalArgumentException("Garage: pris måste vara 500 000–1 000 000.");

        this.bilArea = bilArea;
        this.forradsArea = forradsArea;
    }

    public int getBilArea() { return bilArea; }
    public int getForradsArea() { return forradsArea; }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", bilArea=" + bilArea +
                ", forradsArea=" + forradsArea +
                "}";
    }
}
