import java.util.Scanner;

// sportista obidje teren 4 puta
public class Trening {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi duzinu i sirinu terena: ");
        double d = sc.nextDouble(), s = sc.nextDouble();
        double obim = 2 * (d + s);
        System.out.printf("%.2f m%n", 4 * obim);
    }
}
