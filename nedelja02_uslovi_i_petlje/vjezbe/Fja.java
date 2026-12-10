import java.util.Scanner;

// f(x) = x^2 za x<1, 2-x za 1<=x<5, (x^3-1)/5 za x>=5
public class Fja {
    public static void main(String[] args) {
        int x;
        float f;
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi x: ");
        x = u.nextInt();
        if (x < 1) {
            f = x * x;
        } else if (x < 5) {
            f = 2 - x;
        } else {
            f = (float) (x * x * x - 1) / 5;
        }
        System.out.printf("f(%d) = %.2f%n", x, f);
    }
}
