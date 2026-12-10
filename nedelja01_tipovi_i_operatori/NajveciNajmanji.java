import java.util.Scanner;

public class NajveciNajmanji {
    public static void main(String[] args) {
        int a, b, c, najmanji, najveci;
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi a: ");
        a = u.nextInt();
        System.out.print("Unesi b: ");
        b = u.nextInt();
        System.out.print("Unesi c: ");
        c = u.nextInt();
        najmanji = a;
        najveci = a;
        if (najmanji > b) najmanji = b;
        if (najmanji > c) najmanji = c;
        if (najveci < b) najveci = b;
        if (najveci < c) najveci = c;
        System.out.printf("Najmanji broj je %d, a najveci %d.%n", najmanji, najveci);
    }
}
