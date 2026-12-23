package corejava.exceptions.scenarios.productinventorymanagementsystem;

public class InvalidProductException extends RuntimeException {

    public InvalidProductException(String message) {
        super(message);
    }
}