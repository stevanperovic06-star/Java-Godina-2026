import java.util.Scanner;

// n = abcdef, provjera a*c + 2 + f == b + d*e
public class SestocifreniBroj {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi sestocifreni broj: ");
        int n = sc.nextInt();
        if (n < 100000 || n > 999999) {
            System.out.println("Broj nije sestocifren!");
            return;
        }
        int a = n / 100000;
        int b = (n / 10000) % 10;
        int c = (n / 1000) % 10;
        int d = (n / 100) % 10;
        int e = (n / 10) % 10;
        int f = n % 10;
        if (a * c + 2 + f == b + d * e)
            System.out.println("Uslov je ispunjen.");
        else
            System.out.println("Uslov nije ispunjen.");
    }
}
