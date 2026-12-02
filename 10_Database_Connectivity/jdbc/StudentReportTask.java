import java.sql.Connection;
import java.sql.SQLException;

public class StudentReportTask implements Runnable {
    private int task;

    public StudentReportTask(int task) {
        this.task = task;
    }

    public void run() {
        
	try (Connection con = DBConnection.getConnection()) {

            if (task == 1) {
                System.out.println("Students scoring above 75:");
                StudentDAO.showAboveReport(con, 75);
            } else if (task == 2) {
                System.out.println("Students scoring below 40:");
                StudentDAO.showBelowMarks(con, 40);
            } else if (task == 3) {
                StudentDAO.showAverageMarks(con);
            }

        } 
	
	catch (SQLException e) {
            System.out.println("Report error: " + e.getMessage());
        }
    }
}
