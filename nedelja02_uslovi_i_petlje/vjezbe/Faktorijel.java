import java.util.Scanner;

public class Faktorijel {
    public static void main(String[] args) {
        long p = 1;
        int n;
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi prirodan broj N: ");
        n = u.nextInt();
        for (int i = 1; i <= n; i++)
            p = p * i;
        System.out.printf("%d! = %d%n", n, p);
    }
}
