package SOLID.DependencInversion;

public interface Payments  {
     default void doTransaction(Double amount){
    }
}
