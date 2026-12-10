import java.util.Scanner;

// blago je 2 desno i 3 ispod kuce
public class Blago {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hrast G (x y): ");
        double xG = sc.nextDouble(), yG = sc.nextDouble();
        System.out.print("Kuca K (x y): ");
        double xK = sc.nextDouble(), yK = sc.nextDouble();
        double xT = xK + 2, yT = yK - 3;
        double vazdusno = Math.hypot(xG - xT, yG - yT);
        double prekoKuce = Math.hypot(xG - xK, yG - yK) + Math.hypot(xK - xT, yK - yT);
        System.out.printf("Blago je na (%.2f, %.2f)%n", xT, yT);
        System.out.printf("Hrast -> blago: %.6f%n", vazdusno);
        System.out.printf("Hrast -> kuca -> blago: %.6f%n", prekoKuce);
    }
}
