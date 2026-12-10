import java.util.Scanner;

public class MraviNaStolu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Donje lijevo tjeme stola (x y): ");
        int x1 = sc.nextInt(), y1 = sc.nextInt();
        System.out.print("Gornje desno tjeme stola (x y): ");
        int x2 = sc.nextInt(), y2 = sc.nextInt();
        System.out.print("Broj mrava: ");
        int n = sc.nextInt();
        int naIvici = 0;
        for (int i = 1; i <= n; i++) {
            System.out.print("Mrav " + i + " (x y): ");
            int x = sc.nextInt(), y = sc.nextInt();
            boolean lijevaDesna = (x == x1 || x == x2) && y >= y1 && y <= y2;
            boolean donjaGornja = (y == y1 || y == y2) && x >= x1 && x <= x2;
            if (lijevaDesna || donjaGornja)
                naIvici++;
        }
        System.out.println("Mrava na ivici: " + naIvici);
    }
}
