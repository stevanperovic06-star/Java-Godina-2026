import java.util.Scanner;

public class Euklid {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tacka A (x1 y1): ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        System.out.print("Tacka B (x2 y2): ");
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();
        double d = Math.sqrt((x2 - x1) * (x2 - x1) + (y2 - y1) * (y2 - y1));
        System.out.printf("d = %.6f%n", d);
    }
}
