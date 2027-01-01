package ukol1;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();
        Plus plus = new Plus(counter);
        Thread minus = new Thread(new Minus(counter));
        plus.start();
        minus.start();
        plus.join();
        minus.join();
        System.out.println(counter.getX());
    }
}