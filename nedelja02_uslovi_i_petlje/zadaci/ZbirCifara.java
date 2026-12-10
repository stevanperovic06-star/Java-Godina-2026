import java.util.Scanner;

// zbir cifara trocifrenog broja
public class ZbirCifara {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi trocifren broj: ");
        int n = Math.abs(sc.nextInt());
        int a = n / 100, b = (n / 10) % 10, c = n % 10;
        System.out.println(a + b + c);
    }
}
