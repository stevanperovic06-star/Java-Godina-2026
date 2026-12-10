import java.util.Random;
import java.util.Scanner;

// parni -> -n, neparni -> 1/n
public class ObradaNiza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Duzina niza: ");
        int n = sc.nextInt();
        int[] niz = new int[n];
        for (int i = 0; i < n; i++)
            niz[i] = rand.nextInt(10) + 1;
        System.out.println("Originalni niz:");
        for (int x : niz)
            System.out.print(x + " ");
        double[] novi = new double[n];
        for (int i = 0; i < n; i++) {
            if (niz[i] % 2 == 0)
                novi[i] = -1 * niz[i];
            else
                novi[i] = 1.0 / niz[i];
        }
        System.out.println("\nIzmijenjeni niz:");
        for (double x : novi)
            System.out.printf("%.3f ", x);
        System.out.println();
    }
}
