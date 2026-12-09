// Payment operations interface
interface PaymentOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void pay(double amount);
}

// Transaction class
class Transaction {
    private String details;

    public Transaction(String details) {
        this.details = details;
    }

    public String getDetails() {
        return details;
    }
}
