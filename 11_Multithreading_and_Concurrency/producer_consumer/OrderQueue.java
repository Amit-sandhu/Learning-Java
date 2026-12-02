import java.util.*;

public class OrderQueue {
    
    Queue<Order> oq = new LinkedList<>();
    int limit = 3;

    synchronized void produceOrder(Order o) throws InterruptedException{
        
        while(oq.size() == limit){
            System.out.println(Thread.currentThread().getName()+" Order queue is full");
            wait();
        }
        
        Thread.sleep(1000);
        oq.add(o);
        // notifyAll();
        
        System.out.println(Thread.currentThread().getName()+" == Order is added");
        notifyAll();
    }
    
    synchronized void consumerOrder() throws InterruptedException{
        
        while(oq.size() == 0){
            System.out.println(Thread.currentThread().getName()+" == Order queue is empty");
            wait();
        }
        
        Thread.sleep(1000);
        Order o = oq.poll();

        System.out.println(o.id+" , "+o.customerName);
        System.out.println(Thread.currentThread().getName()+" == Order is consumed");
        notifyAll();
    }

}
