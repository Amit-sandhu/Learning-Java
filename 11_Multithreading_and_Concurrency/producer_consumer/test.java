public class test {
    
    public static void main(String[] args) {
        
        OrderQueue oq = new OrderQueue();

        for(int i = 0;i<15;i++){
            ProducerThread p = new ProducerThread(oq,new Order(i,"Customer","Burger",1));
            p.start();
        }
        
        for(int i = 0;i<5;i++){
            ConsumerThread c = new ConsumerThread(oq);
            c.start();
        }
    }
}
