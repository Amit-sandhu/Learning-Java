package assignment;

import java.util.ArrayList;

public class q2 {
    public static void main(String[] args) {
        ArrayList<Integer> al1 = new ArrayList<>();
        al1.add(10); 
        al1.add(50); 
        al1.add(20); 
        al1.add(50); 
        al1.add(30); 
        al1.add(40);
        int max = al1.get(0);
        int secmax = al1.get(0);
        for(int i = 0;i<al1.size();i++){
            if(al1.get(i)>max){
                secmax = max;
                max = al1.get(i);
            }
            else if(al1.get(i)<max && al1.get(i)>secmax){
                secmax = al1.get(i);
            }
        }
        System.out.println(secmax);
    }
}
