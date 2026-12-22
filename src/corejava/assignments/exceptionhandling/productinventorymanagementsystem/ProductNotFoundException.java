package corejava.assignments.exceptionhandling.productinventorymanagementsystem;

public class ProductNotFoundException extends RuntimeException {
    public ProductNotFoundException(String message) {
        super(message);
    }
}