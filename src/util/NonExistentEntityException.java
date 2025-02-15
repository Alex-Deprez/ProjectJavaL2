package util;

public class NonExistentEntityException extends Exception {
    public NonExistentEntityException(String message) {
        super(message);
    }
}
