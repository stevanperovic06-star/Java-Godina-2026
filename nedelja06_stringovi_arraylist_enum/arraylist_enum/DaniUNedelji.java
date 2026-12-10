public enum DaniUNedelji {
    PONEDELJAK, UTORAK, SRIJEDA, CETVRTAK, PETAK, SUBOTA, NEDELJA;
    public boolean isWeekend() {
        return this == SUBOTA || this == NEDELJA;
    }
    public boolean isWeekDay() {
        return !isWeekend();
    }
    @Override
    public String toString() {
        return name().charAt(0) + name().substring(1).toLowerCase();
    }
}
