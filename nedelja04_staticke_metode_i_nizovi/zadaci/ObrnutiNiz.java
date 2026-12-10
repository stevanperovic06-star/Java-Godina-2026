public class ObrnutiNiz {
    public static void main(String[] args) {
        int[] niz = new int[10];
        for (int i = 0; i < niz.length; i++)
            niz[i] = i + 1;
        System.out.println("Originalni niz:");
        for (int x : niz)
            System.out.print(x + " ");
        System.out.println("\nObrnuto:");
        for (int i = niz.length - 1; i >= 0; i--)
            System.out.print(niz[i] + " ");
        System.out.println();
    }
}
