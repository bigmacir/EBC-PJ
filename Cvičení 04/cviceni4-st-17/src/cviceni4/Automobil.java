package cviceni4;

public abstract class Automobil implements Info, MotoroveVozidlo     {
    @Override
    public String kdoJsem() {
        return "Automobil";
    }

    public abstract int pocetMist();

    public static String naCoJezdi (MotoroveVozidlo m) {
        return m.naCoJezdim().toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null) return false;
        if (obj instanceof MotoroveVozidlo mv) {
            return this.mujMotor().equals(mv.mujMotor())
                    && this.naCoJezdim().equals(mv.naCoJezdim());
        }
        return false;
    }

    public static MotoroveVozidlo getVozidlo(Palivo palivo, TypMotoru typMotoru) {
        return new MotoroveVozidlo(){
            @Override
            public Palivo naCoJezdim() {
                return palivo;
            }

            @Override
            public TypMotoru mujMotor() {
                return typMotoru;
            }
        };
    }

}
