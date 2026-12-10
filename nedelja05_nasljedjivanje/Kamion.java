public class Kamion extends Vozilo {
    private int nosivost; // u tonama
    public Kamion() {
        this(null, null, 0, 0, 0);
    }
    public Kamion(String marka, String model, int kubikaza, int godiste, int nosivost) {
        super(marka, model, kubikaza, godiste);
        setNosivost(nosivost);
    }
    public int getNosivost() { return nosivost; }
    public void setNosivost(int nosivost) { this.nosivost = nosivost; }
    // kao automobil + 30*nosivost
    @Override
    public float cijenaRegistracije() {
        return ((float) getKubikaza() / 10 + (2026 - getGodiste()) * 10) * getOsnovicaZaRegistraciju() + 30 * nosivost;
    }
    @Override
    public String toString() {
        return "Kamion [marka=" + getMarka() + ", model=" + getModel() + ", kubikaza=" + getKubikaza()
                + ", godiste=" + getGodiste() + ", nosivost=" + nosivost + "t]";
    }
}
