import java.util.Scanner;

public class compress {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        
        for(int i = 0;i<n;i++){
            String s = sc.nextLine();
            StringBuilder x = new StringBuilder(" ");
            for(int j = 0;j<s.length();j++){
                if(x.toString().indexOf((s.charAt(j))) == -1){
                    x.append(s.charAt(j));
                    char ss = s.charAt(j);
                    int freq = 0;
                    for(int k = 0;k<s.length();k++){
                        if(s.charAt(k) == ss){
                            freq++;
                        }
                    }
                    x.append(freq);
                }
            }
            System.out.println(x);
        }
        sc.close();
    }    
}
