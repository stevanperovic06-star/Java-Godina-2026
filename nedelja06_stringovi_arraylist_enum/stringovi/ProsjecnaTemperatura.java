import java.util.Scanner;

// "10 12 11 10 13 15 14 12 12 15" -> 12
public class ProsjecnaTemperatura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Temperature: ");
        String linija = sc.nextLine().trim();
        if (linija.isEmpty()) {
            System.out.println(0);
            return;
        }
        String[] dijelovi = linija.split("\\s+");
        int suma = 0;
        for (String d : dijelovi)
            suma += Integer.parseInt(d);
        System.out.println(suma / dijelovi.length);
    }
}
