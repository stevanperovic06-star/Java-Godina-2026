import java.util.ArrayList;

public class TestAuto {
    public static void main(String[] args) {
        ArrayList<Auto> auta = new ArrayList<>();
        auta.add(new Auto("Zastava 101", 1980, 40, false, 1100, true));
        auta.add(new Auto("VW Golf 3", 1995, 55, true, 1600, false));
        auta.add(new Auto("Opel Astra", 2005, 74, false, 1800, true));
        auta.add(new Auto("Toyota Corolla", 2015, 97, false, 1598, false));
        auta.add(new Auto("BMW 320d", 2020, 140, true, 1995, true));
        System.out.println("Sva auta:");
        for (Auto a : auta)
            System.out.println(a);
        ArrayList<Auto> zaReg = Auto.zaRegistraciju(auta);
        System.out.println("\nMogu se registrovati, a nisu registrovana:");
        for (Auto a : zaReg)
            System.out.printf("%s -> %.2f%n", a, a.cijenaRegistracije());
        System.out.printf("Cijena registracije za njih: %.2f%n", Auto.ukupnaRegistracija(zaReg));
        System.out.println("Broj prodatih auta: " + Auto.getBrojProdatih());
    }
}
