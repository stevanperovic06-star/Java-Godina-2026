import java.util.Scanner;

public class PoredjenjeStringova {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Prvi string: ");
        String s1 = sc.nextLine().trim();
        System.out.print("Drugi string: ");
        String s2 = sc.nextLine().trim();
        System.out.println(s1.equalsIgnoreCase(s2) ? "Isti su" : "Nisu isti");
    }
}
