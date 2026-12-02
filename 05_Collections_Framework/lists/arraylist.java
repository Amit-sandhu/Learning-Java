import java.util.*;

class arraylist{
    public static void main(String[] args) {
        ArrayList<Integer> l1 = new ArrayList<>();
        l1.add(10);
        l1.add(20);
        l1.add(30);
        l1.add(40);
        int sum = 0;
        for(int i = 0;i<l1.size();i++){
            sum+=l1.get(i);
        }
        System.out.println(sum);

        Iterator itr  = l1.iterator();
        for(int i:l1){
            System.out.println(itr.next());
        }

        ListIterator litr = l1.listIterator();
        System.out.println(litr.next());
        System.out.println(litr.hasNext());
        System.out.println(litr.hasPrevious());
        System.out.println(litr.previous());

        while(litr.hasNext()){
            System.out.println(litr.next());
        }

        while(litr.hasPrevious()){
            System.out.println(litr.previous());
        }

        LinkedList<Integer> ll1 = new LinkedList<>();
        ll1.add(10);
        ll1.add(20);
        ll1.add(30);
        ll1.add(40);
        ListIterator llitr = ll1.listIterator();
        
        HashSet<Integer> hs1 = new HashSet<>();
    }
}

/* iterator starts with -1 */