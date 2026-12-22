package corejava.assignments.exceptionhandling.productinventorymanagementsystem;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}