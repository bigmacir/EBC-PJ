package ukol3;

import java.util.Random;

public class Ukol3 {

    public static void main(String[] args) throws InterruptedException {
        Thread vlakno = new Thread(new Vypocet());
        vlakno.start();
        Thread.sleep(5000);
        vlakno.interrupt();
        vlakno.join();
        System.out.println("Hlavní vlákno končí.");
    }
}

class Vypocet implements Runnable {
    Random random = new Random();
    long pocet = 0;
    double soucet = 0;

    @Override
    public void run() {
        long posledniVypis = System.nanoTime();
        while(!Thread.currentThread().isInterrupted()) {
            soucet += random.nextDouble();
            pocet++;
            long nyni = System.nanoTime();
            if (nyni - posledniVypis >= 1_000_000_000) {
                System.out.println("Zpracovano cisel: " + pocet);
                posledniVypis = nyni;
            }
        }
        System.out.println("Výpočet přerušen.");
        System.out.println("Zpracováno čísel: " + pocet);
        System.out.println("Vypočítaný průměr " + soucet / pocet);
    }
}
