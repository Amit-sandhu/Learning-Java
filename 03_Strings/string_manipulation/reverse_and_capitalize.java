import java.util.Scanner;

public class reverse_and_capitalize {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        StringBuilder ans = new StringBuilder(s.toUpperCase());
        System.out.println(ans.reverse());

        sc.close();
    }
}
