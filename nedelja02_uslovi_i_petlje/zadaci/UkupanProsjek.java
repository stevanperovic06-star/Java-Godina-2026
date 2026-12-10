import java.util.Scanner;

// primjer: 80 30 78.20 89.30 -> 82.36
public class UkupanProsjek {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();
        double p1 = sc.nextDouble(), p2 = sc.nextDouble();
        int n1 = n - k;
        double prosjek = (p1 * n1 + p2 * k) / n;
        System.out.printf("%.2f%n", prosjek);
    }
}
