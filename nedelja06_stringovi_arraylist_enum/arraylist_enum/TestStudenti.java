public class TestStudenti {
    public static void main(String[] args) {
        for (Studenti s : Studenti.values())
            System.out.printf("%-20s prosjek: %.2f%n", s, s.prosjek());
    }
}
