/**
 * Abstrakt basklass för alla typer av byggnader.
 * Innehåller gemensamma egenskaper som:
 * - pris (kronor)
 * - yta (byggnadens storlek i kvm)
 *
 * Subklasser (t.ex Villa, Garage) ärver från denna klass.
 */
public abstract class Byggnad {
    private final int pris;
    private final int yta;

    /**
     * Skapar en byggnad med pris och yta.
     * @param pris byggnadens pris i kronor
     * @param yta byggnadens yta i kvadratmeter
     */
    protected Byggnad(int pris, int yta) {
        this.pris = pris;
        this.yta = yta;
    }

    /** @return byggnadens pris */
    public int getPris() { return pris; }

    /** @return byggnadens yta i kvm */
    public int getYta() { return yta; }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "{pris=" + pris + ", yta=" + yta + "}";
    }
}
