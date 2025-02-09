package util;


/**
 * an exception for Board
 */
public class InvalidPositionException extends Exception {

    /**
     * InvalidPositionException constructor
     * @param msg a message associated
     */
    public InvalidPositionException(String msg) {
        super(msg);
    }
}