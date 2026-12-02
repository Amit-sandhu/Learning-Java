import java.util.Random;

public interface student {

    String collegename = "chitkara";     // no need to write static and final as the variables are by default static and final
    
    static void getinfo(){
        System.out.println(student.collegename);
        System.out.println(generateOTP());
    
    }
    default void printCollegeName(){
        System.out.println("college");
    }
    
    static private int generateOTP(){
        Random rn = new Random();
        int otp = rn.nextInt(1000,9999);
        return otp;
    }
}
class bTechStudent implements student{

    @Override
    public void printCollegeName(){
        System.out.println(student.collegename);
    }
}
