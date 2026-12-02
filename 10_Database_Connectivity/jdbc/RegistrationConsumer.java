import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.BlockingQueue;

public class RegistrationConsumer implements Runnable {
    private BlockingQueue<Student> queue;
    private String name;

    public RegistrationConsumer(BlockingQueue<Student> queue, String name) {
        this.queue = queue;
        this.name = name;
    }

    public void run() {
        try (Connection con = DBConnection.getConnection()) {

            while (true) {
                Student s = queue.take();

                if (s.isPoison() == true) {
                    System.out.println(name + ": Stopping.");
                    break;
                }

                System.out.println(name + ": Processing " + s.getName());

                try {
                    StudentDAO.addStudent(con, s);
                    System.out.println(name + ": " + s.getName()
                        + " registered successfully.");
                } catch (SQLException e) {
                    System.out.println(name + ": Registration failed for "
                        + s.getName() + ": " + e.getMessage());
                }
            }

        } catch (SQLException e) {
            System.out.println(name + ": Database connection failed: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println(name + " interrupted.");
        }
    }
}
