import java.util.Scanner;

// izraz oblika "32+1", "3*12"...
public class Kalkulator {
    public static int izracunaj(String izraz) {
        izraz = izraz.trim();
        int idx = -1;
        char op = ' ';
        for (int i = 0; i < izraz.length(); i++) {
            char c = izraz.charAt(i);
            if (c == '+' || c == '-' || c == '*' || c == '/') {
                op = c;
                idx = i;
                break;
            }
        }
        if (idx == -1) {
            System.out.println("Operator nije pronadjen");
            return 0;
        }
        int a = Integer.parseInt(izraz.substring(0, idx).trim());
        int b = Integer.parseInt(izraz.substring(idx + 1).trim());
        switch (op) {
            case '+': return a + b;
            case '-': return a - b;
            case '*': return a * b;
            default:
                if (b == 0) {
                    System.out.println("Dijeljenje nulom!");
                    return 0;
                }
                return a / b;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi izraz: ");
        String izraz = sc.nextLine();
        System.out.println(izracunaj(izraz));
    }
}
