package runnable_interface;

public class test1 implements Runnable {
    public void run() {
        System.out.println(Thread.currentThread().getName());
    }

    public static void main(String[] args) {

        test1 t1 = new test1();
        Thread thread1 = new Thread(t1);
        thread1.start();
        thread1.setName("thread_one");

        // test1 t2 = new test1();
        Thread thread2 = new Thread(new test1());
        thread2.start();
        thread2.setName("thread_two");

        Thread thread3 = new Thread(new Runnable() {
            public void run() {
                System.out.println(Thread.currentThread().getName());
            }
        });
        thread3.setName("thread_three");
        thread3.start();

        Thread thread4 = new Thread(new Runnable() {
            public void run() {
                System.out.println(Thread.currentThread().getName());
            }
        });
        thread4.setName("thread_four");
        thread4.start();
    }
}
