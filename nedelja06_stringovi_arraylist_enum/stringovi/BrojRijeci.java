import java.util.Scanner;

public class BrojRijeci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi recenicu: ");
        String linija = sc.nextLine().trim();
        if (linija.isEmpty()) {
            System.out.println(0);
            return;
        }
        // \\s+ -> jedan ili vise razmaka
        String[] rijeci = linija.split("\\s+");
        System.out.println("Broj rijeci: " + rijeci.length);
    }
}
