import java.util.ArrayList;
import java.util.Scanner;

public class Student {
    private String ime;
    private String prezime;
    private String brojIndeksa;
    private String adresa;
    private float brojBodova;
    private boolean polozioIliNe;
    private static float prolazNaIspitu;
    public Student() {
        this("", "", "", "", 0);
    }
    public Student(String ime, String prezime, String brojIndeksa, String adresa, float brojBodova) {
        this.ime = ime;
        this.prezime = prezime;
        this.brojIndeksa = brojIndeksa;
        this.adresa = adresa;
        this.brojBodova = brojBodova;
        this.polozioIliNe = false;
    }
    // staticka promjenljiva -> i metode moraju biti staticke
    public static void setProlazNaIspitu(float a) {
        prolazNaIspitu = a;
    }
    public static float getProlazNaIspitu() {
        return prolazNaIspitu;
    }
    public String getIme() { return ime; }
    public void setIme(String ime) { this.ime = ime; }
    public String getPrezime() { return prezime; }
    public void setPrezime(String prezime) { this.prezime = prezime; }
    public String getBrojIndeksa() { return brojIndeksa; }
    public void setBrojIndeksa(String brojIndeksa) { this.brojIndeksa = brojIndeksa; }
    public String getAdresa() { return adresa; }
    public void setAdresa(String adresa) { this.adresa = adresa; }
    public float getBrojBodova() { return brojBodova; }
    public void setBrojBodova(float brojBodova) { this.brojBodova = brojBodova; }
    public boolean isPolozioIliNe() { return polozioIliNe; }
    public void setPolozioIliNe(boolean polozioIliNe) { this.polozioIliNe = polozioIliNe; }
    public void azurirajPolozioPolje() {
        polozioIliNe = brojBodova >= prolazNaIspitu;
    }
    // b == 1 vraca one koji su polozili, b == 0 one koji nisu
    public static ArrayList<Student> izdvojPoloziliIliNe(ArrayList<Student> a, int b) {
        ArrayList<Student> r = new ArrayList<>();
        for (Student x : a) {
            if (x.isPolozioIliNe() && b == 1)
                r.add(x);
            if (!x.isPolozioIliNe() && b == 0)
                r.add(x);
        }
        return r;
    }
    public static ArrayList<Student> izdvojUlica(ArrayList<Student> a, String nazivUlice) {
        ArrayList<Student> r = new ArrayList<>();
        for (Student x : a)
            if (x.getAdresa().startsWith(nazivUlice))
                r.add(x);
        return r;
    }
    public void stampajStudenta() {
        System.out.printf("%s %s %s %s %.1f%n", brojIndeksa, ime, prezime, adresa, brojBodova);
    }
    public static void main(String[] args) {
        ArrayList<Student> studenti = new ArrayList<>();
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi prolaz na ispitu: ");
        Student.setProlazNaIspitu(u.nextFloat());
        System.out.print("Unesi broj studenata: ");
        int n = u.nextInt();
        System.out.println("Unesi studente (ime prezime indeks ulica bodovi):");
        for (int i = 0; i < n; i++) {
            System.out.printf("%d: ", i + 1);
            Student s = new Student(u.next(), u.next(), u.next(), u.next(), u.nextFloat());
            s.azurirajPolozioPolje();
            studenti.add(s);
        }
        System.out.println("Polozili ispit:");
        for (Student x : Student.izdvojPoloziliIliNe(studenti, 1))
            x.stampajStudenta();
        System.out.println("Iz Studentske ulice:");
        for (Student x : Student.izdvojUlica(studenti, "Studentska"))
            x.stampajStudenta();
        u.close();
    }
}
