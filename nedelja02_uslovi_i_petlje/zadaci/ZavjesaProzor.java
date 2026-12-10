import java.util.Scanner;

// y raste prema dolje, gornja lijeva tacka ima manje x i y
public class ZavjesaProzor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Prozor gornja lijeva (x y): ");
        int px1 = sc.nextInt(), py1 = sc.nextInt();
        System.out.print("Prozor donja desna (x y): ");
        int px2 = sc.nextInt(), py2 = sc.nextInt();
        System.out.print("Zavjesa gornja lijeva (x y): ");
        int zx1 = sc.nextInt(), zy1 = sc.nextInt();
        System.out.print("Zavjesa donja desna (x y): ");
        int zx2 = sc.nextInt(), zy2 = sc.nextInt();
        if (zx1 <= px1 && zy1 <= py1 && zx2 >= px2 && zy2 >= py2)
            System.out.println("Zavjesa prekriva prozor.");
        else
            System.out.println("Zavjesa ne prekriva prozor.");
    }
}
