package shared_counter;

public class counter extends Thread {
    static int scounter = 0;

    synchronized void increment() {
        for (int i = 0; i < 1000; i++) {
            scounter++;
        }
        System.out.println(Thread.currentThread().getName() + " incremented 1000 times");
    }

}

class threads extends counter {
    counter c;

    threads(counter c) {
        this.c = c;
    }

    public void run() {
        c.increment();
    }

    public static void main(String[] args) throws InterruptedException {
        counter c = new counter();
        for (int i = 0; i < 5000; i++) {
            scounter++;
        }
        System.out.println("Counter : " + scounter);
        scounter = 0;

        for (int i = 0; i < 5; i++) {
            threads t = new threads(c);
            t.start();
        }
        sleep(1000);
        System.out.println(scounter);
    }
}