import java.util.Scanner;

public class BrojPozitivnihNegativnih {
    public static void main(String[] args) {
        int a, b, c, brojPozitivnih = 0;
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi a: ");
        a = u.nextInt();
        System.out.print("Unesi b: ");
        b = u.nextInt();
        System.out.print("Unesi c: ");
        c = u.nextInt();
        // nulu racunamo kao pozitivan broj
        if (a >= 0) brojPozitivnih++;
        if (b >= 0) brojPozitivnih++;
        if (c >= 0) brojPozitivnih++;
        System.out.printf("Pozitivnih: %d, negativnih: %d%n", brojPozitivnih, 3 - brojPozitivnih);
    }
}
