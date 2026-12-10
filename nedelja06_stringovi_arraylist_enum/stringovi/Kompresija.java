import java.util.Scanner;

// aaabbcccc -> a3b2c4, abc -> abc
public class Kompresija {
    public static String kompresuj(String s) {
        if (s.isEmpty())
            return s;
        StringBuilder rez = new StringBuilder();
        int brojac = 1;
        for (int i = 1; i <= s.length(); i++) {
            if (i < s.length() && s.charAt(i) == s.charAt(i - 1)) {
                brojac++;
            } else {
                rez.append(s.charAt(i - 1));
                if (brojac > 1)
                    rez.append(brojac);
                brojac = 1;
            }
        }
        return rez.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi string: ");
        System.out.println(kompresuj(sc.nextLine()));
    }
}
