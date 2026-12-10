public class StringBuilderBrisanje {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("programiranje");
        // delete(start, end) - end se ne brise, pa je 7 da bi obrisao 3,4,5,6
        sb.delete(3, 7);
        System.out.println(sb);
    }
}
