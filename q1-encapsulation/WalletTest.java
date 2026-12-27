// Name: OKUMKO NICHOLAS TEYE MENSAH
// Student ID:22456125
// Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0209876543", "5678");

        System.out.println("--- Deposits ---");
        System.out.println("Deposit 8000: " + ama.deposit(8000));
        System.out.println("Deposit -50: " + ama.deposit(-50));
        System.out.println("Deposit 0: " + ama.deposit(0));

        System.out.println("--- Withdrawals ---");
        System.out.println("Withdraw 100, wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500, correct PIN: " + ama.withdraw(500, "1234"));
        System.out.println("Withdraw 0: " + ama.withdraw(0, "1234"));

        System.out.println("--- Transfers ---");
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 100, "1234"));

        System.out.println("--- Limits ---");
        System.out.println("Kofi withdraws 2000 (more than balance): " + kofi.withdraw(2000, "5678"));
        System.out.println("Ama withdraws 4000 (breaks daily limit): " + ama.withdraw(4000, "1234"));

        System.out.println("--- PIN change ---");
        System.out.println("Wrong old PIN: " + ama.changePin("0000", "4321"));
        System.out.println("New PIN not 4 digits: " + ama.changePin("1234", "12"));
        System.out.println("Correct change: " + ama.changePin("1234", "4321"));
        System.out.println("Withdraw 10 with old PIN: " + ama.withdraw(10, "1234"));
        System.out.println("Withdraw 10 with new PIN: " + ama.withdraw(10, "4321"));

        System.out.println("--- Invalid wallets ---");
        try {
            new MoMoWallet("Bad Phone", "12345", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad PIN", "0241234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("--- Final wallets ---");
        System.out.println(ama);
        System.out.println(kofi);
        System.out.println("Ama's transactions: " + ama.getTransactionCount());
        System.out.println("Kofi's transactions: " + kofi.getTransactionCount());
    }
}
