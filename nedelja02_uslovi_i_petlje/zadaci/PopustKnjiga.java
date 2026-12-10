import java.util.Scanner;

public class PopustKnjiga {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cijena knjige: ");
        double cijena = sc.nextDouble();
        System.out.print("Popust u %: ");
        double popust = sc.nextDouble();
        double konacno = cijena * (1 - popust / 100.0);
        System.out.printf("Konacna cijena: %.2f%n", konacno);
    }
}
