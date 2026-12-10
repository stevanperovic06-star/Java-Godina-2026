import java.util.Scanner;

public class KompleksniBrojTest {
    public static void main(String[] args) {
        Scanner u = new Scanner(System.in);
        System.out.println("Unesi realni i imaginarni dio prvog broja: ");
        KompleksniBroj prvi = new KompleksniBroj(u.nextFloat(), u.nextFloat());
        KompleksniBroj drugi = new KompleksniBroj();
        System.out.println("Unesi realni i imaginarni dio drugog broja: ");
        drugi.postaviRealniDio(u.nextFloat());
        drugi.postaviImaginarniDio(u.nextFloat());
        System.out.println("Sabiranje: " + prvi.saberi(drugi).dajBroj());
        System.out.println("Oduzimanje: " + prvi.oduzmi(drugi).dajBroj());
        System.out.println("Mnozenje: " + prvi.pomnozi(drugi).dajBroj());
        System.out.println("Dijeljenje: " + prvi.podijeli(drugi).dajBroj());
        System.out.printf("Modul broja %s je %f%n", prvi.dajBroj(), prvi.modulBroja());
        System.out.print("Unesi broj elemenata niza: ");
        int n = u.nextInt();
        KompleksniBroj[] niz = new KompleksniBroj[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Unesi %d. element: ", i);
            niz[i] = new KompleksniBroj(u.nextFloat(), u.nextFloat());
        }
        // najveci po modulu
        KompleksniBroj maks = niz[0];
        for (int i = 1; i < n; i++)
            if (maks.modulBroja() < niz[i].modulBroja())
                maks = niz[i];
        System.out.println("Maksimum niza je: " + maks.dajBroj());
        u.close();
    }
}
