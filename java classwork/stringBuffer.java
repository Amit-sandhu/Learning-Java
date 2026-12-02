
public class stringBuffer {
    public static void main(String[] args) {
        long st = System.nanoTime();
        long x = 0;
        StringBuilder s = new StringBuilder("1");
        for (int j = 0; j < 1000000000; j++) {
            x+=j;
        }
        long et = System.nanoTime();
        System.out.printf("Execution Time: %.3f ms%n", (et - st) / 1_000_000.0);

    }
}
