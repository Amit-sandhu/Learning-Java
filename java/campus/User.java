import java.util.Random;

public class User {

    private String name;
    private String email;
    private String password;
    private String userRole;
    private boolean isActive;

    Random rn = new Random();
    private int userId;

    public User(String name, String email, String password, String userRole, boolean isActive) {

        this.name = name;
        this.email = email;
        this.password = password;
        this.userRole = userRole;
        this.isActive = isActive;

        this.userId = rn.nextInt(100000, 1000000);
    }

    public void getProfile() {
        System.out.println("_____________________________");
        System.out.println("| Name       : " + this.name);
        System.out.println("| UserId     : " + this.userId);
        System.out.println("| Email      : " + this.email);
        System.out.println("| User Role  : " + this.userRole);
        System.out.println("| Active     : " + this.isActive);
        System.out.println("______________________________");
    }

    public void updateProfile() {}

    public void changePassword(String oldPassword, String newPassword) {

        if (this.password.equals(oldPassword)) {
            this.password = newPassword;
            System.out.println("Your password was updated!");
        } else {
            System.out.println("Incorrect old password!");
        }
    }
}