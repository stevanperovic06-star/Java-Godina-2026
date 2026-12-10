import java.util.Scanner;

// 153 = 1^3 + 5^3 + 3^3
public class NarcissisticNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi broj: ");
        int n = sc.nextInt();
        int brojCifara = String.valueOf(n).length();
        int suma = 0, temp = n;
        while (temp > 0) {
            int cifra = temp % 10;
            suma += (int) Math.pow(cifra, brojCifara);
            temp /= 10;
        }
        System.out.println(suma == n ? "Da" : "Ne");
    }
}
