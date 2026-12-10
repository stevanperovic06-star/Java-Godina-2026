public class Motocikl extends Vozilo {
    private int kilometraza;
    public Motocikl() {
        this(null, null, 0, 0, 0);
    }
    public Motocikl(String marka, String model, int kubikaza, int godiste, int kilometraza) {
        super(marka, model, kubikaza, godiste);
        setKilometraza(kilometraza);
    }
    public int getKilometraza() { return kilometraza; }
    public void setKilometraza(int kilometraza) { this.kilometraza = kilometraza; }
    // (kubikaza/5 - kilometraza/1000) * osnovica
    @Override
    public float cijenaRegistracije() {
        return ((float) getKubikaza() / 5 - (float) kilometraza / 1000) * getOsnovicaZaRegistraciju();
    }
    @Override
    public String toString() {
        return "Motocikl [marka=" + getMarka() + ", model=" + getModel() + ", kubikaza=" + getKubikaza()
                + ", godiste=" + getGodiste() + ", kilometraza=" + kilometraza + "]";
    }
}
