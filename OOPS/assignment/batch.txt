import java.util.Arrays;

class batch {

    int[][] students;
    static int curr_idx = 0;

    batch(int size) {
        students = new int[size][];
    }

    void add_student(int[] arr) {

        if (curr_idx >= students.length) {
            System.out.println("Batch is full!");
            return;
        }

        students[curr_idx] = arr;
        curr_idx++;
    }

    void find_topper() {

        int topper = 0;
        int topper_marks = 0;

        for (int i = 0; i < curr_idx; i++) {

            int total_marks = 0;

            for (int j = 1; j < students[i].length; j++) {
                total_marks += students[i][j];
            }

            if (total_marks > topper_marks) {
                topper_marks = total_marks;
                topper = students[i][0];
            }
        }

        System.out.printf(
            "Topper Student : %d || scored %d%n",
            topper,
            topper_marks
        );
    }

    void displayMarks(int roll_no) {

        for (int i = 0; i < curr_idx; i++) {

            if (students[i][0] == roll_no) {

                System.out.print("Marks of " + roll_no + " : ");

                for (int j = 1; j < students[i].length; j++) {
                    System.out.print(students[i][j] + " ");
                }

                System.out.println();
                return;
            }
        }

        System.out.println("Student not found.");
    }

    void calculateTotal(int roll_no) {

        int totalMarks = 0;

        for (int i = 0; i < curr_idx; i++) {

            if (students[i][0] == roll_no) {

                for (int j = 1; j < students[i].length; j++) {
                    totalMarks += students[i][j];
                }

                System.out.println(
                    "Total marks of " + roll_no + " : " + totalMarks
                );

                return;
            }
        }

        System.out.println("Student not found.");
    }

    void sortMarks(int roll_no) {

        for (int i = 0; i < curr_idx; i++) {

            if (students[i][0] == roll_no) {

                Arrays.sort(students[i], 1, students[i].length);

                System.out.print("Sorted marks of " + roll_no + " : ");

                for (int j = 1; j < students[i].length; j++) {
                    System.out.print(students[i][j] + " ");
                }

                System.out.println();
                return;
            }
        }

        System.out.println("Student not found.");
    }
}


class student extends batch{
    
    int roll_no;
    int[] marks;

    student(int roll_no,int[] marks){

        super(0);

        this.roll_no = roll_no;
        this.marks = marks;

    }
}


public class Main {

    public static void main(String[] args) {

        batch b = new batch(3);

        student s1 = new student(101, new int[]{85, 90, 78});
        student s2 = new student(102, new int[]{92, 88, 95});
        student s3 = new student(103, new int[]{75, 82, 89});

        b.add_student(new int[]{s1.roll_no, s1.marks[0], s1.marks[1], s1.marks[2]});
        b.add_student(new int[]{s2.roll_no, s2.marks[0], s2.marks[1], s2.marks[2]});
        b.add_student(new int[]{s3.roll_no, s3.marks[0], s3.marks[1], s3.marks[2]});

        System.out.println("Display Marks");
        b.displayMarks(102);

        System.out.println("\nCalculate Total");
        b.calculateTotal(102);

        System.out.println("\nSort Marks");
        b.sortMarks(102);

        System.out.println("\nFind Topper");
        b.find_topper();
    }
}
