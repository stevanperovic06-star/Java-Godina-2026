import java.util.Scanner;

// da li su prva i zadnja cifra broja iste
public class Cifre {
    public static void main(String[] args) {
        int n, cifNajm, cifNajv = 0;
        Scanner u = new Scanner(System.in);
        System.out.print("Unesi prirodan broj N: ");
        n = u.nextInt();
        cifNajm = n % 10;
        while (n != 0) {
            cifNajv = n % 10;
            n = n / 10;
        }
        if (cifNajm == cifNajv)
            System.out.printf("Cifre %d i %d su iste.%n", cifNajv, cifNajm);
        else
            System.out.printf("Cifre %d i %d nisu iste.%n", cifNajv, cifNajm);
    }
}
