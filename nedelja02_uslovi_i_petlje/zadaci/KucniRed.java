import java.util.Scanner;

// buka zabranjena prije 6h, od 13 do 17h i poslije 22h
public class KucniRed {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi sat (0-23): ");
        int sat = sc.nextInt();
        if (sat < 6 || (sat >= 13 && sat < 17) || sat >= 22) {
            System.out.println("Radnici ne smiju praviti buku.");
        } else {
            System.out.println("Radnici mogu izvoditi bucne radove.");
        }
    }
}
