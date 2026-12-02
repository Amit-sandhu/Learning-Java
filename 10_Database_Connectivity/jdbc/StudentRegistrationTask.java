import java.sql.Connection;
import java.sql.SQLException;
import java.util.concurrent.Semaphore;

public class StudentRegistrationTask implements Runnable {
    private Student student;
    private StudentCounter counter;
    private Semaphore sem;

    public StudentRegistrationTask(Student student, StudentCounter counter, Semaphore sem) {
        this.student = student;
        this.counter = counter;
        this.sem = sem;
    }

    public void run() {
        boolean locked = false;

        try {
            sem.acquire();
            locked = true;

            try (Connection con = DBConnection.getConnection()) {
                StudentDAO.addStudent(con, student);
                counter.addOne();
                System.out.println(Thread.currentThread().getName()+ ": " + student.getName() + " registered successfully.");
            }

        } 
	
	catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Registration interrupted.");

        }
	 
	catch (SQLException e) {
            System.out.println("Registration failed for " + student.getName() + ": " + e.getMessage());
        } 
	
	finally {
            if (locked == true) {
                sem.release();
            }
        }
    }
}
