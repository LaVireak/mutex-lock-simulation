import java.util.concurrent.locks.ReentrantLock;

public class WithLockBank {
    private static int balance = 0;
    private final ReentrantLock lock = new ReentrantLock();

    public void deposit() {
        try { Thread.sleep(50); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        balance += 100;
    }

    public void withdraw() {
        balance -= 100;
    }

    public int getValue() {
        return balance;
    }

    public void run() {
        lock.lock();
        try {
            deposit();
            System.out.println("Value for Thread after deposit " + Thread.currentThread().getName() + " " + getValue());
            withdraw();
            System.out.println("Value for Thread after withdraw " + Thread.currentThread().getName() + " " + getValue());
        } finally {
            lock.unlock();
        }
    }
}