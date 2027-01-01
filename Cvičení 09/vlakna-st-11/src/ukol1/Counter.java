package ukol1;

public class Counter {
    private int x = 0;

    public int getX() {
        return x;
    }

    public void increment() {x++;}

    public void decrement() {x--;}
}

class Plus extends Thread {

    Counter counter;

    public Plus(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100_000_000; i++) {
            synchronized (counter) {
                counter.increment();
            }
        }
    }
}

class Minus implements Runnable {

    Counter counter;

    public Minus(Counter counter) {
        this.counter = counter;
    }

    @Override
    public void run() {
        for (int i = 0; i < 100_000_000; i++) {
            synchronized (counter) {
                counter.decrement();
            }
        }
    }
}
