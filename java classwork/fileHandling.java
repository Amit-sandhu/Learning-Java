import java.io.IOException;
import java.io.File;


class FileTest{

    static void getFiles(File f){
        
    }

    public static void main(String[] args) throws IOException{
        File f=new File("a");
        getFiles(f);
        
        if(!f.exists()){
            f.createNewFile();
        }

        

        System.out.println(f.isDirectory());
        System.out.println(f.isFile());
        System.out.println(f.canExecute());
        System.out.println(f.canRead());
        System.out.println(f.canWrite());
        System.out.println(f.getName());
        System.out.println(f.getAbsolutePath());
        System.out.println(f.getParent());
        System.out.println(f.setReadOnly());
    }

}