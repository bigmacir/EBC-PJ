package cv8;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ZamestnanecTest {

    @Test
    void calculateSocPojZamestnanec() {
        Zamestnanec z = new Zamestnanec(52000);
        z.calculateSocPojZamestnanec();
        int actual = z.getSocPojZamestnanec();
        int expected = 3692;
        assertEquals(expected, actual);
    }

    @Test
    void calculateZdravPojZamestnanec() {
        int actual = Zamestnanec.calculateZdravPojZamestnanec(52000);
        int expected = 2340;
        assertEquals(expected, actual);
    }
}