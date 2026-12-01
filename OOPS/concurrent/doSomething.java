package concurrent;

import java.util.concurrent.locks.ReentrantLock;

class Account{

    ReentrantLock r;

    Account(ReentrantLock lock){
        this.r = lock;
    }

    void doSomething(){
        r.lock();
        System.out.println("did something");
        doSomethingMore();
        r.unlock();
    }

    void doSomethingMore(){
        r.lock();
        System.out.println("did something more");
        r.unlock();
    }
}

public class doSomething {
    public static void main(String[] args) {
        
        ReentrantLock lock = new ReentrantLock();
        Account acc = new Account(lock);

        Thread t1 = new Thread();

    }
}