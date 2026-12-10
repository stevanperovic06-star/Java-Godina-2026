import java.util.Scanner;

public class PovrsinaPapira {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Unesi sirinu i visinu u mm: ");
        double sirinaMm = sc.nextDouble(), visinaMm = sc.nextDouble();
        double pCm2 = (sirinaMm * visinaMm) / 100.0; // 1cm2 = 100mm2
        System.out.printf("%.2f cm2%n", pCm2);
    }
}
