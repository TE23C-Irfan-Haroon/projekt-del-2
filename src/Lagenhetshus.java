/**
 * Klassen Lagenhetshus representerar ett flerbostadshus med ett visst antal lägenheter.
 * Ärver från Byggnad.
 */
public class Lagenhetshus extends Byggnad {
    private final int antalLagenheter;

    public Lagenhetshus(int pris, int yta, int antalLagenheter) {
        super(pris, yta);

        if (antalLagenheter < 10 || antalLagenheter > 20)
            throw new IllegalArgumentException("Lägenhetshus: antalLagenheter måste vara 10–20.");

        this.antalLagenheter = antalLagenheter;
    }

    public int getAntalLagenheter() { return antalLagenheter; }

    @Override
    public String toString() {
        return super.toString().replace("}", "") +
                ", antalLagenheter=" + antalLagenheter +
                "}";
    }
}
