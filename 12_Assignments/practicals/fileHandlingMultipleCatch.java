
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

public class fileHandlingMultipleCatch {
    public static void main(String[] args) {
        FileReader fr = null;
        try{
            File f = new File("sample.txt");
            fr = new FileReader(f);
            System.out.println("File opened successfully");
        }
        catch(FileNotFoundException e){
            System.out.println("File not found");
        }
        finally{
            try {
                if (fr != null) {
                    fr.close();
                }
            } catch (Exception e) {
                System.out.println("Error closing file");
            }
        }
    }
}
