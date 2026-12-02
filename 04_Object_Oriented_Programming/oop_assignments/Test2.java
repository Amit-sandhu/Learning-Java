import java.util.*;

class MyThread1 extends Thread {
    public void run() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Tell how many operations u want to do");
        int num = sc.nextInt();
        for (int i = 0;i<num;i++) {
            System.out.println("Enter which operation ");
            int n = sc.nextInt();
            System.out.println("Enter 2 numbers");
            int x = sc.nextInt();
            int y = sc.nextInt();
            if (n == 1) {
                System.out.println(this.getName() + " " + (x+y));
            }
            else if (n == 2) {
                System.out.println(this.getName() + " " + (x-y));
            }
            else if (n == 3) {
                System.out.println(this.getName() + " " + (x*y));
            }
            else {
                System.out.println(this.getName() + " " + (x/y));
            }
        }
    }
}

class MyThread2 extends Thread {
    public void run() {
        int sum = 0;
        for (int i = 0;i<=100;i++) {
            sum += i;
            System.out.println(this.getName() + " " + sum);
        }
    }
}

class Test {
    public static void main(String[] args) {
        MyThread1 mt1 = new MyThread1();
        mt1.start();
        MyThread2 mt2 = new MyThread2();
        mt2.start();
    }
}
