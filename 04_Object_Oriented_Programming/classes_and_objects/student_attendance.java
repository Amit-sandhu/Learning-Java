import java.util.Scanner;
// import java.util.Arrays;
import java.util.Random;

abstract class person {
    String name;
    int age;

    person() {
    } // default constructor

    person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract void display_att();
}

class Student extends person {
    final int sid;
    String password;
    int[] att = new int[7];

    Student(String name, int age, int sid, String password) {
        super(name, age);
        this.sid = sid;
        this.password = password;
    }

    @Override
    void display_att() {
        System.out.println("\nThe 7 day attendance for " + this.name + " SID : " + this.sid + " is :");
        for (int i = 0; i < att.length; i++) {
            if (i == 1)
                System.out.print("P" + " ");
            else
                System.out.print("A" + " ");
        }
    }
}

class Teacher extends person {

    int tid;
    String password;

    Teacher(String name, int age, int tid, String password) {
        super(name, age);
        this.tid = tid;
        this.password = password;
    }

    @Override
    void display_att() {
        /*
         * this function will display the attendance of a student with a
         * particular sid that the teacher will input beforehand
         */
    }

    void change_att() {
        /*
         * this function will allow the teacher to change attendance
         * of a student with a particulat sid (teacher input).
         * 
         * calling this function will first display the attendance of the student
         * then take another input by the teacher to ask which day attendance to change
         * then simply toggle the attendance.
         */

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter SID to change attendance : ");
        int sid = sc.nextInt();

        sc.close();
    }
}

public class student_attendance {
    final static public void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rn = new Random();

        // arrays
        Teacher[] tch = new Teacher[10];
        Student[] stu = new Student[100];

        // current logged in user information

        int login_id; // overwriten by tid or sid after user logs in
        boolean isTeacher; // to check if they can see all students attendance and have the authority
        int teacher_count = 0;

        while (true) {

            System.out.println("=========================================\n");
            System.out.println("NUMBER    -                   OPERATION\n");
            System.out.println("1         -           register as a teacher");
            System.out.println("2         -           sign in as a teacher");
            System.out.println("3         -           mark attendance");
            System.out.println("4         -           change attendance");
            System.out.println("5         -           display attendance as a teacher");
            System.out.println("6         -           register as a student");
            System.out.println("7         -           sign in as a student");
            System.out.println("8         -           display attendance as a student\n");
            System.out.println("9         -           exit\n");
            System.out.println("=========================================\n");

            System.out.print("Enter the operation you want to perform : ");
            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) {

                System.out.print("\nEnter your name: ");
                String name = sc.nextLine();
                System.out.print("Enter your age: ");
                System.out.print("\nSet your Password: ");
                String password = sc.nextLine();
                int age = sc.nextInt();
                int tid = rn.nextInt(1000, 9999);

                tch[teacher_count] = new Teacher(name, age, tid, password);
                System.out.println("\nYour registeration was complete! Your Teacher ID (TID) is : " + tid);

                System.out.println("\nYour information : ");
                System.out.println("Name: " + tch[teacher_count].name);
                System.out.println("Age: " + tch[teacher_count].age);
                System.out.println("TID: " + tch[teacher_count].tid);

                teacher_count++;
            }
            if (x == 2) {

                System.out.print("Enter your TID: ");
                int TID = sc.nextInt();
                login_id = TID;
            }
            if (x == 3) {
            }
            if (x == 4) {

            }
            if (x == 5) {
            }
            if (x == 6) {
            }
            if (x == 7) {
            }
            if (x == 8) {
            }
            if (x == 9) {
                break;
            }
            sc.close();
        }
    }
}