import java.util.concurrent.Semaphore;

class Printer {
    Semaphore sem = new Semaphore(3);

    void getPrintCopy() {
        try {
            sem.acquire();
            System.out.println(Thread.currentThread().getName());
            Thread.sleep(1000);
            downloadPrintCopy();
            System.out.println("printing the copy");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Print is taken");
            sem.release();
        }
    }

    void downloadPrintCopy() {
        try {
            sem.acquire();
            System.out.println(Thread.currentThread().getName());
            Thread.sleep(1000);
            System.out.println("downloading the copy");
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("download is taken");
            sem.release();
        }
    }
}

public class semaphoreTest {
    public static void main(String[] args) {
        Printer p = new Printer();

        Thread t1 = new Thread(() -> {
            p.getPrintCopy();
        });
        Thread t2 = new Thread(() -> {
            p.getPrintCopy();
        });
        Thread t3 = new Thread(() -> {
            p.getPrintCopy();
        });

        Thread t4 = new Thread(() -> {
            p.downloadPrintCopy();
        });
        Thread t5 = new Thread(() -> {
            p.downloadPrintCopy();
        });
        Thread t6 = new Thread(() -> {
            p.downloadPrintCopy();
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
    }
}