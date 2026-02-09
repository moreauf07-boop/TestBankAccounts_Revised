public class TestBankAccounts {
    public static void main(String[] args) {

        BankAccount acct1 = new CheckingAccount("Fernand", "Moreau", 1001, 0.00)
                .deposit(150)
                .withdraw(140);

        System.out.println("BankAccount Test:");
        acct1.printSummary();
        System.out.println();

        CheckingAccount chk1 = new CheckingAccount("Teresa", "Moreau", 2002, 0.01)
                .deposit(30000);

        System.out.println("CheckingAccount Test - Normal Withdrawal:");
        chk1.printAccount();
        chk1.withdraw(300);
        chk1.printAccount();
        System.out.println();

        System.out.println("CheckingAccount Test - Overdraft Withdrawal:");
        chk1.withdraw(250);
        chk1.printAccount();
        System.out.println();

        System.out.println("Transaction History:");
        chk1.history().forEach(System.out::println);
    }
}
