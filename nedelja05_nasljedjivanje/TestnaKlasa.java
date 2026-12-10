public class TestnaKlasa {
    public static void main(String[] args) {
        Vozilo.setOsnovicaZaRegistraciju(10);
        Vozilo[] vozniPark = new Vozilo[5];
        vozniPark[0] = new Automobil("Lada", "Niva", 1800, 2000, 5, 5);
        vozniPark[1] = new Motocikl("Kawasaki", "RT001", 900, 2010, 5000);
        vozniPark[2] = new Automobil("Citroen", "C3", 1100, 2010, 5, 5);
        vozniPark[3] = new Automobil("VW", "Golf 5", 1900, 2000, 5, 5);
        vozniPark[4] = new Kamion("MAN", "TM123", 5000, 2010, 5);
        float ukupno = 0;
        for (Vozilo v : vozniPark) {
            System.out.printf("%s -> %.2f EUR%n", v, v.cijenaRegistracije());
            ukupno += v.cijenaRegistracije();
        }
        System.out.printf("Ukupno za registraciju: %.2f EUR%n", ukupno);
    }
}
