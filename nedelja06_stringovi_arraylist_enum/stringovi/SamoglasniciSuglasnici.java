import java.util.Scanner;

public class SamoglasniciSuglasnici {
    static boolean jeSamoglasnik(char c) {
        c = Character.toLowerCase(c);
        return c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u';
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi rijec: ");
        String s = sc.next();
        int sam = 0, sug = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                if (jeSamoglasnik(ch))
                    sam++;
                else
                    sug++;
            }
        }
        System.out.println("Samoglasnika: " + sam + ", suglasnika: " + sug);
    }
}
