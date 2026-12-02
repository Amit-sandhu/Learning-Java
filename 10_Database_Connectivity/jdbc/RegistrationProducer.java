import java.util.concurrent.BlockingQueue;

public class RegistrationProducer implements Runnable {
    private BlockingQueue<Student> queue;

    public RegistrationProducer(BlockingQueue<Student> queue) {
        this.queue = queue;
    }

    public void run() {
        Student s1 = new Student("Rahul", "rahul1@example.com", "CSE", 82, "Delhi");
        Student s2 = new Student("Priya", "priya1@example.com", "IT", 91, "Chandigarh");
        Student s3 = new Student("Aman", "aman1@example.com", "CSE", 68, "Patiala");
        Student s4 = new Student("Simran", "simran1@example.com", "ECE", 77, "Ambala");
        Student s5 = new Student("Karan", "karan1@example.com", "IT", 35, "Ludhiana");

        Student[] list = new Student[5];
        list[0] = s1;
        list[1] = s2;
        list[2] = s3;
        list[3] = s4;
        list[4] = s5;

        try {
            for (int i = 0; i < list.length; i++) {
                queue.put(list[i]);
                System.out.println("Producer: Created registration request for "
                    + list[i].getName());
            }

            queue.put(Student.makePoison());
            queue.put(Student.makePoison());

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Producer interrupted.");
        }
    }
}
