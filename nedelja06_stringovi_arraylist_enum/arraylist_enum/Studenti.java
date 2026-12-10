public enum Studenti {
    PETAR_PETROVIC(8, 9, 10),
    MILICA_MILIC(9, 9, 8),
    IVAN_IVANOVIC(10, 10, 9),
    JOVANA_JOVANOVIC(7, 8, 8),
    MARKO_MARKOVIC(6, 7, 8);
    private final int ocjena1;
    private final int ocjena2;
    private final int ocjena3;
    Studenti(int ocjena1, int ocjena2, int ocjena3) {
        this.ocjena1 = ocjena1;
        this.ocjena2 = ocjena2;
        this.ocjena3 = ocjena3;
    }
    public double prosjek() {
        return (ocjena1 + ocjena2 + ocjena3) / 3.0;
    }
    // PETAR_PETROVIC -> Petar Petrovic
    @Override
    public String toString() {
        String[] dijelovi = name().split("_");
        String ime = dijelovi[0].charAt(0) + dijelovi[0].substring(1).toLowerCase();
        String prezime = dijelovi[1].charAt(0) + dijelovi[1].substring(1).toLowerCase();
        return ime + " " + prezime;
    }
}
