public class StudentCounter {
    private int count;

    public StudentCounter() {
        count = 0;
    }

    public synchronized void addOne() {
        count = count + 1;
    }

    public synchronized int getCount() {
        return count;
    }
}
