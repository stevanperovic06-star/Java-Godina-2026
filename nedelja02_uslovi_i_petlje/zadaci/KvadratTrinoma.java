import java.util.Scanner;

// (a+b+c)^2 = a^2 + b^2 + c^2 + 2ab + 2ac + 2bc
public class KvadratTrinoma {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi a, b i c: ");
        double a = sc.nextDouble(), b = sc.nextDouble(), c = sc.nextDouble();
        double rez = a * a + b * b + c * c + 2 * a * b + 2 * a * c + 2 * b * c;
        System.out.printf("%.2f%n", rez);
    }
}
