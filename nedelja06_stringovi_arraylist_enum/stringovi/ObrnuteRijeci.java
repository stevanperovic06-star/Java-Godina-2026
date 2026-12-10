import java.util.Scanner;

// Marko programira -> okraM arimargorp
public class ObrnuteRijeci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi recenicu: ");
        String[] rijeci = sc.nextLine().split(" ");
        StringBuilder rez = new StringBuilder();
        for (int i = 0; i < rijeci.length; i++) {
            rez.append(new StringBuilder(rijeci[i]).reverse());
            if (i < rijeci.length - 1)
                rez.append(" ");
        }
        System.out.println(rez);
    }
}
