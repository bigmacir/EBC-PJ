package cviceni4;

public class SkodaOctavia extends Automobil {

    private Palivo palivo;
    private TypMotoru typMotoru;
    private int pocetMist;

    public SkodaOctavia(Palivo palivo, TypMotoru typMotoru, int pocetMist) {
        this.palivo = palivo;
        this.typMotoru = typMotoru;
        this.pocetMist = pocetMist;
    }

    @Override
    public int pocetMist() {
        return pocetMist;
    }

    @Override
    public Palivo naCoJezdim() {
        return palivo;
    }

    @Override
    public TypMotoru mujMotor() {
        return typMotoru;
    }

    @Override
    public String toString() {
        return  getClass().getSimpleName() + "{" +
                "palivo=" + palivo +
                ", typMotoru=" + typMotoru +
                ", pocetMist=" + pocetMist +
                '}';
    }
}
