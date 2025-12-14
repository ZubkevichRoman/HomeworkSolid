package SOLID.LiskovSubstitution;

public class Account {
    public Double balance(String numberAccount){
        return Double.valueOf(numberAccount);
    }
    public void refill(String numberAccount, Double sum){
    }
}
