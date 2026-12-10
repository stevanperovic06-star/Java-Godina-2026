import java.util.Scanner;

public class Pikado {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Centar table (x y): ");
        int cx = sc.nextInt(), cy = sc.nextInt();
        System.out.print("Poluprecnik table: ");
        int r = sc.nextInt();
        System.out.print("Pogodak strelice (x y): ");
        int x = sc.nextInt(), y = sc.nextInt();
        double udaljenost = Math.sqrt(Math.pow(x - cx, 2) + Math.pow(y - cy, 2));
        if (udaljenost <= r)
            System.out.println("Strelica je pogodila tablu!");
        else
            System.out.println("Strelica je promasila tablu.");
    }
}
