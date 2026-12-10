import java.util.Scanner;

// 0 - slobodno polje, 1 - zauzeto, gledamo susjede zadate pozicije
public class SlobodnaPolja {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("String od 0 i 1: ");
        String s = sc.next();
        System.out.print("Pozicija: ");
        int pos = sc.nextInt();
        if (pos < 0 || pos >= s.length() || s.length() < 2) {
            System.out.println("Neispravna pozicija");
            return;
        }
        boolean slobodno;
        if (pos == 0)
            slobodno = s.charAt(1) == '0';
        else if (pos == s.length() - 1)
            slobodno = s.charAt(pos - 1) == '0';
        else
            slobodno = s.charAt(pos - 1) == '0' || s.charAt(pos + 1) == '0';
        System.out.println(slobodno ? 1 : 0);
    }
}
