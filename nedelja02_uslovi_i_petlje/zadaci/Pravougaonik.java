import java.util.Scanner;

public class Pravougaonik {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi stranice a i b: ");
        double a = sc.nextDouble(), b = sc.nextDouble();
        double p = a * b, o = 2 * (a + b);
        System.out.printf("P=%.2f O=%.2f%n", p, o);
    }
}
