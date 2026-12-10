import java.util.Scanner;

public class Podstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Prvi string: ");
        String a = sc.nextLine();
        System.out.print("Drugi string: ");
        String b = sc.nextLine();
        if (a.contains(b))
            System.out.println("Drugi string jeste podstring prvog");
        else
            System.out.println("Drugi string nije podstring prvog");
    }
}
