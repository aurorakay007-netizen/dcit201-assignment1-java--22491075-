/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 1
 */


public class WalletTest {

    private static void show(String label, boolean result) {
        System.out.println(label + " -> " + (result ? "SUCCESS" : "REJECTED"));
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241238754", "1234");
        MoMoWallet kofi = new MoMoWallet("Kofi Boateng", "0559873510", "4321");

        System.out.println("=== DEPOSITS ===");
        show("Deposit 3000 into Ama", ama.deposit(3000));
        show("Deposit -50 into Ama", ama.deposit(-50));

        System.out.println("\n=== WITHDRAWALS ===");
        show("Ama withdraws 200 with wrong PIN", ama.withdraw(200, "9999"));
        show("Ama withdraws 200 with correct PIN", ama.withdraw(200, "1234"));

        System.out.println("\n=== TRANSFER ===");
        show("Ama sends 500 to Kofi", ama.transfer(kofi, 500, "1234"));
        show("Ama sends to herself (invalid)", ama.transfer(ama, 100, "1234"));
        show("Ama sends to null (invalid)", ama.transfer(null, 100, "1234"));

        System.out.println("\n=== LIMITS ===");
        show("Ama withdraws 10000 (more than balance)", ama.withdraw(10000, "1234"));
        ama.deposit(5000); // make sure balance is not the problem
        // Withdrawn so far today: 200 + 500 = 700. Another 4500 would reach 5200.
        show("Ama withdraws 4500 (breaks daily limit)", ama.withdraw(4500, "1234"));

        System.out.println("\n=== PIN CHANGE ===");
        show("Change PIN with wrong old PIN", ama.changePin("0000", "5555"));
        show("Change PIN to 'abc' (invalid)", ama.changePin("1234", "abc"));
        show("Change PIN 1234 -> 5555", ama.changePin("1234", "5555"));
        show("Withdraw 100 with old PIN", ama.withdraw(100, "1234"));
        show("Withdraw 100 with new PIN", ama.withdraw(100, "5555"));

        System.out.println("\n=== INVALID PHONE NUMBER ===");
        try {
            new MoMoWallet("Yaw Owusu", "12345", "1111");
            System.out.println("ERROR: wallet should not have been created");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== INVALID PIN ===");
        try {
            new MoMoWallet("Yaw Owusu", "0201234567", "12");
            System.out.println("ERROR: wallet should not have been created");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("\n=== FINAL WALLETS ===");
        System.out.println(ama + "  | transactions: " + ama.getTransactionCount());
        System.out.println(kofi + "  | transactions: " + kofi.getTransactionCount());
    }
}
