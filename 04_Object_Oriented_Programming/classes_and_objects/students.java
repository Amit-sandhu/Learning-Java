import java.io.*;

public class students implements Serializable{
    String name;
    int rollno;
    students(String name,int rollno){
        this.name = name;
        this.rollno = rollno;
    }
}

class test{
    public static void main(String[] args) throws IOException{
        File f = new File("test.txt");
        FileInputStream fis = new FileInputStream(f);
        ObjectInputStream ois = new ObjectInputStream(fis);

    }
}
