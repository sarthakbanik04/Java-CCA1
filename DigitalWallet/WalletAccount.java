import java.util.ArrayList;
import java.util.List;

// Abstract wallet class
abstract class WalletAccount implements PaymentOperations, TransactionOperations {
    private int accountNumber;
    private String name;
    private double balance;

    private List<Transaction> history = new ArrayList<>();
    private List<String> cards = new ArrayList<>();

    public WalletAccount(int accountNumber, String name, double balance) {
        this.accountNumber = accountNumber;
        this.name = name;
        this.balance = balance;
    }

    public abstract double getMinimumBalance();

    // Getters
    public int getAccountNumber() {
        return accountNumber;
    }

    public String getName() {
        return name;
    }

    public double getBalance() {
        return balance;
    }

    public List<String> getCards() {
        return new ArrayList<>(cards);
    }

    public List<Transaction> getHistory() {
        return new ArrayList<>(history);
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        balance += amount;
        history.add(new Transaction("Deposited: Rs " + amount));
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (balance - amount < getMinimumBalance()) {
            System.out.println("Insufficient balance. Minimum balance: Rs "
                    + getMinimumBalance());
        } else {
            balance -= amount;
            history.add(new Transaction("Withdrawn: Rs " + amount));
            System.out.println("Withdrawal successful.");
        }
    }

    public void pay(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be greater than zero.");
        } else if (balance - amount < getMinimumBalance()) {
            System.out.println("Insufficient balance for payment.");
        } else {
            balance -= amount;
            history.add(new Transaction("Payment: Rs " + amount));
            System.out.println("Payment successful.");
        }
    }

    public void showBalance() {
        System.out.printf("Current balance: Rs %.2f%n", balance);
    }

    public void showHistory() {
        if (history.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("\nTransaction History:");
        for (Transaction transaction : history) {
            System.out.println(transaction.getDetails());
        }
    }

    public void addCard(String cardNumber) {
        if (cardNumber.length() < 4) {
            System.out.println("Enter a valid card number.");
            return;
        }

        cards.add(cardNumber);
        System.out.println("Card added successfully.");
    }

    public void showCards() {
        if (cards.isEmpty()) {
            System.out.println("No cards added.");
            return;
        }

        System.out.println("\nLinked Cards:");
        for (String card : cards) {
            System.out.println("**** **** **** " +
                    card.substring(card.length() - 4));
        }
    }

    public void showLastCard() {
        if (cards.isEmpty()) {
            System.out.println("No cards added.");
            return;
        }

        String last = cards.get(cards.size() - 1);
        System.out.println("Last card: **** **** **** " +
                last.substring(last.length() - 4));
    }

    public void showDetails() {
        System.out.println("\nAccount Number: " + accountNumber);
        System.out.println("Account Holder: " + name);
        System.out.println("Wallet Type: " + getClass().getSimpleName());
        showBalance();
    }
}
