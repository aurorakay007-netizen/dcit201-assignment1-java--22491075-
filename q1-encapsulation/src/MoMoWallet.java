/* STUDENT NAME: AFFRAM KELVIN AUGUSTINE SELORM
   STUDENT ID: 22491075
   QUESTION: 1
 */

public class MoMoWallet {
    private final String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (!isValidPhone(phoneNumber)) {
            throw new IllegalArgumentException("Phone number must start with 0 and must be 10 digits");
        }
        if (!isValidPin(pin)) {
            throw new IllegalArgumentException("PIN must be exactly 4 digits");
        }
        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }


                            // HELPER METHODS
    public static boolean isAllDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.length() == 10 && phone.charAt(0) == '0' && isAllDigits(phone);
    }

    public static boolean isValidPin(String pin) {
        return pin != null && pin.length() == 4 && isAllDigits(pin);
    }

    private boolean pinMatches(String attempt) {
        return pin.equals(attempt);
    }

    private static boolean isValidAmount(double amount) {
        return amount > 0 && !Double.isInfinite(amount);
    }


                            // MAIN METHODS
    public boolean deposit(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;
    }

    public boolean withdraw(double amount, String enteredPin) {
        if (!pinMatches(enteredPin) || !isValidAmount(amount)
                || amount > getBalance() || withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }
        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String enteredPin) {
        if (to == null || to == this || to.getPhoneNumber().equals(getPhoneNumber())) {
            return false;
        }
        if (!withdraw(amount, enteredPin)) {
            return false;
        }
        if (!to.deposit(amount)) {
            // roll back the withdrawal
            balance += amount;
            withdrawnToday -= amount;
            transactionCount--;
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        if (!pinMatches(oldPin) || !isValidPin(newPin)) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        String phone = getPhoneNumber();
        return phone.substring(0, 3) + "****" + phone.substring(7);
    }

    @Override
    public String toString() {
        long cents = Math.round(getBalance() * 100);
        long cedis = cents / 100;
        long pesewas = cents % 100;
        String pesewasText = (pesewas < 10 ? "0" : "") + pesewas;
        return getOwnerName() + " (" + getMaskedPhone() + "): GHS " + cedis + "." + pesewasText;
    }
}
