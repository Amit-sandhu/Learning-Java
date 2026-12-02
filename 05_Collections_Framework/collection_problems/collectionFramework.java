import java.util.ArrayList;
public class collectionFramework {
    public static void main(String[] args) {
        ArrayList<Integer> list = new ArrayList<>();
        list.add(10); 
        list.add(20); 
        list.add(30);
        System.out.println(list.containsAll(list));
        
        Integer i = 90;
        list.add(i);
        list.add(1,i);
        list.remove(3);
        list.get(0);
        list.set(0,4);
        System.out.println(list);
        // int a = i;
    }
}

// autoboxing : Autoboxing in Java is the automatic conversion 
// that the Java compiler makes between primitive types and 
// their corresponding object wrapper classes

//unboxing is the opposite

// as arraylist take refrence to object thus we need to do autoboxing
// suppose we want to add all elements of th arraylist then 
// then we need to unboxing as we can't add objects 

