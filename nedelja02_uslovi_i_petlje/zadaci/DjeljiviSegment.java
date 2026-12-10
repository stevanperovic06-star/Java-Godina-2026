import java.util.Scanner;

// interval (a, b), krajevi ne ulaze
public class DjeljiviSegment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi a, b i djelilac: ");
        int a = sc.nextInt(), b = sc.nextInt(), djelilac = sc.nextInt();
        int suma = 0, broj = 0;
        for (int i = a + 1; i < b; i++) {
            if (i % djelilac == 0) {
                suma += i;
                broj++;
            }
        }
        System.out.println("Suma: " + suma);
        System.out.println("Broj elemenata: " + broj);
    }
}
