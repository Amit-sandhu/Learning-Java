package assignment;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class fileHandlingMultipleCatch {
    public static void main(String[] args) {
        try{
            File f = new File("sample.txt");
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        finally{
            f.close();
            
        }
    }
}
