// throw, ponovno bacanje, finally i propagacija kroz metode
public class BacanjeIzuzetka {
    public static void bacaIzuzetak() throws Exception {
        try {
            System.out.println("try blok");
            throw new Exception("Nas izuzetak");
        } catch (Exception e) {
            System.out.println("Izuzetak uhvacen: " + e.getMessage());
            throw e;
        } finally {
            // izvrsi se prije nego sto izuzetak ode u main
            System.out.println("finally blok");
        }
    }
    public static void metodaA() throws Exception {
        metodaB();
    }
    public static void metodaB() throws Exception {
        throw new Exception("Greska iz metodeB");
    }
    public static void main(String[] args) {
        try {
            bacaIzuzetak();
        } catch (Exception e) {
            System.out.println("Izuzetak obradjen u main()");
        }
        try {
            metodaA();
        } catch (Exception e) {
            System.out.println("Propagacija: " + e.getMessage());
        }
        try {
            int rezultat = 10 / 2;
            System.out.println(rezultat);
        } catch (ArithmeticException e) {
            System.out.println("Greska");
        } finally {
            System.out.println("Kraj obrade");
        }
    }
}
