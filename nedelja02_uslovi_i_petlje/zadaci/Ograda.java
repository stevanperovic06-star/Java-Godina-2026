import java.util.Scanner;

public class Ograda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int d = sc.nextInt(), s = sc.nextInt(), r = sc.nextInt();
        int duzinaOgrade = 2 * ((d + 2 * r) + (s + 2 * r));
        System.out.println(duzinaOgrade);
    }
}
