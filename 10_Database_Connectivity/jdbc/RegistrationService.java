import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RegistrationService {
    public void start() {
        BlockingQueue<Student> queue = new ArrayBlockingQueue<Student>(5);

        ExecutorService pool = Executors.newFixedThreadPool(3);

        pool.execute(new RegistrationConsumer(queue, "Consumer-1"));
        pool.execute(new RegistrationConsumer(queue, "Consumer-2"));
        pool.execute(new RegistrationProducer(queue));

        pool.shutdown();

        while (pool.isTerminated() == false) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("All registration requests processed!");
    }
}
