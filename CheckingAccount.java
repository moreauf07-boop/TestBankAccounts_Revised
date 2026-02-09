public final class CheckingAccount extends BankAccount {

    private double interestRate;
    private static final double OVERDRAFT_FEE = 30.0;

    public CheckingAccount(String firstName, String lastName, int accountID, double interestRate) {
        super(firstName, lastName, accountID);
        this.interestRate = interestRate;
    }

    @Override
    public CheckingAccount deposit(double amount) {
        super.deposit(amount);   // use parent logic
        return this;             // keep fluent API typed as CheckingAccount
    }

    @Override
    public CheckingAccount withdraw(double amount) {
        validateAmount(amount);

        balance -= amount;
        record("WITHDRAWAL", amount);

        if (balance < 0) {
            balance -= OVERDRAFT_FEE;
            record("OVERDRAFT FEE", OVERDRAFT_FEE);
            System.out.printf(
                "Overdraft triggered. Fee of $%.2f applied. New balance: $%.2f%n",
                OVERDRAFT_FEE, balance
            );
        }

        return this;
    }

    public void printAccount() {
        System.out.println("----- Checking Account -----");
        System.out.println("Account ID : " + accountID());
        System.out.println("Name       : " + firstName() + " " + lastName());
        System.out.printf ("Balance    : $%.2f%n", balance());
        System.out.printf ("Interest   : %.2f%%%n", interestRate * 100);
        System.out.println("----------------------------");
    }
}
