import java.util.Scanner;

// zadate gornja lijeva i donja desna tacka zida
public class Zid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Gornja lijeva (x y): ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        System.out.print("Donja desna (x y): ");
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();
        double w = Math.abs(x2 - x1);
        double h = Math.abs(y1 - y2);
        System.out.printf("P=%.2f O=%.2f%n", w * h, 2 * (w + h));
    }
}
