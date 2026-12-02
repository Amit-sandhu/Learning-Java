public class exeptionHandling{
    
    public static void main(String[] args) {
        String s1 = "file 1";
        try{
            int x = 0;
            if(s1.equals("file2")){
                int num = 10/0;
                System.out.println(num);
            }
            else{
                System.err.println("reading the file");
            }
        }
        finally{
            System.out.println("asjdh");
        }
        // catch(Exception e){
        //     System.out.println("reading file 1");
        // }
    }
}
