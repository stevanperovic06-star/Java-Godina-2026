import java.util.Scanner;

// 2e po satu, od sestog sata 1e
public class ParkingZarada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Broj automobila: ");
        int n = sc.nextInt();
        int zarada = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Sati za auto " + i + ": ");
            int sati = sc.nextInt();
            if (sati <= 5)
                zarada += sati * 2;
            else
                zarada += 5 * 2 + (sati - 5);
        }
        System.out.println("Ukupna zarada: " + zarada + " EUR");
    }
}
