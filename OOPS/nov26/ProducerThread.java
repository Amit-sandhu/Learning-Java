public class ProducerThread extends Thread{
    
    OrderQueue oq;
    Order o;

    ProducerThread(OrderQueue oq,Order o){
        this.oq = oq;
        this.o = o;
    }

    public void run(){
        try {
            oq.produceOrder(o);
        } catch (InterruptedException e){
            e.printStackTrace();
        }
    }
}
