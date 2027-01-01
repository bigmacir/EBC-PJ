package ukol2;

import java.util.Random;

public class Ukol2A {
    final static int POCET_CISEL = 300_000_000;
    final static int POCET_VLAKEN = Runtime.getRuntime().availableProcessors();

    public static void main(String[] args) throws InterruptedException {
        int zbyvaCisel = POCET_CISEL;
        int zbyvaVlaken = POCET_VLAKEN;
        Vlakno[] poleVlaken = new Vlakno[POCET_VLAKEN];
        for (int i = 0; i < POCET_VLAKEN; i++) {
            int pridelitVlaknu = zbyvaCisel / zbyvaVlaken;
            poleVlaken[i] = new Vlakno(pridelitVlaknu);
            zbyvaCisel -= pridelitVlaknu;
            zbyvaVlaken--;
        }
        long start = System.currentTimeMillis();
        for (Vlakno v: poleVlaken) { v.start(); }
        for (Vlakno v: poleVlaken) { v.join(); }
        long stop = System.currentTimeMillis();
        System.out.println(stop - start + " ms");
    }
}

class Vlakno extends Thread {
    private final int pocetCisel;

    public Vlakno(int pocetCisel) {
        this.pocetCisel = pocetCisel;
        System.out.println(pocetCisel);
    }

    @Override
    public void run() {
        Random random = new Random();
        for (int i = 0; i < pocetCisel; i++) {
            Math.tan(random.nextDouble());
        }
    }
}
