import java.io.FileWriter;
import java.io.IOException;

class student {
    String name;
    int age;

    student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name : " + name + " | Age : " + age);
    }
    String sdisplay() {
       return "Name : " + name + " | Age : " + age;
    }
}

class Mythread1 extends Thread {
    public void run() {
        student s = new student("roy", 18);
        s.display();
    }
}
class Mythread2 extends Mythread1 {
    public void run() {
        try {
            FileWriter fw = new FileWriter("student.txt", true);

            fw.write(s.sdisplay());

            fw.close();

            System.out.println("Text added to file successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

public class cw2 {
    public static void main(String[] args) {
        Mythread1 m1 = new Mythread1();
        Mythread2 m2 = new Mythread2();

        m1.start();
        m2.start();
    }
}

