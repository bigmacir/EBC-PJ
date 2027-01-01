package cv8;

/**
 * Třída pro uložení údajů o <b>zaměstnanci</b>.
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
     * Metoda vrací výši soc. poj. na základě hrubé mzdy.
     *
     * @param hrubaMzda Výše hrubé mzdy zaměstnance.
     * @return Částka soc. pojištění.
     */

    static int calculateZdravPojZamestnanec(int hrubaMzda) {    // 4,5 % za zdravotní pojištění
        return (int) Math.ceil(hrubaMzda * 0.045);
    }
}
