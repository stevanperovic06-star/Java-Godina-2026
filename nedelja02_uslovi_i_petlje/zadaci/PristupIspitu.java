import java.util.Scanner;

// seminarski: 1 - svi predati, 0 - bar jedan nije
public class PristupIspitu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Procenat prisustva: ");
        int prisustvo = sc.nextInt();
        System.out.print("Seminarski (0/1): ");
        int seminarski = sc.nextInt();
        if (prisustvo > 75 && seminarski == 1) {
            System.out.println("Student moze pristupiti ispitu.");
        } else {
            System.out.println("Student ne moze pristupiti ispitu.");
        }
    }
}
