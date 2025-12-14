package SOLID.LiskovSubstitution;

public class SalaryAccount extends PaymentAccount{
    @Override
    public void payment(String numberAccount, Double sum) {
        super.payment(numberAccount, sum);
    }

    @Override
    public Double balance(String numberAccount) {
        return super.balance(numberAccount);
    }

    @Override
    public void refill(String numberAccount, Double sum) {
        super.refill(numberAccount, sum);
    }
}
