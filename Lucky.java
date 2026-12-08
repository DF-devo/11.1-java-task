import java.util.concurrent.atomic.AtomicInteger;

public class Lucky {
    static AtomicInteger x = new AtomicInteger();
    static AtomicInteger count = new AtomicInteger();

    static class LuckyThread extends Thread {
        @Override
        public void run() {
            int locx;
            while ((locx = x.incrementAndGet()) <= 999999) {
                if ((locx % 10) + (locx / 10) % 10 + (locx / 100) % 10 == (locx / 1000)
                        % 10 + (locx / 10000) % 10 + (locx / 100000) % 10) {
                    System.out.println(locx);
                    count.incrementAndGet();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new LuckyThread();
        Thread t2 = new LuckyThread();
        Thread t3 = new LuckyThread();
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("Total: " + count);
    }
}
