package prod_cons;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.BlockingQueue;

public class Main {
    public static void main(String[] args) {
        
        ArrayBlockingQueue<Order> customers = new ArrayBlockingQueue<>(10);
        BlockingQueue<Order> pendingOrders = new ArrayBlockingQueue<>(10);

        Order o1 = new Order(0001,"Aditya","Masala Dosa",2);
        Order o2 = new Order(0002,"Harshit","Desi Ghee Da Choorma",2);

        o1.toString();
        o2.toString();

    }
}
