package SOLID.LiskovSubstitution;

public class DepositAccount extends Account {
    @Override
    public void refill(String numberAccount, Double sum) {
        super.refill(numberAccount, sum);
    }

    @Override
    public Double balance(String numberAccount) {
        return super.balance(numberAccount);
    }
}
