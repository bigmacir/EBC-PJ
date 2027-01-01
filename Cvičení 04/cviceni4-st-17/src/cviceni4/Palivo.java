package cviceni4;

public enum Palivo {
    BENZIN(95),
    NAFTA(55),
    LPG(105),
    CNG(125);

    private int oktCetCislo;

    Palivo(int oktCetCislo) {
        this.oktCetCislo = oktCetCislo;
    }

    public int getOktCetCislo() {
        return oktCetCislo;
    }
}
