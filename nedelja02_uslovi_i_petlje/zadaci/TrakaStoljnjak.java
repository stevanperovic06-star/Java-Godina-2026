import java.util.Scanner;

// iz povrsine kruga nadjemo r, pa obim
public class TrakaStoljnjak {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi povrsinu stoljnjaka: ");
        double p = sc.nextDouble();
        double r = Math.sqrt(p / Math.PI);
        double duzinaTrake = 2 * Math.PI * r;
        System.out.printf("%.2f%n", duzinaTrake);
    }
}
