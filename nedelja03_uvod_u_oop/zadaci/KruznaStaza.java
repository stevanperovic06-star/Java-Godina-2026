import java.util.Scanner;

// nova pozicija = (trenutna + K) % N
public class KruznaStaza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Broj polja N i broj poteza T: ");
        long n = sc.nextLong();
        int t = sc.nextInt();
        long pos = 0;
        for (int i = 0; i < t; i++) {
            long k = sc.nextLong();
            pos = (pos + k) % n;
            System.out.println(pos);
        }
        System.out.println("Konacna pozicija: " + pos);
    }
}
