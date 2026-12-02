import java.util.*;

class Student {
    String name;
    int rollNo;
    int[] marks;

    Student(String name, int rollNo, int[] marks) {
        this.name = name;
        this.rollNo = rollNo;
        this.marks = marks;
    }

    int getMaxMarks() {
        int max = marks[0];

        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > max)
                max = marks[i];
        }

        return max;
    }

    double getPercentage() {
        int sum = 0;

        for (int i = 0; i < marks.length; i++)
            sum += marks[i];

        return sum / 6.0;
    }

    void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Maximum Marks: " + getMaxMarks());
        System.out.println("Percentage: " + getPercentage());
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String name = sc.nextLine();
        int rollNo = sc.nextInt();

        int[] marks = new int[6];

        for (int i = 0; i < 6; i++)
            marks[i] = sc.nextInt();

        Student s = new Student(name, rollNo, marks);

        s.display();
    }
}