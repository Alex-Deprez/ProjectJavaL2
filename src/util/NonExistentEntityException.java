package util;


/**
 * an exception for Entity
 */
public class NonExistentEntityException extends Exception {
    
	/**
     * NonExistentEntityException constructor
     * @param msg a message associated
     */
	public NonExistentEntityException(String msg) {
        super(msg);
    }
}
