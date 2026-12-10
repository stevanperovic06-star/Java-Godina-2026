public class Zaposleni {
    private String ime;
    private String prezime;
    private int godineStaza;
    private double plata;
    public Zaposleni(String ime, String prezime, int godineStaza, double plata) {
        this.ime = ime;
        this.prezime = prezime;
        this.godineStaza = godineStaza;
        this.plata = plata;
    }
    public String getIme() { return ime; }
    public String getPrezime() { return prezime; }
    public int getGodineStaza() { return godineStaza; }
    public double getPlata() { return plata; }
    public void setIme(String ime) { this.ime = ime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public void setGodineStaza(int godineStaza) {
        if (godineStaza >= 0)
            this.godineStaza = godineStaza;
        else
            System.out.println("Godine ne mogu biti negativne");
    }
    public void setPlata(double plata) {
        if (plata >= 0)
            this.plata = plata;
        else
            System.out.println("Plata ne moze biti negativna");
    }
    public void ispisi() {
        System.out.println(ime + " " + prezime + ", godine staza: " + godineStaza + ", plata: " + plata);
    }
    public static void najvecaPlata(Zaposleni[] niz) {
        Zaposleni max = niz[0];
        for (Zaposleni z : niz)
            if (z.plata > max.plata)
                max = z;
        System.out.println("Najvecu platu ima: " + max.ime + " " + max.prezime);
    }
    // plata manja od 800 i preko 10 godina staza -> +6%
    public void povecajPlatu() {
        if (plata < 800 && godineStaza > 10) {
            plata = plata * 1.06;
            System.out.printf("%s %s dobija povisicu, nova plata: %.2f%n", ime, prezime, plata);
        }
    }
    public static void main(String[] args) {
        Zaposleni[] zaposleni = {
            new Zaposleni("Ana", "Markovic", 5, 750),
            new Zaposleni("Marko", "Jovanovic", 12, 790),
            new Zaposleni("Jelena", "Petrovic", 20, 1200),
            new Zaposleni("Nikola", "Vukovic", 3, 650),
            new Zaposleni("Ivana", "Radovic", 11, 980)
        };
        for (Zaposleni z : zaposleni)
            z.ispisi();
        zaposleni[0].setPlata(770);
        zaposleni[3].setGodineStaza(15);
        zaposleni[1].setPlata(-5);
        System.out.println(zaposleni[0].getIme() + " sad ima platu " + zaposleni[0].getPlata());
        for (Zaposleni z : zaposleni)
            z.povecajPlatu();
        najvecaPlata(zaposleni);
    }
}
