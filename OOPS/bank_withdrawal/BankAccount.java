package bank_withdrawal;

public class BankAccount implements Runnable {

    int balance = 1000;

    public void run() {
    }

    synchronized public void withdrawal(int amount) {

        if (balance >= amount) {

            balance -= amount;

            System.out.println("================================================");
            System.out.println(Thread.currentThread().getName()
                    + " did a withdrawal of INR " + amount);

            System.out.println("Current remaining Balance: " + balance);
            System.out.println("================================================");

        } else {
            System.out.println(Thread.currentThread().getName()
                    + " : Insufficient balance!");

        }
    }
}

class Consumers extends Thread {

    BankAccount account;

    Consumers(BankAccount account) {
        this.account = account;
    }

    public void run() {
        account.withdrawal(700);
    }

    public static void main(String[] args) throws InterruptedException {

        BankAccount account = new BankAccount();

        Consumers c1 = new Consumers(account);
        Consumers c2 = new Consumers(account);

        c1.start();
        c2.start();
    }
}