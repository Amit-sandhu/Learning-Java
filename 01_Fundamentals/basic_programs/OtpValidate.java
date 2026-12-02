import java.util.Random;
import java.util.Scanner;

public class OtpValidate{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Random rn = new Random();
        int randomOTP = rn.nextInt(1000,9999);

        System.out.println("OTP : " + randomOTP);

        System.out.print("Enter OTP: ");
        int n = sc.nextInt();

        check ch = new check();
        ch.verifyOTP(randomOTP,n);

        sc.close();
    }

    interface verify {
        void verifyOTP(int x, int y);
    }
    
    public static class check implements verify{
        
        @Override
        public void verifyOTP(int x,int y){
            if (x == y){
                System.out.println("OTP verified!");
            }
        else{
            System.out.println("OTP does not match!");
        }
    }
}
}