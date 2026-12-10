import java.util.Scanner;

// staza je prsten izmedju R1 i R2, brojimo trkace u prstenu i gornjoj poluravni
public class TrkaciStaza {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("cx cy R1 R2: ");
        double cx = sc.nextDouble(), cy = sc.nextDouble();
        double r1 = sc.nextDouble(), r2 = sc.nextDouble();
        System.out.print("N: ");
        int n = sc.nextInt();
        int brojac = 0;
        double maxD2 = -1, farX = 0, farY = 0;
        for (int i = 0; i < n; i++) {
            double x = sc.nextDouble(), y = sc.nextDouble();
            double dx = x - cx, dy = y - cy;
            double d2 = dx * dx + dy * dy; // poredimo kvadrate da ne vadimo korijen
            if (d2 >= r1 * r1 && d2 <= r2 * r2 && y >= cy)
                brojac++;
            if (d2 > maxD2) {
                maxD2 = d2;
                farX = x;
                farY = y;
            }
        }
        System.out.println(brojac);
        System.out.printf("%.6f %.6f %.6f%n", farX, farY, Math.sqrt(maxD2));
    }
}
