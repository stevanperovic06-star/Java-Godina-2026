import java.util.Scanner;

// kod = proizvod cifara - zbir cifara
public class TajnaVrata {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi trocifren broj: ");
        int n = Math.abs(sc.nextInt());
        int a = n / 100, b = (n / 10) % 10, c = n % 10;
        int kod = (a * b * c) - (a + b + c);
        System.out.println("Kod: " + kod);
    }
}
