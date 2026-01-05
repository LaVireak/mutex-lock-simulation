public class NoLockBank {
    private static int balance = 0;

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
        deposit();
        System.out.println("Value for Thread after deposit " + Thread.currentThread().getName() + " " + getValue());
        withdraw();
        System.out.println("Value for Thread after withdraw " + Thread.currentThread().getName() + " " + getValue());
    }
}