import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.BlockingQueue;

class Adder extends Thread {
    private final BlockingQueue<Integer> queue;

    public Adder(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                queue.put(i); 
                System.out.println("Added: " + i + " | Queue: " + queue);
                Thread.sleep(100);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Remover extends Thread {
    private final BlockingQueue<Integer> queue;

    public Remover(BlockingQueue<Integer> queue) {
        this.queue = queue;
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 10; i++) {
                int val = queue.take();
                System.out.println("Removed: " + val + " | Queue: " + queue);
                Thread.sleep(150);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class blockingQueue {
    public static void main(String[] args) {
        BlockingQueue<Integer> bq = new LinkedBlockingQueue<>(3);

        new Adder(bq).start();
        new Remover(bq).start();
    }
}