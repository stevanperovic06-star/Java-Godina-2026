import java.util.Scanner;

public class KompleksniBrojTest {
    public static void main(String[] args) {
        Scanner u = new Scanner(System.in);
        System.out.println("Unesi realni i imaginarni dio prvog broja: ");
        KompleksniBroj prvi = new KompleksniBroj(u.nextFloat(), u.nextFloat());
        System.out.println("Unesi realni i imaginarni dio drugog broja: ");
        KompleksniBroj drugi = new KompleksniBroj(u.nextFloat(), u.nextFloat());
        KompleksniBroj rezultat;
        rezultat = KompleksniBroj.sabiranje(prvi, drugi);
        System.out.println("Sabiranje: " + rezultat.dajBroj());
        rezultat = KompleksniBroj.oduzimanje(prvi, drugi);
        System.out.println("Oduzimanje: " + rezultat.dajBroj());
        rezultat = KompleksniBroj.mnozenje(prvi, drugi);
        System.out.println("Mnozenje: " + rezultat.dajBroj());
        rezultat = KompleksniBroj.dijeljenje(prvi, drugi);
        System.out.println("Dijeljenje: " + rezultat.dajBroj());
        System.out.printf("Modul broja %s je %f%n", prvi.dajBroj(), KompleksniBroj.modulBroja(prvi));
        System.out.print("Unesi broj elemenata niza: ");
        int n = u.nextInt();
        KompleksniBroj[] niz = new KompleksniBroj[n];
        for (int i = 0; i < n; i++) {
            System.out.printf("Unesi %d. element: ", i);
            niz[i] = new KompleksniBroj(u.nextFloat(), u.nextFloat());
        }
        KompleksniBroj maks = niz[0];
        for (int i = 1; i < n; i++)
            if (KompleksniBroj.modulBroja(maks) < KompleksniBroj.modulBroja(niz[i]))
                maks = niz[i];
        System.out.println("Maksimum niza je: " + maks.dajBroj());
        u.close();
    }
}
