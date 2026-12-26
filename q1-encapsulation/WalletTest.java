//Sandra Tornyi    22487605    Question 1 
public class WalletTest {
    public static class MoMoWallet {
        private final String ownerName;
        private final String phoneNumber;
        private String pin;
        private double balance;
        private double dailyWithdrawals;
        private int transactionCount;

        private static final double DAILY_LIMIT = 5000.0;

        public MoMoWallet(String ownerName, String phoneNumber, String pin) {
            if (phoneNumber == null || phoneNumber.length() != 10 ||
                    phoneNumber.charAt(0) != '0') {
                throw new IllegalArgumentException("Invalid phone number");
            }
            for (int i = 0; i < phoneNumber.length(); i++) {
                if (!Character.isDigit(phoneNumber.charAt(i))) {
                    throw new IllegalArgumentException("Invalid phone number");
                }
            }
            if (pin == null || pin.length() != 4) {
                throw new IllegalArgumentException("PIN must be 4 digits");
            }
            for (int i = 0; i < pin.length(); i++) {
                if (!Character.isDigit(pin.charAt(i))) {
                    throw new IllegalArgumentException("PIN must be 4 digits");
                }
            }

            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            this.balance = 0.0;
        }

        public boolean deposit(double amount) {
            if (amount <= 0.0) {
                return false;
            }
            balance += amount;
            transactionCount++;
            return true;
        }

        public boolean withdraw(double amount, String enteredPin) {
            if (!pin.equals(enteredPin) || amount <= 0.0 || amount > balance ||
                    dailyWithdrawals + amount > DAILY_LIMIT) {
                return false;
            }
            balance -= amount;
            dailyWithdrawals += amount;
            transactionCount++;
            return true;
        }

        public boolean transfer(MoMoWallet recipient, double amount, String enteredPin) {
            if (recipient == null || recipient == this || !pin.equals(enteredPin) ||
                    amount <= 0.0 || amount > balance ||
                    dailyWithdrawals + amount > DAILY_LIMIT) {
                return false;
            }
            balance -= amount;
            recipient.balance += amount;
            dailyWithdrawals += amount;
            transactionCount++;
            recipient.transactionCount++;
            return true;
        }

        public boolean changePin(String oldPin, String newPin) {
            if (!pin.equals(oldPin) || newPin == null || newPin.length() != 4) {
                return false;
            }
            for (int i = 0; i < newPin.length(); i++) {
                if (!Character.isDigit(newPin.charAt(i))) {
                    return false;
                }
            }
            pin = newPin;
            transactionCount++;
            return true;
        }

        public int getTransactionCount() {
            return transactionCount;
        }

        @Override
        public String toString() {
            return ownerName + " | " + phoneNumber + " | Balance: " + String.format("%.2f", balance);
        }
    }

    public static void main(String[] args) {
        MoMoWallet ama = new MoMoWallet("Ama Mensah", "0241234567", "1234");
        MoMoWallet kwame = new MoMoWallet("Kwame Boateng", "0209876543", "4321");

        System.out.println("Valid deposit (6000): " + ama.deposit(6000.0));
        System.out.println("Invalid deposit (-50): " + ama.deposit(-50.0));
        System.out.println("Invalid deposit (0): " + ama.deposit(0.0));

        System.out.println("Withdraw wrong PIN: " + ama.withdraw(200.0, "9999"));
        System.out.println("Withdraw valid (1500): " + ama.withdraw(1500.0, "1234"));

        System.out.println("Transfer to Kwame (1000): " + ama.transfer(kwame, 1000.0, "1234"));
        System.out.println("Transfer to null: " + ama.transfer(null, 100.0, "1234"));
        System.out.println("Transfer to self: " + ama.transfer(ama, 100.0, "1234"));

        System.out.println("Withdraw > balance (99999): " + ama.withdraw(99999.0, "1234"));
        System.out.println("Withdraw > daily limit (4000): " + ama.withdraw(4000.0, "1234"));

        System.out.println("Change PIN (wrong old): " + ama.changePin("0000", "5678"));
        System.out.println("Change PIN (invalid new): " + ama.changePin("1234", "12a4"));
        System.out.println("Change PIN (valid): " + ama.changePin("1234", "5678"));

        try {
            new MoMoWallet("Invalid Phone", "1241234567", "1111");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid phone: " + e.getMessage());
        }

        try {
            new MoMoWallet("Invalid PIN", "0551234567", "12");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught invalid PIN: " + e.getMessage());
        }

        System.out.println("--- Final Wallets ---");
        System.out.println(ama + " | Tx: " + ama.getTransactionCount());
        System.out.println(kwame + " | Tx: " + kwame.getTransactionCount());
    }
}
