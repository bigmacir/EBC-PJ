package cviceni6;

public class Zamestnanec {

    int hrubaMzda, socPojZamestnanec;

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

    static int calculateZdravPojZamestnanec(int hrubaMzda) {    // 4,5 % za zdravotní pojištění
        return (int) Math.ceil(hrubaMzda * 0.045);
    }
}
