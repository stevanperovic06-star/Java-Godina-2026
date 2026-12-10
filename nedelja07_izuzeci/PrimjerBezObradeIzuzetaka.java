import java.util.Scanner;

// probati unos 0 5 (ArithmeticException) i 5 abc (InputMismatchException)
public class PrimjerBezObradeIzuzetaka {
    public static void main(String[] args) {
        Scanner unos = new Scanner(System.in);
        System.out.print("Unijeti imenilac i brojilac: ");
        int imenilac = unos.nextInt();
        int brojilac = unos.nextInt();
        int rezultat = kolicnik(imenilac, brojilac);
        System.out.printf("%d / %d = %d%n", brojilac, imenilac, rezultat);
    }
    public static int kolicnik(int im, int br) {
        return br / im;
    }
}
