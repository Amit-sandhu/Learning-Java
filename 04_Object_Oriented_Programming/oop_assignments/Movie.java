class Seats {
    int count;
    Seats (int count) {
        this.count = count;
    }

    synchronized public void setCount(Seats s) {
        try {
            Thread.sleep(1000);
        }
        catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (s.count == 0) {
            System.out.println("Seats are full");
            return;
        }
        s.count = count - 1;
    }
}

class MyMovieThread extends Thread {
    Seats s;
    MyMovieThread(Seats s) {
        this.s = s;
    }
    public void run() {
        kkfor (int i = 0;i<10;i++) {
            s.setCount(s);
            System.out.println(Thread.currentThread().getName() + "     " + s.count);
        }
    }
}

public class Movie {
    public static void main(String[] args) {
        Seats s = new Seats(5);
        MyMovieThread mt1 = new MyMovieThread(s);
        MyMovieThread mt2 = new MyMovieThread(s);
        MyMovieThread mt3 = new MyMovieThread(s);
        MyMovieThread mt4 = new MyMovieThread(s);

        mt1.start();
        mt2.start();
        mt3.start();
        mt4.start();
    }
}