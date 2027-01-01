package cv8;

/**
 * Třída reprezentuje <b>zaměstnance</b>.
 *
 * @author Petr Jedlička
 * @version 1.0
 * @since 1.8
 */

public class Zamestnanec {

    private int hrubaMzda, socPojZamestnanec;

    public Zamestnanec(int hrubaMzda) {
        setHrubaMzda(hrubaMzda);
    }

    public void setHrubaMzda(int hrubaMzda) {
        this.hrubaMzda = hrubaMzda;
    }

    void calculateSocPojZamestnanec() {         // 6,5 % sociální pojištění + 0,6 % nemocenské pojištění
        socPojZamestnanec =  (int) Math.ceil(hrubaMzda * 0.071);
    }

    public int getSocPojZamestnanec() {
        return socPojZamestnanec;
    }

    public int getZdravPojZamestnanec() {
        return calculateZdravPojZamestnanec(hrubaMzda);
    }

    /**
     * Metoda počítá zdrav. poj. na str. zaměstnance.
     *
     * @param hrubaMzda Hrubá mzda zaměstnance.
     * @return Zdrav. poj. na str. zaměstnance.
     * @exception RuntimeException Když soubor neexistuje.
     */

    static int calculateZdravPojZamestnanec(int hrubaMzda) {    // 4,5 % za zdravotní pojištění
        return (int) Math.ceil(hrubaMzda * 0.045);
    }
}

