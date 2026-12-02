import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;
import  java.sql.*;

class test{
    public static void main(String[] args) {
	String url = "jdbc:mysql://localhost:3306/java";

	String username = "javauser";
	String password = "java123";

        try{
            Connection conn=DriverManager.getConnection(url,username,password);
            Statement statement=conn.createStatement();
            ResultSet rs=statement.executeQuery("select * from student");
            


            while (rs.next()) {
                System.out.println(rs.getString("name"));
                
            }
                        boolean rs2=statement.execute("Insert into student values('harsh',50)");


            System.out.println("hello the connection is build");
        }catch(SQLException e){
            e.printStackTrace();
        }


    }
}
