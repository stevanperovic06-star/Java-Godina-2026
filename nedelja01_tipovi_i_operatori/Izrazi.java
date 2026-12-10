// zadaci 1-5 sa vjezbi 1, vrijednosti promjenljivih poslije izraza
public class Izrazi {
    public static void main(String[] args) {
        // 1
        short a = 32767, b = 1, c;
        c = (short) (a + b);
        System.out.println("1. c = " + c);
        // 2 - cjelobrojno dijeljenje, pa tek onda float
        int A = 5;
        float B = 5 * A / 7;
        System.out.println("2. B = " + B);
        B = 5 * A / 7f;
        System.out.println("   tacno B = " + B);
        // 3
        int s1, s2, q = 8;
        s1 = 1;
        s2 = ++s1 + 5;
        System.out.println("3. s1=" + s1 + " s2=" + s2);
        s1 = s2++;
        System.out.println("   s1=" + s1 + " s2=" + s2);
        s2 += (q % 3) + q / 5 + 2;
        System.out.println("   s1=" + s1 + " s2=" + s2);
        // 4
        boolean t, x = true, y = false, i, j;
        t = x & y;
        i = !(t == true);
        j = (i) ? i : t;
        System.out.println("4. t=" + t + " i=" + i + " j=" + j);
        // 5 - & racuna obje strane, || ne racuna desnu ako je lijeva true
        int m = 3, n = -1;
        t = (m << 2 == --n) & (n == m++);
        System.out.println("5. t=" + t + " a=" + m + " b=" + n);
        t = (m << 2 != --n) || (n == ++m);
        System.out.println("   t=" + t + " a=" + m + " b=" + n);
    }
}
