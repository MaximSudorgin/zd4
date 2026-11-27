import java.util.concurrent.atomic.AtomicInteger;

public class Main {

    static final int MAX = 100000000;
    static AtomicInteger steps = new AtomicInteger();
    static AtomicInteger result = new AtomicInteger();

    static boolean finished() {
        return steps.incrementAndGet() > MAX;
    }

    public static void main(String[] args) throws InterruptedException {
        Counter c1 = new Counter();
        Counter c2 = new Counter();
        c1.start();
        c2.start();
        c1.join();
        c2.join();

        System.out.println(«Expected: « + MAX);
        System.out.println(«Result: « + result.get());
    }
}

class Counter extends Thread {
    @Override
    public void run() {
        while (true) {
            if (Main.finished()) {
                break;
            }
            // раньше было result++ и значения терялись,
            // потому что два потока могли одновременно прочитать одно число.
            // AtomicInteger прибавляет за одно действие
            Main.result.incrementAndGet();
        }
    }
}
