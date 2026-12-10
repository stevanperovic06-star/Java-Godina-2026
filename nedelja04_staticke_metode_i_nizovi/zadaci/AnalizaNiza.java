import java.util.Scanner;

public class AnalizaNiza {
    // prosjek pozitivnih parnih, vraca 0 ako ih nema
    public static double nadjiParniPozitivniProsjek(int[] niz) {
        int suma = 0, broj = 0;
        for (int x : niz) {
            if (x > 0 && x % 2 == 0) {
                suma += x;
                broj++;
            }
        }
        if (broj == 0)
            return 0;
        return (double) suma / broj;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Duzina niza: ");
        int n = sc.nextInt();
        int[] niz = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("niz[" + i + "] = ");
            niz[i] = sc.nextInt();
        }
        double prosjek = nadjiParniPozitivniProsjek(niz);
        if (prosjek == 0)
            System.out.println("Nema pozitivnih parnih brojeva");
        else
            System.out.println("Prosjek pozitivnih parnih: " + prosjek);
    }
}
