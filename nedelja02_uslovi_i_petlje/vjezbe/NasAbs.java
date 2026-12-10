import java.util.Scanner;

public class NasAbs {
    public static void main(String[] args) {
        int n, pom;
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi N: ");
        n = u.nextInt();
        pom = n;
        if (n < 0) n = -n;
        System.out.printf("|%d| = %d%n", pom, n);
    }
}
