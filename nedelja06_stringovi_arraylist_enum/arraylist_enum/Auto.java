import java.util.ArrayList;

public class Auto {
    private String markaAuta;
    private int godisteAuta;
    private double snagaMotora;
    private boolean prodato;
    private double kubikazaMotora;
    private boolean registrovan;
    private static int brojProdatih = 0;
    public Auto(String markaAuta, int godisteAuta, double snagaMotora, boolean prodato, double kubikazaMotora, boolean registrovan) {
        this.markaAuta = markaAuta;
        this.godisteAuta = godisteAuta;
        this.snagaMotora = snagaMotora;
        this.kubikazaMotora = kubikazaMotora;
        this.prodato = prodato;
        if (prodato)
            brojProdatih++;
        // auto starije od 1985 ne moze biti registrovano
        this.registrovan = godisteAuta < 1985 ? false : registrovan;
    }
    public String getMarkaAuta() { return markaAuta; }
    public void setMarkaAuta(String markaAuta) { this.markaAuta = markaAuta; }
    public int getGodisteAuta() { return godisteAuta; }
    public void setGodisteAuta(int godisteAuta) {
        this.godisteAuta = godisteAuta;
        if (godisteAuta < 1985)
            registrovan = false;
    }
    public double getSnagaMotora() { return snagaMotora; }
    public void setSnagaMotora(double snagaMotora) { this.snagaMotora = snagaMotora; }
    public boolean isProdato() { return prodato; }
    public void setProdato(boolean prodato) {
        if (!this.prodato && prodato)
            brojProdatih++;
        this.prodato = prodato;
    }
    public double getKubikazaMotora() { return kubikazaMotora; }
    public void setKubikazaMotora(double kubikazaMotora) { this.kubikazaMotora = kubikazaMotora; }
    public boolean isRegistrovan() { return registrovan; }
    public void setRegistrovan(boolean registrovan) {
        if (godisteAuta >= 1985)
            this.registrovan = registrovan;
    }
    public static int getBrojProdatih() { return brojProdatih; }
    public boolean mozeSeRegistrovati() {
        return godisteAuta >= 1985;
    }
    public static double koeficijentGodista(int godiste) {
        if (godiste < 1985) return 0;
        if (godiste <= 2000) return 3.0;
        if (godiste <= 2010) return 2.0;
        return 1.5;
    }
    public double cijenaRegistracije() {
        if (!mozeSeRegistrovati())
            return 0;
        return koeficijentGodista(godisteAuta) * kubikazaMotora * snagaMotora;
    }
    // auta koja se mogu registrovati a nisu registrovana
    public static ArrayList<Auto> zaRegistraciju(ArrayList<Auto> auta) {
        ArrayList<Auto> lista = new ArrayList<>();
        for (Auto a : auta)
            if (a.mozeSeRegistrovati() && !a.isRegistrovan())
                lista.add(a);
        return lista;
    }
    public static double ukupnaRegistracija(ArrayList<Auto> auta) {
        double suma = 0;
        for (Auto a : auta)
            suma += a.cijenaRegistracije();
        return suma;
    }
    @Override
    public String toString() {
        return String.format("%s (%d), %.0fkW, %.0fccm, registrovan: %s, prodat: %s",
                markaAuta, godisteAuta, snagaMotora, kubikazaMotora, registrovan ? "da" : "ne", prodato ? "da" : "ne");
    }
}
