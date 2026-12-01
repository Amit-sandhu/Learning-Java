class Report {
    private boolean ready = false;

    // Task B checks whether report is ready
    public synchronized boolean isReady() {
        return ready;
    }

    // Task A makes the report ready
    public synchronized void prepareReport() {
        System.out.println("Task A: Preparing the report...");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task A was interrupted.");
            return;
        }

        ready = true;
        System.out.println("Task A: Report is ready.");

        // Wake up Task B
        notify();
    }

    // Task B waits until the report is ready
    public synchronized void processReport() {
        try {
            // Always use while for condition checking
            while (!ready) {
                System.out.println("Task B: Report is not ready. Waiting...");
                wait();
            }

            System.out.println("Task B: Report is ready. Processing...");

            Thread.sleep(1500);

            System.out.println("Task B: Report processing completed.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Task B was interrupted.");
        }
    }
}


// Task A
class TaskA extends Thread {
    private Report report;

    public TaskA(Report report) {
        this.report = report;
    }

    @Override
    public void run() {
        report.prepareReport();
    }
}


// Task B
class TaskB extends Thread {
    private Report report;

    public TaskB(Report report) {
        this.report = report;
    }

    @Override
    public void run() {
        report.processReport();
    }
}


// Main Thread
public class TaskCoordinationSystem {

    public static void main(String[] args) {

        Report report = new Report();

        TaskA taskA = new TaskA(report);
        TaskB taskB = new TaskB(report);

        System.out.println("Main: Starting Task A and Task B.");

        taskA.start();
        taskB.start();

        try {
            taskB.join();

            System.out.println("Main: Task B has completed.");
            System.out.println("Main: Report coordination completed successfully.");

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Main thread was interrupted.");
        }
    }
}