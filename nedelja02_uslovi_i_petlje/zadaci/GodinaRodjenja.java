import java.time.LocalDate;
import java.util.Scanner;

public class GodinaRodjenja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Koliko Milos ima godina: ");
        int n = sc.nextInt();
        int godina = LocalDate.now().getYear();
        System.out.println("Rodjen je " + (godina - n) + ". godine");
    }
}
