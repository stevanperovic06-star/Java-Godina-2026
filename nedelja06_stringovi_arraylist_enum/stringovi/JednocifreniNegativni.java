import java.util.Scanner;

// +23-2-32+4-22-4 -> 2
public class JednocifreniNegativni {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi string: ");
        String s = sc.nextLine().trim();
        int brojac = 0;
        for (int i = 0; i < s.length() - 1; i++) {
            if (s.charAt(i) == '-' && Character.isDigit(s.charAt(i + 1))) {
                // jednocifren je ako poslije te cifre nema jos jedne cifre
                if (i + 2 >= s.length() || !Character.isDigit(s.charAt(i + 2)))
                    brojac++;
            }
        }
        System.out.println(brojac);
    }
}
