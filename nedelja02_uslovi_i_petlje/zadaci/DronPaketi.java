import java.util.Scanner;

// sabiramo udaljenosti od baze samo za pakete u prvom kvadrantu
public class DronPaketi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Baza drona (x y): ");
        double x = sc.nextDouble(), y = sc.nextDouble();
        System.out.print("Broj paketa: ");
        int n = sc.nextInt();
        double suma = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Paket " + i + " (x y): ");
            double xi = sc.nextDouble(), yi = sc.nextDouble();
            if (xi > 0 && yi > 0)
                suma += Math.sqrt((xi - x) * (xi - x) + (yi - y) * (yi - y));
        }
        System.out.printf("Ukupna udaljenost: %.2f%n", suma);
    }
}
