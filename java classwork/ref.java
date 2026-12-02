import java.util.Random;
import java.util.Scanner;

abstract class Person {
    String name;
    int age;

    Person() {
    }

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    abstract void display_att();
}

class Student extends Person {
    int sid;
    String password;
    int[] att = new int[7];

    Student(String name, int age, int sid, String password) {
        super(name, age);
        this.sid = sid;
        this.password = password;
    }

    @Override
    void display_att() {
        System.out.println("\nAttendance of " + name);
        for (int i = 0; i < att.length; i++) {
            System.out.println("Day " + (i + 1) + " : " + (att[i] == 1 ? "Present" : "Absent"));
        }
    }
}

class Teacher extends Person {
    int tid;
    String password;

    Teacher(String name, int age, int tid, String password) {
        super(name, age);
        this.tid = tid;
        this.password = password;
    }

    @Override
    void display_att() {
        System.out.println("Teachers do not have attendance.");
    }
}

public class ref {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rn = new Random();

        Teacher[] teachers = new Teacher[10];
        Student[] students = new Student[100];

        int teacherCount = 0;
        int studentCount = 0;

        boolean loggedIn = false;
        boolean isTeacher = false;
        int loggedTeacher = -1;
        int loggedStudent = -1;
        System.out.println(loggedTeacher);
        while (true) {

            System.out.println("\n==============================");
            System.out.println("1. Register Teacher");
            System.out.println("2. Teacher Login");
            System.out.println("3. Mark Attendance");
            System.out.println("4. Change Attendance");
            System.out.println("5. Display Attendance (Teacher)");
            System.out.println("6. Register Student");
            System.out.println("7. Student Login");
            System.out.println("8. Display Attendance (Student)");
            System.out.println("9. Logout");
            System.out.println("10. Exit");
            System.out.print("Choice : ");

            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.print("Name : ");
                    String tName = sc.nextLine();

                    System.out.print("Age : ");
                    int tAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Password : ");
                    String tPass = sc.nextLine();

                    int tid = rn.nextInt(9000) + 1000;

                    teachers[teacherCount++] = new Teacher(tName, tAge, tid, tPass);

                    System.out.println("Registration Successful.");
                    System.out.println("Teacher ID : " + tid);
                    break;

                case 2:
                    System.out.print("Teacher ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Password : ");
                    String pass = sc.nextLine();

                    loggedIn = false;

                    for (int i = 0; i < teacherCount; i++) {
                        if (teachers[i].tid == id && teachers[i].password.equals(pass)) {
                            loggedIn = true;
                            isTeacher = true;
                            loggedTeacher = i;
                            loggedStudent = -1;
                            break;
                        }
                    }

                    System.out.println(loggedIn ? "Login Successful." : "Invalid Credentials.");
                    break;

                case 3:
                    if (!loggedIn || !isTeacher) {
                        System.out.println("Teacher login required.");
                        break;
                    }

                    System.out.print("Student ID : ");
                    int sid = sc.nextInt();

                    System.out.print("Day (1-7): ");
                    int day = sc.nextInt();

                    for (int i = 0; i < studentCount; i++) {
                        if (students[i].sid == sid) {
                            students[i].att[day - 1] = 1;
                            System.out.println("Attendance Marked.");
                        }
                    }
                    break;

                case 4:
                    if (!loggedIn || !isTeacher) {
                        System.out.println("Teacher login required.");
                        break;
                    }

                    System.out.print("Student ID : ");
                    sid = sc.nextInt();

                    System.out.print("Day (1-7): ");
                    day = sc.nextInt();

                    System.out.print("0 = Absent, 1 = Present : ");
                    int val = sc.nextInt();

                    for (int i = 0; i < studentCount; i++) {
                        if (students[i].sid == sid) {
                            students[i].att[day - 1] = val;
                            System.out.println("Attendance Updated.");
                        }
                    }
                    break;

                case 5:
                    if (!loggedIn || !isTeacher) {
                        System.out.println("Teacher login required.");
                        break;
                    }

                    for (int i = 0; i < studentCount; i++) {
                        students[i].display_att();
                    }
                    break;

                case 6:
                    System.out.print("Name : ");
                    String sName = sc.nextLine();

                    System.out.print("Age : ");
                    int sAge = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Password : ");
                    String sPass = sc.nextLine();

                    int studentId = rn.nextInt(90000) + 10000;

                    students[studentCount++] = new Student(sName, sAge, studentId, sPass);

                    System.out.println("Registration Successful.");
                    System.out.println("Student ID : " + studentId);
                    break;

                case 7:
                    System.out.print("Student ID : ");
                    id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Password : ");
                    pass = sc.nextLine();

                    loggedIn = false;

                    for (int i = 0; i < studentCount; i++) {
                        if (students[i].sid == id && students[i].password.equals(pass)) {
                            loggedIn = true;
                            isTeacher = false;
                            loggedStudent = i;
                            loggedTeacher = -1;
                            break;
                        }
                    }

                    System.out.println(loggedIn ? "Login Successful." : "Invalid Credentials.");
                    break;

                case 8:
                    if (!loggedIn || isTeacher) {
                        System.out.println("Student login required.");
                        break;
                    }

                    students[loggedStudent].display_att();
                    break;

                case 9:
                    loggedIn = false;
                    isTeacher = false;
                    loggedTeacher = -1;
                    loggedStudent = -1;
                    System.out.println("Logged Out.");
                    break;

                case 10:
                    System.out.println("Goodbye!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}
