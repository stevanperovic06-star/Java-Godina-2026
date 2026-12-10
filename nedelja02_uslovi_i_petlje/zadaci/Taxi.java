import java.util.Scanner;

// start 1e, svaki km 0.5e
public class Taxi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Broj kilometara: ");
        double km = sc.nextDouble();
        double cijena = 1.0 + 0.5 * km;
        System.out.printf("Cijena: %.2f EUR%n", cijena);
    }
}
