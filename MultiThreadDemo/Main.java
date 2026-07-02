/**
 * Main
 */
public class Main {

    public static void main(String[] args) {

        BankAccount account = new BankAccount();

        Customer c1 = new Customer(account, "Alice", 700);
        Customer c2 = new Customer(account, "Bob", 500);
        Customer c3 = new Customer(account, "Charlie", 300);

        c1.start();
        c2.start();
        c3.start();

        try {
            c1.join();
            c2.join();
            c3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("All transactions completed.");
    }
}