public class BankAccount {

    private int balance = 1000;

    public synchronized void withdraw(String name, int amount) {

        System.out.println(name + " is trying to withdraw ₹" + amount);

        if (balance >= amount) {

            System.out.println(name + " is processing...");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            balance -= amount;

            System.out.println(name + " successfully withdrew ₹" + amount);
            System.out.println("Remaining Balance: ₹" + balance);
        } else {
            System.out.println("Insufficient balance for " + name);
        }

        System.out.println();
    }
}