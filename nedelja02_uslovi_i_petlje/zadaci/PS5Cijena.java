import java.util.Scanner;

// +10% pa -10%, nije ista cijena kao na pocetku
public class PS5Cijena {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Pocetna cijena: ");
        double pocetna = sc.nextDouble();
        double poslijePovecanja = pocetna * 1.10;
        double konacna = poslijePovecanja * 0.90;
        System.out.printf("%.2f%n", konacna);
    }
}
