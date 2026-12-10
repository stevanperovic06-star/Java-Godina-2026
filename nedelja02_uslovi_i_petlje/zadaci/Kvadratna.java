import java.util.Scanner;

// ax^2 + bx + c = 0, ne gledamo slucaj kad je D < 0
public class Kvadratna {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi a, b i c: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        double d = b * b - 4 * a * c;
        double x1 = (-b + Math.sqrt(d)) / (2 * a);
        double x2 = (-b - Math.sqrt(d)) / (2 * a);
        System.out.printf("x1=%.6f x2=%.6f%n", x1, x2);
    }
}
