package assignment;

import java.util.ArrayList;

public class q1 {
    public static void main(String[] args) {
        ArrayList<Integer> al1 = new ArrayList<>();
        al1.add(10); 
        al1.add(20); 
        al1.add(10); 
        al1.add(30); 
        al1.add(20); 
        al1.add(40);
        for(int i = 0;i<al1.size();i++){
            for(int  j = i+1;j<al1.size();j++){
                if(al1.get(i) == al1.get(j)){
                    al1.remove(j);
                }
            }
        }
        System.out.println(al1);
    }
}
