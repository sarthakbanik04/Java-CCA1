// Wallet types
class SavingsWallet extends WalletAccount {
    public SavingsWallet(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    public double getMinimumBalance() {
        return 100;
    }
}

class PremiumWallet extends WalletAccount {
    public PremiumWallet(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    public double getMinimumBalance() {
        return 0;
    }
}

class BusinessWallet extends WalletAccount {
    public BusinessWallet(int accountNumber, String name, double balance) {
        super(accountNumber, name, balance);
    }

    public double getMinimumBalance() {
        return 1000;
    }
}