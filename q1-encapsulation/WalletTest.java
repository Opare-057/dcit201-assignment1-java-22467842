// Name: Wilson Oparebea Kumi | Student ID: 22467842 | Question 1

public class WalletTest {
    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559876543", "4321");

        System.out.println("Valid deposit of 8000: " + ama.deposit(8000));
        System.out.println("Invalid deposit of -50: " + ama.deposit(-50));
        System.out.println("Withdraw with wrong PIN: " + ama.withdraw(100, "0000"));
        System.out.println("Withdraw 500: " + ama.withdraw(500, "1234"));
        System.out.println("Transfer 1000 to Kofi: " + ama.transfer(kofi, 1000, "1234"));
        System.out.println("Transfer to same wallet: " + ama.transfer(ama, 10, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 10, "1234"));
        System.out.println("Withdraw more than balance: " + kofi.withdraw(2000, "4321"));
        System.out.println("Withdraw over daily limit: " + ama.withdraw(4000, "1234"));
        System.out.println("Change PIN, wrong old PIN: " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN, bad new PIN: " + ama.changePin("1234", "12"));
        System.out.println("Change PIN: " + ama.changePin("1234", "5678"));
        System.out.println("Old PIN after change: " + ama.withdraw(10, "1234"));

        try {
            new MoMoWallet("Bad Phone", "12345", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone caught: " + e.getMessage());
        }
        try {
            new MoMoWallet("Bad Pin", "0201234567", "12a4");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid PIN caught: " + e.getMessage());
        }

        System.out.println(ama + " | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + " | transactions: " + kofi.getTransactionCount());
    }
}
