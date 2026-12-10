import java.util.Scanner;

public class BodoviNaIspitu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Broj studenata: ");
        int n = sc.nextInt();
        int[] bodovi = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Bodovi za studenta " + (i + 1) + ": ");
            bodovi[i] = sc.nextInt();
        }
        double suma = 0;
        for (int b : bodovi)
            suma += b;
        int min = bodovi[0], minIndeks = 0;
        for (int i = 1; i < n; i++) {
            if (bodovi[i] < min) {
                min = bodovi[i];
                minIndeks = i;
            }
        }
        System.out.println("Prosjek: " + suma / n);
        System.out.println("Najmanje bodova: " + min + " (indeks " + minIndeks + ")");
    }
}
