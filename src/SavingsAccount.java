/**
 * Program Description: SavingsAccount subclass of BankAccount; cannot be overdrawn.
 *
 * @author Young Min Kim
 * @version 1.0
 * @since 25 Aug 2025
 */
public class SavingsAccount extends BankAccount {

    public SavingsAccount(String name, int id, double balance) {
        super(name, id, balance);
    }

    @Override
    public void withdraw(double amount, String description) {
        if (getBalance() >= amount) {
            super.withdraw(amount, description);
        } else {
            System.out.println("Cannot withdraw. Savings account cannot be overdrawn.");
        }
    }
}
