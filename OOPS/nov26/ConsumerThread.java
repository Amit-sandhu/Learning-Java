
public class ConsumerThread extends Thread{
    OrderQueue oq;

    ConsumerThread(OrderQueue o){
        oq = o;
    }

    public void run(){
        try {
            oq.consumerOrder();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
