import java.util.Scanner;

public class UcenikUspjeh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi prosjek ucenika: ");
        double prosjek = sc.nextDouble();
        if (prosjek >= 4.5)
            System.out.println("Odlican uspjeh");
        else if (prosjek >= 3.5)
            System.out.println("Vrlo dobar uspjeh");
        else if (prosjek >= 2.5)
            System.out.println("Dobar uspjeh");
        else if (prosjek >= 2.0)
            System.out.println("Dovoljan uspjeh");
        else
            System.out.println("Nedovoljan uspjeh");
    }
}
