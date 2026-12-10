import java.util.Scanner;

public class SortiranjeINalazenje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Duzina niza: ");
        int n = sc.nextInt();
        int[] niz = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("niz[" + i + "] = ");
            niz[i] = sc.nextInt();
        }
        // bubble sort
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (niz[j] > niz[j + 1]) {
                    int temp = niz[j];
                    niz[j] = niz[j + 1];
                    niz[j + 1] = temp;
                }
            }
        }
        System.out.println("Sortiran niz:");
        for (int x : niz)
            System.out.print(x + " ");
        System.out.print("\nKoji broj trazis: ");
        int trazeni = sc.nextInt();
        boolean postoji = false;
        for (int x : niz) {
            if (x == trazeni) {
                postoji = true;
                break;
            }
        }
        if (postoji)
            System.out.println("Broj " + trazeni + " postoji u nizu.");
        else
            System.out.println("Broj " + trazeni + " ne postoji u nizu.");
    }
}
