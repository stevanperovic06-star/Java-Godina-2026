import java.util.Scanner;

public class BastaTrougao {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi tri stranice: ");
        int a = sc.nextInt(), b = sc.nextInt(), c = sc.nextInt();
        // svaka stranica manja od zbira druge dvije
        if (a + b > c && a + c > b && b + c > a) {
            System.out.println("Moze se napraviti basta.");
        } else {
            System.out.println("Ne moze se napraviti basta.");
        }
    }
}
