import java.util.Scanner;

public class EvidencijaTemperatura {
    private double[] temperature;
    public EvidencijaTemperatura(double[] temperature) {
        this.temperature = temperature;
    }
    public double[] getTemperature() {
        return temperature;
    }
    public void setTemperature(double[] temperature) {
        this.temperature = temperature;
    }
    public double prosjecnaTemperatura(double[] niz) {
        double suma = 0;
        for (double t : niz)
            suma += t;
        return suma / niz.length;
    }
    public double maksimalnaTemperatura(double[] niz) {
        double max = niz[0];
        for (int i = 1; i < niz.length; i++)
            if (niz[i] > max)
                max = niz[i];
        return max;
    }
    public static void ispisiNiz(double[] niz) {
        for (double t : niz)
            System.out.print(t + " ");
        System.out.println();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] temp = new double[5];
        System.out.println("Unesi 5 temperatura:");
        for (int i = 0; i < temp.length; i++) {
            System.out.print("Temperatura " + (i + 1) + ": ");
            temp[i] = sc.nextDouble();
        }
        EvidencijaTemperatura ev = new EvidencijaTemperatura(temp);
        System.out.println("Broj temperatura: " + ev.getTemperature().length);
        ispisiNiz(ev.getTemperature());
        System.out.print("Unesi temperaturu za provjeru: ");
        double trazena = sc.nextDouble();
        int brojPojava = 0;
        for (double t : ev.getTemperature())
            if (t == trazena)
                brojPojava++;
        if (brojPojava > 0)
            System.out.println("Temperatura " + trazena + " postoji u nizu.");
        else
            System.out.println("Temperatura " + trazena + " ne postoji u nizu.");
        // pravimo novi niz bez te temperature
        double[] novi = new double[ev.getTemperature().length - brojPojava];
        int j = 0;
        for (double t : ev.getTemperature())
            if (t != trazena)
                novi[j++] = t;
        ev.setTemperature(novi);
        System.out.println("Azurirani niz:");
        ispisiNiz(ev.getTemperature());
        if (novi.length > 0) {
            System.out.println("Prosjecna temperatura: " + ev.prosjecnaTemperatura(novi));
            System.out.println("Maksimalna temperatura: " + ev.maksimalnaTemperatura(novi));
        }
    }
}
