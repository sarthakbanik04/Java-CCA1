import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Main application
public class DigitalWalletApp {
    private static final int MAX_CLIENTS = 15;
    private static final Scanner sc = new Scanner(System.in);
    private static final List<WalletAccount> wallets = new ArrayList<>();

    public static void main(String[] args) {
        int option;

        do {
            System.out.println("\n=== DIGITAL WALLET ===");
            System.out.println("1. Add Client");
            System.out.println("2. List Clients");
            System.out.println("3. Open Client Wallet");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");

            option = readInt();

            switch (option) {
                case 1:
                    addClient();
                    break;
                case 2:
                    listClients();
                    break;
                case 3:
                    openWallet();
                    break;
                case 0:
                    System.out.println("Thank you for using Digital Wallet.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (option != 0);

        sc.close();
    }

    private static void addClient() {
        if (wallets.size() >= MAX_CLIENTS) {
            System.out.println("Maximum " + MAX_CLIENTS + " clients reached.");
            return;
        }

        System.out.print("Enter account number: ");
        int accountNumber = readInt();

        if (findWallet(accountNumber) != null) {
            System.out.println("Account number already exists.");
            return;
        }

        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        System.out.println("1. Savings Wallet (min balance Rs 100)");
        System.out.println("2. Premium Wallet (min balance Rs 0)");
        System.out.println("3. Business Wallet (min balance Rs 1000)");
        System.out.print("Choose wallet type: ");
        int choice = readInt();

        System.out.print("Enter opening balance: Rs ");
        double balance = readAmount();

        WalletAccount wallet;

        switch (choice) {
            case 1:
                wallet = new SavingsWallet(accountNumber, name, balance);
                break;
            case 2:
                wallet = new PremiumWallet(accountNumber, name, balance);
                break;
            case 3:
                wallet = new BusinessWallet(accountNumber, name, balance);
                break;
            default:
                System.out.println("Invalid wallet type.");
                return;
        }

        if (balance < wallet.getMinimumBalance()) {
            System.out.println("Opening balance must be at least Rs "
                    + wallet.getMinimumBalance() + " for this wallet type.");
            return;
        }

        wallets.add(wallet);
        System.out.println("Client added successfully.");
    }

    private static void listClients() {
        if (wallets.isEmpty()) {
            System.out.println("No clients yet.");
            return;
        }

        System.out.println("\nClients (" + wallets.size() + "/" + MAX_CLIENTS + "):");
        for (WalletAccount w : wallets) {
            System.out.println(w.getAccountNumber() + " | " + w.getName()
                    + " | " + w.getClass().getSimpleName());
        }
    }

    private static void openWallet() {
        System.out.print("Enter account number: ");
        WalletAccount wallet = findWallet(readInt());

        if (wallet == null) {
            System.out.println("Account not found.");
            return;
        }

        walletMenu(wallet);
    }

    private static WalletAccount findWallet(int accountNumber) {
        for (WalletAccount w : wallets) {
            if (w.getAccountNumber() == accountNumber) {
                return w;
            }
        }
        return null;
    }

    private static void walletMenu(WalletAccount wallet) {
        int option;

        do {
            System.out.println("\n--- " + wallet.getName().toUpperCase() + "'S WALLET ---");
            System.out.println("1. View Account Details");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Make Payment");
            System.out.println("5. View Transaction History");
            System.out.println("6. Add Card");
            System.out.println("7. View Cards");
            System.out.println("8. View Last Card");
            System.out.println("0. Back");
            System.out.print("Enter choice: ");

            option = readInt();

            switch (option) {
                case 1:
                    wallet.showDetails();
                    break;
                case 2:
                    System.out.print("Enter deposit amount: Rs ");
                    wallet.deposit(readAmount());
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: Rs ");
                    wallet.withdraw(readAmount());
                    break;
                case 4:
                    System.out.print("Enter payment amount: Rs ");
                    wallet.pay(readAmount());
                    break;
                case 5:
                    wallet.showHistory();
                    break;
                case 6:
                    System.out.print("Enter card number: ");
                    wallet.addCard(sc.nextLine());
                    break;
                case 7:
                    wallet.showCards();
                    break;
                case 8:
                    wallet.showLastCard();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (option != 0);
    }

    private static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Enter a valid number: ");
            sc.next();
        }

        int value = sc.nextInt();
        sc.nextLine();
        return value;
    }

    private static double readAmount() {
        while (!sc.hasNextDouble()) {
            System.out.print("Enter a valid amount: Rs ");
            sc.next();
        }

        double amount = sc.nextDouble();
        sc.nextLine();
        return amount;
    }
}
