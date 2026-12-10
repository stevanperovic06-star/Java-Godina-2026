import java.util.Scanner;

// suma kvadrata brojeva iz [start, end] koji su djeljivi sa 2 a nisu sa 4
public class KvadratiSegment {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi start i end: ");
        int start = sc.nextInt(), end = sc.nextInt();
        int suma = 0;
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0 && i % 4 != 0)
                suma += i * i;
        }
        System.out.println("Suma: " + suma);
    }
}
