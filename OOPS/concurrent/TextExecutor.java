package concurrent;

// import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

class Account1 {
    ReentrantLock r;
    int balance;

    Account1(int balance,ReentrantLock r) {
        this.balance = balance;
        this.r = r;
    }

    void setBalance() {
        r.lock();
        try {
            Thread.sleep(1000);
            this.balance = this.balance + 5;
            System.out.println(this.balance + " -> " + Thread.currentThread().getName());
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        r.unlock();
    }
}

public class TextExecutor {
    public static void main(String[] args) {
        ReentrantLock lock1 = new ReentrantLock();
        ReentrantLock lock2 = new ReentrantLock();
        Account1 a = new Account1(1000, lock1);
        Account1 b = new Account1(2000, lock2);

        Thread t1 = new Thread(()-> {
            a.setBalance();
        });
        Thread t2 = new Thread(()-> {
            a.setBalance();
        });
        Thread t3 = new Thread(()-> {
            a.setBalance();
        });
        Thread t4 = new Thread(()-> {
            b.setBalance();
        });
        Thread t5 = new Thread(()-> {
            b.setBalance();
        });

        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
    }        
}