import java.util.Scanner;

// parna cifra -> 0, neparna -> 1, npr 15023 -> 11001
public class Enkripcija {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi cifre: ");
        String s = sc.next();
        StringBuilder rez = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int cifra = s.charAt(i) - '0';
            rez.append(cifra % 2 == 0 ? '0' : '1');
        }
        System.out.println(rez);
    }
}
