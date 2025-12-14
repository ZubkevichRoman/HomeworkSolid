package SOLID.SingleResponsibility;

public class Class1  {
    private int firstVariable = 1;
    private int secondVariable = 10;
    private int thirdVariable = 27;

    public void firstAction(){
        System.out.println("First Action");
        Integer result = firstVariable + secondVariable + thirdVariable;
        System.out.println(result);
    }
}
