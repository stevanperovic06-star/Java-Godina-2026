import java.util.Scanner;

public class PotrosnjaStruje {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Broj domacinstava: ");
        int n = sc.nextInt();
        int ukupno = 0, preko500 = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Potrosnja za domacinstvo " + i + " (kWh): ");
            int p = sc.nextInt();
            ukupno += p;
            if (p > 500)
                preko500 += p;
        }
        System.out.println("Ukupna potrosnja: " + ukupno + " kWh");
        System.out.println("Zbir preko 500 kWh: " + preko500 + " kWh");
    }
}
