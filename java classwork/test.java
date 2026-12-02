public class test {
    public static void main(String[] args) {
        OTP otp = new OTP() {
            public int getOTP(){
                return 123456;
            }
        };
        OTP otp1 = new OTP() {
            public int getOTP(){
                return 1234;
            }
        };
        System.out.println(otp.getOTP());
        System.out.println(otp1.getOTP());
    }
}
