package assignment;
import java.util.*;

public class q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // HashSet<Integer> n = new HashSet<>();
        // int m = sc.nextInt();
        // boolean flag = false;
        // for(int i = 0;i<m;i++){
        //     int x = sc.nextInt();
        //     if(n.contains(x)){
        //         flag = true;
        //     }
        //     n.add(x);
        // }
        // System.out.println("hashset size : "+n.size());
        // System.out.println("hashset : "+n.toString());
        // if(flag){
        //     System.out.println("Contain Duplicates");
        // }
        // else{
        //     System.out.println("Doesn't Contain Duplicates");
        // }

        // // common elements
        // HashSet<Integer> h = new HashSet<>();
        // ArrayList<Integer> arr =  new ArrayList<>();
        // for(int i = 0;i<m;i++){
        //     int x2 = sc.nextInt();
        //     h.add(x2);
        //     if(n.contains(x2)){
        //         arr.add(x2);
        //     }
        // }
        // Collections.sort(arr);
        // for(int i:arr){
        //     System.out.println(i);
        // }
        
        // HashSet<String> h2 = new HashSet<>();
        // String[] s = (sc.nextLine()).split(" ");
        // for(String i:s){
        //     h2.add(i);
        // }
        // System.out.println(String.join(" ",h2));

        // TreeSet<Integer> t1 = new TreeSet<>();
        // int x3 = sc.nextInt();
        // for(int i = 0;i<x3;i++){
        //     t1.add(sc.nextInt());
        // }
        // System.out.println(t1);
        
        // q9
        
        TreeSet<Integer> t2 = new TreeSet<>();
        int x3 = sc.nextInt();
        t2.add(sc.nextInt());

        for(int i = 1;i<x3;i++){
            int x4 = sc.nextInt();
            if(x4 == t2.last()+1){
                t2.add(sc.nextInt());
            }
            else{
                System.out.println(x4-1);
                break;
            }
        }
        
        
        sc.close();
    }
}
