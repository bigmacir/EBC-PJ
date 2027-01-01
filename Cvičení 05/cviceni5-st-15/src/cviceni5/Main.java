package cviceni5;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Osoba[] poleOsob = new Osoba[30000];
        Set<Osoba> mnozinaOsob = new HashSet<>();

        for (int i = 0; i < poleOsob.length; i++) {
            poleOsob[i] = new PerfektniOsoba();
        }

        long start, stop;
        start = System.currentTimeMillis();
        for (int i = 0; i < poleOsob.length; i++) {
            mnozinaOsob.add(poleOsob[i]);
        }
        stop = System.currentTimeMillis();

        System.out.println("Vlozeni prvku do mnoziny trvalo "
                + (stop - start) + " ms.");
        System.out.println("Mnozina ma " + mnozinaOsob.size() + " prvku.");

        start = System.currentTimeMillis();
        for (int i = 0; i < poleOsob.length; i++) {
            mnozinaOsob.contains(poleOsob[i]);
        }
        stop = System.currentTimeMillis();

        System.out.println("Hledani prvku v mnozine trvalo "
                + (stop - start) + " ms.");
    }
}