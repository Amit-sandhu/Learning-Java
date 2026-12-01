import java.util.concurrent.Semaphore;

class counter {
    Semaphore sem = new Semaphore(2);

    void use() {
        try {
            sem.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        } finally {
            System.out.println("Counter is Taken");
            sem.release();
        }
    }
}

public class cashCounter {
    public static void main(String[] args) {
        
    }
}
