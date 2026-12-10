import java.util.Scanner;

public class BrojProvjera {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi cijeli broj: ");
        int broj = sc.nextInt();
        String znak = broj >= 0 ? "pozitivan" : "negativan";
        String parnost = broj % 2 == 0 ? "paran" : "neparan";
        System.out.println("Broj je " + znak + "/" + parnost);
    }
}
