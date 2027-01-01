package ukol2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Ukol2B {
    final static int POCET_CISEL = 300_000_000;
    final static int POCET_VLAKEN = Runtime.getRuntime().availableProcessors();

    public static void main(String[] args) throws InterruptedException {
        int zbyvaCisel = POCET_CISEL;
        int zbyvaVlaken = POCET_VLAKEN;
        ExecutorService executor = Executors.newFixedThreadPool(POCET_VLAKEN);

        long start = System.currentTimeMillis();
        for (int i = 0; i < POCET_VLAKEN; i++) {
            int pridelitVlaknu = zbyvaCisel / zbyvaVlaken;
            executor.submit(new Vlakno(pridelitVlaknu));
            zbyvaCisel -= pridelitVlaknu;
            zbyvaVlaken--;
        }
        executor.shutdown();
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.DAYS);
        long stop = System.currentTimeMillis();
        System.out.println(stop - start + " ms");
    }
}

