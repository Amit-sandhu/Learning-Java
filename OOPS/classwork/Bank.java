class MyAccountThread extends Thread{
    
    Account acc;
    MyAccountThread(Account acc){
        this.acc = acc;
    }

    public void run(){
        try{
            acc.debit(10);
        }
        catch(InterruptedException e){
            e.printStackTrace();
        }
    }
}

public class Bank {
    
    public static void main(String[] args) {
        
        Account acc = new Account(500);
        Account acc2 = new Account(500);

        MyAccountThread mobile = new MyAccountThread(acc);
        MyAccountThread laptop = new MyAccountThread(acc2);

        laptop.start();
        mobile.start();

    }
}

