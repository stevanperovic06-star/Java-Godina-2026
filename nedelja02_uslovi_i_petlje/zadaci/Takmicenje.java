import java.util.Scanner;

// ako je isti zbir, pobjedjuje onaj sa vise poena iz programiranja
public class Takmicenje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Prvi takmicar (matematika programiranje): ");
        int m1 = sc.nextInt(), p1 = sc.nextInt();
        System.out.print("Drugi takmicar (matematika programiranje): ");
        int m2 = sc.nextInt(), p2 = sc.nextInt();
        int ukupno1 = m1 + p1;
        int ukupno2 = m2 + p2;
        if (ukupno1 > ukupno2 || (ukupno1 == ukupno2 && p1 > p2)) {
            System.out.println("Pobjednik je prvi takmicar!");
        } else {
            System.out.println("Pobjednik je drugi takmicar!");
        }
    }
}
