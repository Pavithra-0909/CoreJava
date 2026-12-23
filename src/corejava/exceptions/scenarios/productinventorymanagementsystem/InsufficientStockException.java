package corejava.exceptions.scenarios.productinventorymanagementsystem;

public class InsufficientStockException extends RuntimeException {
    public InsufficientStockException(String message) {
        super(message);
    }
}