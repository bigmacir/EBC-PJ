package cviceni5;

import java.util.Objects;
import java.util.Random;

public class Osoba {

    private String jmeno;
    private boolean zena;
    private int vyska;
    private static final Random RANDOM = new Random();

    public Osoba() {
        this.jmeno = nahodneJmeno(2, 5);
        this.zena = RANDOM.nextBoolean();
        this.vyska = RANDOM.nextInt(150, 201);
    }

    public static String nahodneJmeno(int minDelka, int maxDelka) {
        int delkaJmena = RANDOM.nextInt(minDelka, maxDelka + 1);
        StringBuilder sb = new StringBuilder(delkaJmena);
        for (int i = 0; i < delkaJmena; i++) {
            char pismeno = (char) ('a' + RANDOM.nextInt(26));
            sb.append(pismeno);
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj instanceof Osoba osoba) {
            return zena == osoba.isZena() && vyska == osoba.getVyska()
                    && jmeno.equals(osoba.getJmeno());
        }
        return false;
    }

    public String getJmeno() {
        return jmeno;
    }

    public boolean isZena() {
        return zena;
    }

    public int getVyska() {
        return vyska;
    }

    @Override
    public String toString() {
        return "Osoba{" +
                "jmeno='" + jmeno + '\'' +
                ", zena=" + zena +
                ", vyska=" + vyska +
                '}';
    }
}

class ExtraNevhodnaOsoba extends Osoba {
    @Override
    public int hashCode() {
        return 5;
    }
}

class NevhodnaOsoba extends Osoba {
    @Override
    public int hashCode() {
        return getVyska();
    }
}

class PrijatelnaOsoba extends Osoba {
    @Override
    public int hashCode() {
        return getVyska() * (isZena() ? 2 : 1);
    }
}

class PerfektniOsoba extends Osoba {
    @Override
    public int hashCode() {
        int vysledek = this.isZena() ? 1 : 0;
        vysledek = 31 * vysledek + getVyska();
        vysledek = 31 * vysledek + getJmeno().hashCode();
        return vysledek;
    }
}

class ObjectsHashOsoba extends Osoba {
    @Override
    public int hashCode() {
        return Objects.hash(isZena(), getVyska(), getJmeno());
    }
}

class ObjectsHashCodeOsoba extends Osoba {
    @Override
    public int hashCode() {
        return Objects.hashCode(this);
    }
}