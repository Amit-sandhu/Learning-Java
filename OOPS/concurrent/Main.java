package concurrent;

import java.util.concurrent.locks.ReentrantLock;

class Product {

    String name;
    int stock;
    ReentrantLock lock = new ReentrantLock();

    Product(String name, int stock) {
        this.name = name;
        this.stock = stock;
    }

    void purchase(String customer) {
        lock.lock();
        try {
            if (stock > 0) {
                stock--;
                System.out.println(customer + " bought 1 " + name + " | Remaining " + name + ": " + stock);
            } else {
                System.out.println(customer);
            }
        } finally {
            lock.unlock();
        }
    }
}

public class Main {
    public static void main(String[] args) throws InterruptedException {

        Product laptop = new Product("Laptop", 5);
        Product mobile = new Product("Mobile", 5);

        Thread laptopThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                laptop.purchase("LaptopCustomer-" + i);
            }
        });

        Thread mobileThread = new Thread(() -> {
            for (int i = 1; i <= 3; i++) {
                mobile.purchase("MobileCustomer-" + i);
            }
        });

        Thread bothThread = new Thread(() -> {
            laptop.lock.lock();
            try {
                mobile.lock.lock();
                try {
                    if (laptop.stock > 0 && mobile.stock > 0) {
                        laptop.stock--;
                        mobile.stock--;
                        System.out.println("ComboCustomer bought 1 Laptop + 1 Mobile | Remaining Laptop: "
                                + laptop.stock + ", Mobile: " + mobile.stock);
                    } else {
                        System.out.println("Customer could not buy both");
                    }
                } finally {
                    mobile.lock.unlock();
                }
            } finally {
                laptop.lock.unlock();
            }
        });

        laptopThread.start();
        mobileThread.start();
        bothThread.start();

        laptopThread.join();
        mobileThread.join();
        bothThread.join();

        System.out.println("\nFinal Stock -> Laptop: " + laptop.stock + ", Mobile: " + mobile.stock);
    }
}