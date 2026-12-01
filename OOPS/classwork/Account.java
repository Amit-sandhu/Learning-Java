public class Account {
    
    int amount;
    
    Account(int amount){
        this.amount = amount;
    }

    synchronized void debit(int dbamount) throws InterruptedException{
        System.out.println(Thread.currentThread().getName()+" -- "+amount);
        this.amount = this.amount - dbamount;
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName()+" -- "+amount);
    }   
}
