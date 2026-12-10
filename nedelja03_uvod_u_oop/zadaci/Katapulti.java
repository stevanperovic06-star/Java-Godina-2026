import java.util.Scanner;

// dvorac u (0,0), katapult prijeti ako je |x|+|y| <= D
public class Katapulti {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("N, D, HD i KA: ");
        int n = sc.nextInt();
        long d = sc.nextLong();
        long hd = sc.nextLong();
        long ka = sc.nextLong();
        int prijetnje = 0;
        for (int i = 0; i < n; i++) {
            long x = sc.nextLong();
            long y = sc.nextLong();
            if (Math.abs(x) + Math.abs(y) <= d)
                prijetnje++;
        }
        System.out.println("Katapulta u dometu: " + prijetnje);
        if ((long) prijetnje * ka >= hd)
            System.out.println("Dvorac unisten");
        else
            System.out.println("Dvorac nije unisten");
    }
}
