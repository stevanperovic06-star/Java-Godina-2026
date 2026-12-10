public class PosjeteUtakmice {
    public static void main(String[] args) {
        int[] posjete = {1200, 3400, 2800, 4100, 3900, 4500, 3200, 4700, 2900, 4300};
        int max = posjete[0];
        for (int i = 1; i < posjete.length; i++)
            if (posjete[i] > max)
                max = posjete[i];
        System.out.println("Najvise posjeta: " + max);
    }
}
