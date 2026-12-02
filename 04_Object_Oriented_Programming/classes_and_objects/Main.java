public class Main {
    public static void main(String[] args) {

        User u1 = new User(
            "Roy",
            "roy123@gmail.com",
            "roy@123",
            "Manager",
            true
        );

        u1.getProfile();

        u1.changePassword("wrong", "newPassword");
        u1.changePassword("roy@123", "newPassword");
    }
}
