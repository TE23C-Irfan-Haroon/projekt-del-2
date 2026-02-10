/**
 * Klassen Bostad är en typ av Byggnad som har bostadsspecifika egenskaper:
 * - rum, sovrum, badrum
 * - tomtYta (markens yta, ej samma som byggnadens yta)
 *
 * Villa och Radhus ärver från Bostad.
 */
public class Bostad extends Byggnad {
    private final int rum;
    private final int sovrum;
    private final int badrum;

    /** Tomtens storlek i kvm (marken runt bostaden). */
    private final int tomtYta;

    protected Bostad(int pris, int yta, int rum, int sovrum, int badrum, int tomtYta) {
        super(pris, yta);
        this.rum = rum;
        this.sovrum = sovrum;
        this.badrum = badrum;
        this.tomtYta = tomtYta;
    }

    public int getRum() { return rum; }
    public int getSovrum() { return sovrum; }
    public int getBadrum() { return badrum; }
    public int getTomtYta() { return tomtYta; }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", rum=" + rum +
                ", sovrum=" + sovrum +
                ", badrum=" + badrum +
                ", tomtYta=" + tomtYta +
                "}";
    }
}
