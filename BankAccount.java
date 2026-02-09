import java.util.ArrayList;
import java.util.List;

public sealed abstract class BankAccount permits CheckingAccount {

    private final String firstName;
    private final String lastName;
    private final int accountID;

    protected double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected BankAccount(String firstName, String lastName, int accountID) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.accountID = accountID;
        this.balance = 0.0;
    }

    // Fluent API
    public BankAccount deposit(double amount) {
        validateAmount(amount);
        balance += amount;
        record("DEPOSIT", amount);
        return this;
    }

    public BankAccount withdraw(double amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new InsufficientFundsException("Insufficient funds for withdrawal.");
        }
        balance -= amount;
        record("WITHDRAWAL", amount);
        return this;
    }

    protected void record(String type, double amount) {
        history.add(new Transaction(
                java.time.LocalDateTime.now(),
                type,
                amount,
                balance
        ));
    }

    protected void validateAmount(double amount) {
        if (amount <= 0) {
            throw new InvalidAmountException("Amount must be positive.");
        }
    }

    // Getters
    public String firstName() { return firstName; }
    public String lastName() { return lastName; }
    public int accountID() { return accountID; }
    public double balance() { return balance; }
    public List<Transaction> history() { return List.copyOf(history); }

    public void printSummary() {
        System.out.println("----- Account Summary -----");
        System.out.println("Account ID : " + accountID);
        System.out.println("Name       : " + firstName + " " + lastName);
        System.out.printf ("Balance    : $%.2f%n", balance);
        System.out.println("---------------------------");
    }
}
