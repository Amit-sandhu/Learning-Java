import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println();
            System.out.println("SMART STUDENT MANAGEMENT SYSTEM");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student Marks");
            System.out.println("5. Delete Student");
            System.out.println("6. Search Students by Course");
            System.out.println("7. Display Students Scoring Above 75");
            System.out.println("8. Run Five Registration Tasks");
            System.out.println("9. Run Three Reports Together");
            System.out.println("10. Run Producer Consumer System");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Enter name: ");
                String name = sc.nextLine();
                System.out.print("Enter email: ");
                String email = sc.nextLine();
                System.out.print("Enter course: ");
                String course = sc.nextLine();
                System.out.print("Enter marks: ");
                double marks = sc.nextDouble();
                sc.nextLine();
                System.out.print("Enter city: ");
                String city = sc.nextLine();

                Student s = new Student(name, email, course, marks, city);
                dao.addStudent(s);

            } else if (choice == 2) {
                dao.showAllStudents();

            } else if (choice == 3) {
                System.out.print("Enter student ID: ");
                int id = sc.nextInt();
                dao.searchById(id);

            } else if (choice == 4) {
                System.out.print("Enter student ID: ");
                int id = sc.nextInt();
                System.out.print("Enter new marks: ");
                double marks = sc.nextDouble();
                dao.updateMarks(id, marks);

            } else if (choice == 5) {
                System.out.print("Enter student ID: ");
                int id = sc.nextInt();
                dao.deleteStudent(id);

            } else if (choice == 6) {
                System.out.print("Enter course: ");
                String course = sc.nextLine();
                dao.searchByCourse(course);

            } else if (choice == 7) {
                dao.showAboveMarks(75);

            } else if (choice == 8) {
                runRegistrationTasks();

            } else if (choice == 9) {
                runReports();

            } else if (choice == 10) {
                RegistrationService service = new RegistrationService();
                service.start();

            } else if (choice == 0) {
                System.out.println("Goodbye.");
                break;

            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }

    private static void runRegistrationTasks() {
        StudentCounter counter = new StudentCounter();
        Semaphore sem = new Semaphore(3);
        ExecutorService pool = Executors.newFixedThreadPool(5);

        Student[] list = new Student[5];
        list[0] = new Student("Ravi", "ravi2@example.com", "CSE", 80, "Delhi");
        list[1] = new Student("Neha", "neha2@example.com", "IT", 85, "Mohali");
        list[2] = new Student("Arjun", "arjun2@example.com", "ECE", 70, "Patiala");
        list[3] = new Student("Meera", "meera2@example.com", "CSE", 90, "Ambala");
        list[4] = new Student("Dev", "dev2@example.com", "IT", 65, "Rajpura");

        for (int i = 0; i < list.length; i++) {
            pool.execute(new StudentRegistrationTask(list[i], counter, sem));
        }

        pool.shutdown();

        while (pool.isTerminated() == false) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }

        System.out.println("Total successful registrations: " + counter.getCount());
    }

    private static void runReports() {
        ExecutorService pool = Executors.newFixedThreadPool(3);

        pool.execute(new StudentReportTask(1));
        pool.execute(new StudentReportTask(2));
        pool.execute(new StudentReportTask(3));

        pool.shutdown();

        while (pool.isTerminated() == false) {
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}
