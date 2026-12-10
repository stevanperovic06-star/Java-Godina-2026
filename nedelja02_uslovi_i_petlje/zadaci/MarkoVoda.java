import java.util.Scanner;

// pola litra na svaki sat voznje, zaokruzeno na donje cijelo
public class MarkoVoda {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Vrijeme u satima: ");
        double sati = sc.nextDouble();
        int litara = (int) Math.floor(sati * 0.5);
        System.out.println(litara);
    }
}
