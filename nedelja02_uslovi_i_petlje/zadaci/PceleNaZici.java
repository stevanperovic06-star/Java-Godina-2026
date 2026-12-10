import java.util.Scanner;

// zica je y = 2x^2 - 5
public class PceleNaZici {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Broj pcela: ");
        int n = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            System.out.print("Pcela " + i + " (x y): ");
            int x = sc.nextInt(), y = sc.nextInt();
            if (y == 2 * x * x - 5)
                System.out.println("Pcela " + i + " je na zici: (" + x + ", " + y + ")");
        }
    }
}
