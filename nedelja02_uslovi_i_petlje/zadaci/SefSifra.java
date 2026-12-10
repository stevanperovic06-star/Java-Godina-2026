import java.util.Scanner;

// (prva + zadnja)^2 - (druga^2 - treca^2)
public class SefSifra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi cetvorocifren broj: ");
        int n = Math.abs(sc.nextInt());
        int a = n / 1000, b = (n / 100) % 10, c = (n / 10) % 10, d = n % 10;
        int sifra = (a + d) * (a + d) - (b * b - c * c);
        System.out.println("Sifra: " + sifra);
    }
}
