public class TestDani {
    public static void main(String[] args) {
        for (DaniUNedelji dan : DaniUNedelji.values())
            System.out.printf("%-10s vikend: %-5s radni dan: %s%n", dan, dan.isWeekend(), dan.isWeekDay());
        DaniUNedelji danas = DaniUNedelji.SUBOTA;
        if (danas.isWeekend())
            System.out.println(danas + " je vikend");
        else
            System.out.println(danas + " je radni dan");
    }
}
