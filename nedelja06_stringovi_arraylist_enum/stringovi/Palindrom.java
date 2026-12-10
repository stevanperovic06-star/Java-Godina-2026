import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi rijec: ");
        String s = sc.next().trim();
        String obrnuto = new StringBuilder(s).reverse().toString();
        System.out.println(s.equalsIgnoreCase(obrnuto) ? "DA" : "NE");
    }
}
