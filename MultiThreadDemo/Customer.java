public class Customer extends Thread {

    private BankAccount account;
    private int amount;

    public Customer(BankAccount account, String name, int amount) {
        super(name);
        this.account = account;
        this.amount = amount;
    }

    @Override
    public void run() {
        account.withdraw(getName(), amount);
    }
}